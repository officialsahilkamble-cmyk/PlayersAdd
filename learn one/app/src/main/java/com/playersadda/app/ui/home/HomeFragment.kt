package com.playersadda.app.ui.home

import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.playersadda.app.databinding.FragmentHomeBinding
import com.playersadda.app.ui.base.BaseFragment
import com.playersadda.app.ui.tournament.MatchDetailsActivity
import com.playersadda.app.utils.Resource
import com.playersadda.app.utils.gone
import com.playersadda.app.utils.visible

class HomeFragment : BaseFragment<FragmentHomeBinding>() {

    private lateinit var viewModel: HomeViewModel
    private lateinit var adapter: TournamentAdapter

    override fun getViewBinding(
        inflater: LayoutInflater,
        container: ViewGroup?
    ) = FragmentHomeBinding.inflate(inflater, container, false)

    override fun setupUI() {
        viewModel = ViewModelProvider(this)[HomeViewModel::class.java]
        
        adapter = TournamentAdapter(emptyList()) { tournament ->
            val intent = Intent(requireContext(), MatchDetailsActivity::class.java)
            intent.putExtra("matchId", tournament.matchId)
            startActivity(intent)
        }

        binding.rvTournaments.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = this@HomeFragment.adapter
        }
    }

    override fun setupObservers() {
        viewModel.tournaments.observe(viewLifecycleOwner) { resource ->
            when (resource) {
                is Resource.Success -> {
                    binding.progressBar.gone()
                    resource.data?.let { adapter.updateList(it) }
                }
                is Resource.Error -> {
                    binding.progressBar.gone()
                    showToast(resource.message ?: "Failed to load tournaments")
                }
                is Resource.Loading -> {
                    binding.progressBar.visible()
                }
            }
        }
    }
}

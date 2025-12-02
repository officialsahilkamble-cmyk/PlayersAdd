package com.playersadda.app.ui.profile

import android.content.Intent
import android.net.Uri
import android.view.LayoutInflater
import android.view.ViewGroup
import com.playersadda.app.databinding.FragmentProfileBinding
import com.playersadda.app.repository.AuthRepository
import com.playersadda.app.ui.auth.LoginActivity
import com.playersadda.app.ui.base.BaseFragment

class ProfileFragment : BaseFragment<FragmentProfileBinding>() {

    private val authRepository = AuthRepository()

    override fun getViewBinding(
        inflater: LayoutInflater,
        container: ViewGroup?
    ) = FragmentProfileBinding.inflate(inflater, container, false)

    override fun setupUI() {
        val user = authRepository.getCurrentUser()
        binding.tvPhone.text = user?.phoneNumber

        binding.btnSupport.setOnClickListener {
            val url = "https://wa.me/919876543210"
            val i = Intent(Intent.ACTION_VIEW)
            i.data = Uri.parse(url)
            startActivity(i)
        }

        binding.btnLogout.setOnClickListener {
            authRepository.logout()
            startActivity(Intent(requireContext(), LoginActivity::class.java))
            requireActivity().finishAffinity()
        }
    }
}

package com.playersadda.app.ui.home

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.playersadda.app.databinding.ItemTournamentBinding
import com.playersadda.app.model.Tournament
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class TournamentAdapter(
    private var tournaments: List<Tournament>,
    private val onTournamentClick: (Tournament) -> Unit
) : RecyclerView.Adapter<TournamentAdapter.TournamentViewHolder>() {

    inner class TournamentViewHolder(val binding: ItemTournamentBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TournamentViewHolder {
        val binding = ItemTournamentBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return TournamentViewHolder(binding)
    }

    override fun onBindViewHolder(holder: TournamentViewHolder, position: Int) {
        val tournament = tournaments[position]
        with(holder.binding) {
            tvGameName.text = tournament.gameName
            tvMapMode.text = "${tournament.matchType} - Erangel" // Assuming map for now
            tvTime.text = SimpleDateFormat("dd MMM, hh:mm a", Locale.getDefault())
                .format(Date(tournament.timing))
            
            tvPrizePool.text = "₹${tournament.prize}"
            tvEntryFee.text = "₹${tournament.entryFee}"
            tvSlots.text = "${tournament.getSlotsLeft()} Left"
            
            progressBar.max = tournament.maxPlayers
            progressBar.progress = tournament.joinedPlayers.size

            root.setOnClickListener { onTournamentClick(tournament) }
        }
    }

    override fun getItemCount() = tournaments.size
    
    fun updateList(newList: List<Tournament>) {
        tournaments = newList
        notifyDataSetChanged()
    }
}

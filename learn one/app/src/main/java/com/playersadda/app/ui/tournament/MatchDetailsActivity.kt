package com.playersadda.app.ui.tournament

import com.playersadda.app.databinding.ActivityMatchDetailsBinding
import com.playersadda.app.ui.base.BaseActivity

class MatchDetailsActivity : BaseActivity<ActivityMatchDetailsBinding>() {

    override fun getViewBinding() = ActivityMatchDetailsBinding.inflate(layoutInflater)

    override fun setupUI() {
        val matchId = intent.getStringExtra("matchId")
        
        binding.btnJoin.setOnClickListener {
            // TODO: Implement join logic with wallet check
            showToast("Join feature coming soon!")
        }
    }
}

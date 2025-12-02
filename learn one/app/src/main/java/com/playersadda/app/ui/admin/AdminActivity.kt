package com.playersadda.app.ui.admin

import com.playersadda.app.databinding.ActivityAdminBinding
import com.playersadda.app.ui.base.BaseActivity

class AdminActivity : BaseActivity<ActivityAdminBinding>() {

    override fun getViewBinding() = ActivityAdminBinding.inflate(layoutInflater)

    override fun setupUI() {
        binding.btnCreateTournament.setOnClickListener {
            showToast("Create Tournament feature coming soon")
        }

        binding.btnVerifyDeposits.setOnClickListener {
            showToast("Verify Deposits feature coming soon")
        }

        binding.btnVerifyWithdrawals.setOnClickListener {
            showToast("Verify Withdrawals feature coming soon")
        }
    }
}

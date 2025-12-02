package com.playersadda.app.ui.wallet

import androidx.lifecycle.ViewModelProvider
import com.google.firebase.auth.FirebaseAuth
import com.playersadda.app.databinding.ActivityWithdrawBinding
import com.playersadda.app.model.Withdrawal
import com.playersadda.app.ui.base.BaseActivity
import com.playersadda.app.utils.Resource
import java.util.UUID

class WithdrawActivity : BaseActivity<ActivityWithdrawBinding>() {

    private lateinit var viewModel: WalletViewModel

    override fun getViewBinding() = ActivityWithdrawBinding.inflate(layoutInflater)

    override fun setupUI() {
        viewModel = ViewModelProvider(this)[WalletViewModel::class.java]

        binding.btnWithdraw.setOnClickListener {
            val amount = binding.etAmount.text.toString().toDoubleOrNull()
            val upiId = binding.etUpi.text.toString()

            if (amount != null && upiId.isNotEmpty()) {
                val withdrawal = Withdrawal(
                    withdrawId = UUID.randomUUID().toString(),
                    userId = FirebaseAuth.getInstance().currentUser?.uid ?: "",
                    amount = amount,
                    upiId = upiId
                )
                viewModel.requestWithdrawal(withdrawal)
            } else {
                showToast("Please enter amount and UPI ID")
            }
        }
    }

    override fun setupObservers() {
        viewModel.withdrawState.observe(this) { resource ->
            when (resource) {
                is Resource.Success -> {
                    hideLoading()
                    showToast("Withdrawal request submitted successfully")
                    finish()
                }
                is Resource.Error -> {
                    hideLoading()
                    showToast(resource.message ?: "Failed to submit request")
                }
                is Resource.Loading -> showLoading()
            }
        }
    }
}

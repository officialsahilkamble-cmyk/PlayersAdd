package com.playersadda.app.ui.wallet

import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import com.playersadda.app.databinding.FragmentWalletBinding
import com.playersadda.app.ui.base.BaseFragment

class WalletFragment : BaseFragment<FragmentWalletBinding>() {

    override fun getViewBinding(
        inflater: LayoutInflater,
        container: ViewGroup?
    ) = FragmentWalletBinding.inflate(inflater, container, false)

    override fun setupUI() {
        binding.btnAddMoney.setOnClickListener {
            startActivity(Intent(requireContext(), DepositActivity::class.java))
        }

        binding.btnWithdraw.setOnClickListener {
            startActivity(Intent(requireContext(), WithdrawActivity::class.java))
        }
    }
}

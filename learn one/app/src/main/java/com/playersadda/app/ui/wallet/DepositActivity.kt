package com.playersadda.app.ui.wallet

import android.net.Uri
import androidx.activity.result.contract.ActivityResultContracts
import androidx.lifecycle.ViewModelProvider
import com.google.firebase.auth.FirebaseAuth
import com.playersadda.app.databinding.ActivityDepositBinding
import com.playersadda.app.model.Deposit
import com.playersadda.app.ui.base.BaseActivity
import com.playersadda.app.utils.Resource
import java.util.UUID

class DepositActivity : BaseActivity<ActivityDepositBinding>() {

    private lateinit var viewModel: WalletViewModel
    private var imageUri: Uri? = null

    private val getContent = registerForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
        imageUri = uri
        binding.ivScreenshot.setImageURI(uri)
    }

    override fun getViewBinding() = ActivityDepositBinding.inflate(layoutInflater)

    override fun setupUI() {
        viewModel = ViewModelProvider(this)[WalletViewModel::class.java]

        binding.ivScreenshot.setOnClickListener {
            getContent.launch("image/*")
        }

        binding.btnSubmit.setOnClickListener {
            val amount = binding.etAmount.text.toString().toDoubleOrNull()
            val trxId = binding.etTrxId.text.toString()

            if (amount != null && trxId.isNotEmpty() && imageUri != null) {
                val deposit = Deposit(
                    depositId = UUID.randomUUID().toString(),
                    userId = FirebaseAuth.getInstance().currentUser?.uid ?: "",
                    amount = amount,
                    trxId = trxId,
                    upiApp = "Manual"
                )
                viewModel.requestDeposit(deposit, imageUri!!)
            } else {
                showToast("Please fill all fields and upload screenshot")
            }
        }
    }

    override fun setupObservers() {
        viewModel.depositState.observe(this) { resource ->
            when (resource) {
                is Resource.Success -> {
                    hideLoading()
                    showToast("Deposit request submitted successfully")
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

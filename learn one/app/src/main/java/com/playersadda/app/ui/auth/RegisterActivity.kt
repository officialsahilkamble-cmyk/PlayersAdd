0package com.playersadda.app.ui.auth

import android.content.Intent
import androidx.lifecycle.ViewModelProvider
import com.google.firebase.auth.FirebaseAuth
import com.playersadda.app.MainActivity
import com.playersadda.app.databinding.ActivityRegisterBinding
import com.playersadda.app.model.User
import com.playersadda.app.ui.base.BaseActivity
import com.playersadda.app.utils.Resource
import java.util.UUID

class RegisterActivity : BaseActivity<ActivityRegisterBinding>() {

    private lateinit var viewModel: AuthViewModel
    private lateinit var auth: FirebaseAuth

    override fun getViewBinding() = ActivityRegisterBinding.inflate(layoutInflater)

    override fun setupUI() {
        viewModel = ViewModelProvider(this)[AuthViewModel::class.java]
        auth = FirebaseAuth.getInstance()

        binding.btnRegister.setOnClickListener {
            val name = binding.etName.text.toString()
            val referral = binding.etReferral.text.toString()

            if (name.isNotEmpty()) {
                val user = User(
                    userId = auth.currentUser?.uid ?: "",
                    name = name,
                    phone = auth.currentUser?.phoneNumber ?: "",
                    referralCode = UUID.randomUUID().toString().substring(0, 8).uppercase(),
                    referredBy = referral,
                    walletBalance = if (referral.isNotEmpty()) 5.0 else 0.0
                )
                viewModel.createUser(user)
            } else {
                showToast("Please enter your name")
            }
        }
    }

    override fun setupObservers() {
        viewModel.createUserState.observe(this) { resource ->
            when (resource) {
                is Resource.Success -> {
                    hideLoading()
                    startActivity(Intent(this, MainActivity::class.java))
                    finishAffinity()
                }
                is Resource.Error -> {
                    hideLoading()
                    showToast(resource.message ?: "Registration failed")
                }
                is Resource.Loading -> showLoading()
            }
        }
    }
}

package com.playersadda.app.ui.auth

import android.content.Intent
import androidx.lifecycle.ViewModelProvider
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.PhoneAuthProvider
import com.playersadda.app.MainActivity
import com.playersadda.app.databinding.ActivityOtpBinding
import com.playersadda.app.ui.base.BaseActivity
import com.playersadda.app.utils.Resource

class OtpActivity : BaseActivity<ActivityOtpBinding>() {

    private lateinit var viewModel: AuthViewModel
    private lateinit var verificationId: String
    private lateinit var auth: FirebaseAuth

    override fun getViewBinding() = ActivityOtpBinding.inflate(layoutInflater)

    override fun setupUI() {
        viewModel = ViewModelProvider(this)[AuthViewModel::class.java]
        auth = FirebaseAuth.getInstance()
        verificationId = intent.getStringExtra("verificationId") ?: ""

        binding.btnVerify.setOnClickListener {
            val otp = binding.etOtp.text.toString()
            if (otp.length == 6) {
                verifyOtp(otp)
            } else {
                showToast("Please enter valid OTP")
            }
        }
    }

    private fun verifyOtp(otp: String) {
        showLoading()
        val credential = PhoneAuthProvider.getCredential(verificationId, otp)
        auth.signInWithCredential(credential)
            .addOnCompleteListener(this) { task ->
                if (task.isSuccessful) {
                    val user = task.result?.user
                    if (user != null) {
                        viewModel.checkUserExists(user.uid)
                    }
                } else {
                    hideLoading()
                    showToast(task.exception?.message ?: "Verification failed")
                }
            }
    }

    override fun setupObservers() {
        viewModel.userState.observe(this) { resource ->
            when (resource) {
                is Resource.Success -> {
                    hideLoading()
                    startActivity(Intent(this, MainActivity::class.java))
                    finishAffinity()
                }
                is Resource.Error -> {
                    hideLoading()
                    // User doesn't exist, go to registration
                    startActivity(Intent(this, RegisterActivity::class.java))
                    finishAffinity()
                }
                is Resource.Loading -> {
                    // Loading handled manually for now
                }
            }
        }
    }
}

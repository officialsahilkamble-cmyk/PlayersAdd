package com.playersadda.app.ui.auth

import android.content.Intent
import com.google.firebase.FirebaseException
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.PhoneAuthCredential
import com.google.firebase.auth.PhoneAuthOptions
import com.google.firebase.auth.PhoneAuthProvider
import com.playersadda.app.databinding.ActivityLoginBinding
import com.playersadda.app.ui.base.BaseActivity
import java.util.concurrent.TimeUnit

class LoginActivity : BaseActivity<ActivityLoginBinding>() {

    private lateinit var auth: FirebaseAuth
    private lateinit var callbacks: PhoneAuthProvider.OnVerificationStateChangedCallbacks

    override fun getViewBinding() = ActivityLoginBinding.inflate(layoutInflater)

    override fun setupUI() {
        auth = FirebaseAuth.getInstance()

        binding.btnGetOtp.setOnClickListener {
            val phone = binding.etPhone.text.toString()
            if (phone.isNotEmpty()) {
                sendOtp(phone)
            } else {
                showToast("Please enter phone number")
            }
        }

        setupCallbacks()
    }

    private fun sendOtp(phone: String) {
        showLoading()
        val options = PhoneAuthOptions.newBuilder(auth)
            .setPhoneNumber("+91$phone")
            .setTimeout(60L, TimeUnit.SECONDS)
            .setActivity(this)
            .setCallbacks(callbacks)
            .build()
        PhoneAuthProvider.verifyPhoneNumber(options)
    }

    private fun setupCallbacks() {
        callbacks = object : PhoneAuthProvider.OnVerificationStateChangedCallbacks() {
            override fun onVerificationCompleted(credential: PhoneAuthCredential) {
                hideLoading()
            }

            override fun onVerificationFailed(e: FirebaseException) {
                hideLoading()
                showToast(e.message ?: "Verification failed")
            }

            override fun onCodeSent(
                verificationId: String,
                token: PhoneAuthProvider.ForceResendingToken
            ) {
                hideLoading()
                val intent = Intent(this@LoginActivity, OtpActivity::class.java)
                intent.putExtra("verificationId", verificationId)
                intent.putExtra("phone", binding.etPhone.text.toString())
                startActivity(intent)
            }
        }
    }
}

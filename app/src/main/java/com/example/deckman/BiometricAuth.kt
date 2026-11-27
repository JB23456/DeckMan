package com.example.deckman

import androidx.biometric.BiometricManager
import androidx.biometric.BiometricManager.Authenticators.BIOMETRIC_WEAK
import androidx.biometric.BiometricManager.Authenticators.DEVICE_CREDENTIAL
import androidx.biometric.BiometricPrompt
import androidx.core.content.ContextCompat
import androidx.fragment.app.FragmentActivity

// WEAK | DEVICE_CREDENTIAL = fingerprint/face, with PIN/pattern/password fallback.
private const val AUTHENTICATORS = BIOMETRIC_WEAK or DEVICE_CREDENTIAL

fun FragmentActivity.authenticate(
    title: String,
    onSuccess: () -> Unit,
    onError: (String) -> Unit = {}
) {
    val canAuth = BiometricManager.from(this).canAuthenticate(AUTHENTICATORS)
    if (canAuth != BiometricManager.BIOMETRIC_SUCCESS) {
        // No lock screen set up, no hardware, etc.
        onError("Set up a screen lock on your device to access this screen.")
        return
    }

    val prompt = BiometricPrompt(
        this,
        ContextCompat.getMainExecutor(this),
        object : BiometricPrompt.AuthenticationCallback() {
            override fun onAuthenticationSucceeded(result: BiometricPrompt.AuthenticationResult) {
                onSuccess()
            }
            override fun onAuthenticationError(errorCode: Int, errString: CharSequence) {
                onError(errString.toString())   // includes user cancelling
            }
        }
    )

    val info = BiometricPrompt.PromptInfo.Builder()
        .setTitle(title)
        .setAllowedAuthenticators(AUTHENTICATORS)
        // Don't call setNegativeButtonText when DEVICE_CREDENTIAL is allowed; it will crash.
        .build()

    prompt.authenticate(info)
}
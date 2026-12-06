package developer007.magdy.sign_upapp

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.widget.doOnTextChanged
import developer007.magdy.sign_upapp.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupListeners()

    }

    private fun setupListeners() {
        // Dynamic Button - doOnTextChanged replaces 15 lines of TextWatcher
        binding.etName.doOnTextChanged { _, _, _, _ -> updateSignUpButtonState() }
        binding.etEmail.doOnTextChanged { _, _, _, _ -> updateSignUpButtonState() }
        binding.etPassword.doOnTextChanged { _, _, _, _ -> updateSignUpButtonState() }
        binding.etConfirmPassword.doOnTextChanged { _, _, _, _ -> updateSignUpButtonState() }

        binding.btnSignUp.setOnClickListener {
            onSignUpClicked()
        }
    }

    private fun updateSignUpButtonState() {
        val isFilled = SignUpValidator.isFormFilled(
            name = binding.etName.text.toString().trim(),
            email = binding.etEmail.text.toString().trim(),
            password = binding.etPassword.text.toString(),
            confirmPassword = binding.etConfirmPassword.text.toString()
        )
        binding.btnSignUp.isEnabled = isFilled
        binding.btnSignUp.alpha = if (isFilled) 1.0f else 0.5f
    }

    private fun onSignUpClicked() {
        val name = binding.etName.text.toString().trim()
        val email = binding.etEmail.text.toString().trim()
        val password = binding.etPassword.text.toString()
        val confirmPassword = binding.etConfirmPassword.text.toString()

        when (val result = SignUpValidator.validate(name, email, password, confirmPassword)) {
            is SignUpValidator.Result.Success -> {
                showMessage(getString(R.string.account_created_successfully), R.color.success)
                Toast.makeText(this, getString(R.string.welcome_format, name), Toast.LENGTH_SHORT).show()
                navigateToWelcome(name, email)
            }
            is SignUpValidator.Result.Error -> {
                showMessage(getString(result.messageRes), R.color.error)
            }
        }
    }

    // One function instead of showError + showSuccess
    private fun showMessage(message: String, colorRes: Int) {
        binding.tvMessage.text = message
        binding.tvMessage.setTextColor(ContextCompat.getColor(this, colorRes))
    }

    private fun navigateToWelcome(name: String, email: String) {
        val intent = Intent(this, WelcomeActivity::class.java).apply {
            putExtra(WelcomeActivity.EXTRA_USER_NAME, name)
            putExtra(WelcomeActivity.EXTRA_USER_EMAIL, email)
        }
        startActivity(intent)
        finish()
    }
}
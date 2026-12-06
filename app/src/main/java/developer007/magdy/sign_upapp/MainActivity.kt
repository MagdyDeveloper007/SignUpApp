package developer007.magdy.sign_upapp

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.util.Patterns
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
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
        // Dynamic Button - TextWatcher on all fields
        val watcher = object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                updateSignUpButtonState()
            }

            override fun afterTextChanged(s: Editable?) {}
        }

        binding.etName.addTextChangedListener(watcher)
        binding.etEmail.addTextChangedListener(watcher)
        binding.etPassword.addTextChangedListener(watcher)
        binding.etConfirmPassword.addTextChangedListener(watcher)

        // Event Handling - Sign Up Click
        binding.btnSignUp.setOnClickListener {
            onSignUpClicked()
        }
    }

    // Dynamic Registration Button - Enabled only when all fields filled
    private fun updateSignUpButtonState() {
        val isFilled = binding.etName.text.toString().trim().isNotEmpty() &&
                binding.etEmail.text.toString().trim().isNotEmpty() &&
                binding.etPassword.text.toString().isNotEmpty() &&
                binding.etConfirmPassword.text.toString().isNotEmpty()

        binding.btnSignUp.isEnabled = isFilled
        binding.btnSignUp.alpha = if (isFilled) 1.0f else 0.5f
    }

    private fun onSignUpClicked() {
        val name = binding.etName.text.toString().trim()
        val email = binding.etEmail.text.toString().trim()
        val password = binding.etPassword.text.toString()
        val confirmPassword = binding.etConfirmPassword.text.toString()

        // Form Validation + Conditional Statements
        when {
            name.isEmpty() -> showError("Please enter your name")
            name.length < 3 -> showError("Name must be at least 3 characters")

            email.isEmpty() -> showError("Please enter email")
            !Patterns.EMAIL_ADDRESS.matcher(email).matches() ->
                showError("Please enter a valid email")

            password.isEmpty() -> showError("Please enter password")
            password.length < 6 ->
                showError("Password must be at least 6 characters")

            confirmPassword.isEmpty() -> showError("Please confirm password")
            // Password Verification
            password != confirmPassword ->
                showError("Passwords do not match")

            else -> {
                // Success - Feedback + Navigation
                showSuccess("Account created successfully!")
                Toast.makeText(this, "Welcome, $name!", Toast.LENGTH_SHORT).show()

                val intent = Intent(this, WelcomeActivity::class.java).apply {
                    putExtra(WelcomeActivity.EXTRA_USER_NAME, name)
                    putExtra(WelcomeActivity.EXTRA_USER_EMAIL, email)
                }
                startActivity(intent)
                finish()
            }
        }
    }

    private fun showError(message: String) {
        binding.tvMessage.text = message
        binding.tvMessage.setTextColor(ContextCompat.getColor(this, R.color.error))
    }

    private fun showSuccess(message: String) {
        binding.tvMessage.text = message
        binding.tvMessage.setTextColor(ContextCompat.getColor(this, R.color.success))
    }
}


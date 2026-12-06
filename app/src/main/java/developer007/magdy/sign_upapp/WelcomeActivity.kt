package developer007.magdy.sign_upapp

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import developer007.magdy.sign_upapp.databinding.ActivityWelcomeBinding

class WelcomeActivity : AppCompatActivity() {
    private lateinit var binding: ActivityWelcomeBinding

    companion object {
        const val EXTRA_USER_NAME = "USER_NAME"
        const val EXTRA_USER_EMAIL = "USER_EMAIL"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityWelcomeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val name = intent.getStringExtra(EXTRA_USER_NAME) ?: getString(R.string.user_default)
        val email = intent.getStringExtra(EXTRA_USER_EMAIL) ?: ""
        binding.tvWelcomeUser.text = getString(R.string.hello_format, name, email)

    }
}
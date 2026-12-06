package developer007.magdy.sign_upapp

import android.util.Patterns

object SignUpValidator {

    const val MIN_NAME_LENGTH = 3
    const val MIN_PASSWORD_LENGTH = 6

    sealed interface Result {
        data object Success : Result
        data class Error(val messageRes: Int) : Result
    }

    fun validate(
        name: String,
        email: String,
        password: String,
        confirmPassword: String
    ): Result {
        return when {
            name.isEmpty() ->
                Result.Error(R.string.please_enter_your_name)

            name.length < MIN_NAME_LENGTH ->
                Result.Error(R.string.name_must_be_at_least_3_characters)

            email.isEmpty() ->
                Result.Error(R.string.please_enter_email)

            !Patterns.EMAIL_ADDRESS.matcher(email).matches() ->
                Result.Error(R.string.please_enter_a_valid_email)

            password.isEmpty() ->
                Result.Error(R.string.please_enter_password)

            password.length < MIN_PASSWORD_LENGTH ->
                Result.Error(R.string.password_must_be_at_least_6_characters)

            confirmPassword.isEmpty() ->
                Result.Error(R.string.please_confirm_password)

            password != confirmPassword ->
                Result.Error(R.string.passwords_do_not_match)

            else -> Result.Success
        }
    }

    fun isFormFilled(
        name: String,
        email: String,
        password: String,
        confirmPassword: String
    ): Boolean {
        return name.isNotBlank() && email.isNotBlank() &&
                password.isNotEmpty() && confirmPassword.isNotEmpty()
    }
}
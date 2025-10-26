package com.example.itstorm

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.OffsetMapping
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.TransformedText
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.Shape
import com.example.itstorm.ui.theme.InstagramProfileCard

@Preview
@Composable
fun MainScreen() {

//    Column(
//        modifier = Modifier
//            .fillMaxSize()
//            .background(Color.Black)
//            .padding(12.dp),
//        horizontalAlignment = Alignment.Start,
//        verticalArrangement = Arrangement.Top
//    ) {
//        Spacer(modifier = Modifier.height(16.dp))
//        Row(
//            modifier = Modifier
//                .fillMaxWidth(),
//            verticalAlignment = Alignment.CenterVertically,
//            horizontalArrangement = Arrangement.Center
//        ) {
//            Text(
//                text = "NYTIMES",
//                fontWeight = FontWeight.Medium,
//                color = Color.White,
//                fontSize = 28.sp,
//            )
//            Image(
//                painter = painterResource(R.drawable.ic_download_icon),
//                contentDescription = ""
//            )
//        }
//        var login by remember { mutableStateOf("") }
//        var password by remember { mutableStateOf("") }
//        var passwordVisible by remember { mutableStateOf(false) }
//        var loginError by remember { mutableStateOf("") }
//        var passwordErrors by remember { mutableStateOf(listOf<String>()) }
//
//        Box(
//            modifier = Modifier
//                .fillMaxWidth()
//                .weight(1f),
//            contentAlignment = Alignment.Center
//        ) {
//            Column(modifier = Modifier.fillMaxWidth()) {
//                TextField(
//                    value = login,
//                    onValueChange = {
//                        login = it
//                        loginError = validateLogin(it)
//                    },
//                    label = { Text(text = "Логин", color = Color(0xFF676767)) },
//                    textStyle = TextStyle(color = Color.White, fontSize = 16.sp),
//                    modifier = Modifier.fillMaxWidth(),
//                    singleLine = true,
//                    isError = loginError.isNotEmpty(),
//                    colors = TextFieldDefaults.colors(
//                        focusedContainerColor = Color.Black,
//                        unfocusedContainerColor = Color.Black,
//                        disabledContainerColor = Color.Black,
//                        errorContainerColor = Color.Black,
//                        focusedTextColor = Color.White,
//                        unfocusedTextColor = Color.White,
//                        cursorColor = Color.White,
//                        focusedIndicatorColor = if (loginError.isNotEmpty()) Color.Red else Color(0xFF343434),
//                        unfocusedIndicatorColor = if (loginError.isNotEmpty()) Color.Red else Color.Gray,
//                    )
//                )
//
//                if (loginError.isNotEmpty()) {
//                    Text(
//                        text = loginError,
//                        color = Color.Red,
//                        fontSize = 12.sp
//                    )
//                }
//                TextField(
//                    value = password,
//                    onValueChange = {
//                        password = it
//                        passwordErrors = validatePassword(it)
//                    },
//                    label = { Text(text = "Пароль", color = Color(0xFF676767)) },
//                    modifier = Modifier.fillMaxWidth(),
//                    textStyle = TextStyle(color = Color.White, fontSize = 16.sp),
//                    singleLine = true,
//                    isError = passwordErrors.isNotEmpty(),
//                    visualTransformation = if (passwordVisible) VisualTransformation.None else AsteriskPasswordVisualTransformation(),
//                    trailingIcon = {
//                        IconButton(onClick = { passwordVisible = !passwordVisible }) {
//                            Icon(
//                                painter = painterResource(id = if (passwordVisible) R.drawable.ic_visibility_off else R.drawable.ic_trailing_icon),
//                                contentDescription = if (passwordVisible) "Скрыть пароль" else "Показать пароль",
//                                tint = Color.Unspecified
//                            )
//                        }
//                    },
//                    colors = TextFieldDefaults.colors(
//                        focusedContainerColor = Color.Black,
//                        unfocusedContainerColor = Color.Black,
//                        disabledContainerColor = Color.Black,
//                        errorContainerColor = Color.Black,
//                        focusedTextColor = Color.White,
//                        unfocusedTextColor = Color.White,
//                        cursorColor = Color.White,
//                        focusedIndicatorColor = if (passwordErrors.isNotEmpty()) Color.Red else Color(0xFF343434),
//                        unfocusedIndicatorColor = if (passwordErrors.isNotEmpty()) Color.Red else Color.Gray,
//                    )
//                )
//
//                val firstPasswordError = passwordErrors.firstOrNull()
//                if (firstPasswordError != null) {
//                    Text(
//                        text = firstPasswordError,
//                        color = Color.Red,
//                        fontSize = 12.sp,
//                        modifier = Modifier.padding(top = 4.dp)
//                    )
//                }
//
//                Spacer(modifier = Modifier.height(16.dp))
//
//                val isFormValid = loginError.isEmpty() && passwordErrors.isEmpty() && login.isNotEmpty() && password.isNotEmpty()
//
//                Button(
//                    onClick = {},
//                    enabled = isFormValid,
//                    shape = RoundedCornerShape(4.dp),
//                    modifier = Modifier.align(Alignment.End),
//                    colors = androidx.compose.material3.ButtonDefaults.buttonColors(
//                        containerColor = Color.White,
//                        contentColor = Color.Black,
//                        disabledContainerColor = Color(0xFF676767),
//                        disabledContentColor = Color(0xFF343434)
//                    )
//                ) {
//                    Text(text = "ВОЙТИ")
//                }
//            }
//        }
//    }
}

class AsteriskPasswordVisualTransformation : VisualTransformation {
    override fun filter(text: AnnotatedString): TransformedText {
        val transformedText = "*".repeat(text.text.length)
        return TransformedText(
            AnnotatedString(transformedText),
            offsetMapping = object : OffsetMapping {
                override fun originalToTransformed(offset: Int) = offset
                override fun transformedToOriginal(offset: Int) = offset
            }
        )
    }
}

fun validateLogin(login: String): String {
    return when {
        login == "Логин_Юзера" -> ""
        !login.all {it.isCyrillic() } -> "Логин пользователя должен быть на кириллице"
        login != "Логин_Юзера" -> "Неверный логин"
        else -> ""
    }
}

fun Char.isCyrillic(): Boolean {
    return this in '\u0400'..'\u04FF' || this == '\u005F'
}

fun validatePassword(password: String): List<String> {
    val errors = mutableListOf<String>()
    if (!password.any { it.isLetter() && it.isLatin() }) {
        errors.add("Пароль должен содержать хотя бы одну латинскую букву")
    }
    if (!password.any { it.isDigit() }) {
        errors.add("Пароль должен содержать хотя бы одну цифру")
    }
    if (password.length < 6) {
        errors.add("Пароль должен содержать не менее 6 символов")
    }
    return errors
}

fun Char.isLatin(): Boolean {
    return this in 'A'..'Z' || this in 'a'..'z'
} 
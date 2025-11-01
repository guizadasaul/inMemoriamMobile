package com.calyrsoft.ucbp1.features.login.presentation

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.calyrsoft.ucbp1.R
import com.calyrsoft.ucbp1.ui.theme.*
import org.koin.androidx.compose.koinViewModel

@Composable
fun LoginScreen(
    modifier: Modifier = Modifier,
    vm: LoginViewModel = koinViewModel()
) {
    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    val state by vm.state.collectAsState()

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(GradientDark, GradientLight),
                    startY = 0f,
                    endY = 1700f
                )
            )
    ) {
        Image(
            painter = painterResource(id = R.drawable.logo_main),
            contentDescription = "InMemoriam Logo",
            modifier = Modifier
                .width(412.dp)
                .height(200.dp)
                .align(Alignment.TopCenter)
                .offset(y = 99.dp),
            contentScale = ContentScale.Fit
        )

        Box(
            modifier = Modifier
                .width(330.dp)
                .height(470.dp)
                .align(Alignment.TopCenter)
                .offset(y = 392.dp)
                .clip(RoundedCornerShape(40.dp))
                .border(4.dp, GoldenBorder, RoundedCornerShape(40.dp))
                .background(FormBackground)
        ) {
            Image(
                painter = painterResource(id = R.drawable.logo_small),
                contentDescription = "Small Logo",
                modifier = Modifier
                    .width(69.dp)
                    .height(59.dp)
                    .align(Alignment.TopCenter)
                    .offset(y = 26.dp),
                contentScale = ContentScale.Fit
            )

            Text(
                text = "Welcome to \nInMemoriam",
                style = MaterialTheme.typography.titleLarge,
                color = TextPrimary,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .align(Alignment.TopCenter)
                    .offset(y = 92.dp)
                    .padding(horizontal = 16.dp)
            )

            Box(
                modifier = Modifier
                    .width(280.dp)
                    .height(45.dp)
                    .align(Alignment.TopCenter)
                    .offset(y = 204.dp)
                    .clip(RoundedCornerShape(40.dp))
                    .background(InputBackground)
                    .padding(horizontal = 14.dp, vertical = 8.dp)
            ) {
                if (username.isEmpty()) {
                    Text(
                        text = "Username",
                        style = MaterialTheme.typography.bodyMedium,
                        color = TextSecondary,
                        modifier = Modifier.align(Alignment.CenterStart)
                    )
                }
                BasicTextField(
                    value = username,
                    onValueChange = { username = it },
                    textStyle = MaterialTheme.typography.bodyMedium.copy(color = TextSecondary),
                    modifier = Modifier.fillMaxWidth()
                )
            }

            Box(
                modifier = Modifier
                    .width(280.dp)
                    .height(45.dp)
                    .align(Alignment.TopCenter)
                    .offset(y = 273.dp)
                    .clip(RoundedCornerShape(40.dp))
                    .background(InputBackground)
                    .padding(horizontal = 14.dp, vertical = 8.dp)
            ) {
                if (password.isEmpty()) {
                    Text(
                        text = "Password",
                        style = MaterialTheme.typography.bodyMedium,
                        color = TextSecondary,
                        modifier = Modifier.align(Alignment.CenterStart)
                    )
                }
                BasicTextField(
                    value = password,
                    onValueChange = { password = it },
                    textStyle = MaterialTheme.typography.bodyMedium.copy(color = TextSecondary),
                    modifier = Modifier.fillMaxWidth()
                )
            }

            Box(
                modifier = Modifier
                    .width(274.dp)
                    .height(56.dp)
                    .align(Alignment.TopCenter)
                    .offset(y = 357.dp)
                    .clip(RoundedCornerShape(40.dp))
                    .border(2.dp, GoldenBorder, RoundedCornerShape(40.dp))
                    .background(ButtonBackground)
                    .clickable { vm.login(username, password) }
                    .padding(vertical = 7.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Log in",
                    style = MaterialTheme.typography.titleMedium,
                    color = TextPrimary
                )
            }
        }

        Text(
            text = "Contact Us",
            style = MaterialTheme.typography.labelLarge,
            color = TextDark,
            modifier = Modifier
                .align(Alignment.TopCenter)
                .offset(y = 816.dp)
                .clickable { }
        )
    }
}

package com.calyrsoft.ucbp1.features.splash.presentation

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.calyrsoft.ucbp1.R
import com.calyrsoft.ucbp1.navigation.Screen
import com.calyrsoft.ucbp1.ui.theme.CormorantGaramond
import com.calyrsoft.ucbp1.ui.theme.TextSecondary
import com.calyrsoft.ucbp1.ui.theme.WelcomeButtonBackground
import com.calyrsoft.ucbp1.ui.theme.WelcomeGoldenBorder

@Composable
fun WelcomeScreen(navController: NavHostController) {
    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        Image(
            painter = painterResource(id = R.drawable.background_welcome),
            contentDescription = "Background",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.FillBounds
        )

        Image(
            painter = painterResource(id = R.drawable.logo_main),
            contentDescription = "InMemoriam Logo",
            modifier = Modifier
                .width(412.dp)
                .height(200.dp)
                .align(Alignment.TopCenter)
                .offset(y = 100.dp),
            contentScale = ContentScale.Fit
        )

        Box(
            modifier = Modifier
                .width(308.dp)
                .height(58.dp)
                .align(Alignment.TopStart)
                .offset(x = 52.dp, y = 751.dp)
                .clip(RoundedCornerShape(40.dp))
                .border(2.dp, WelcomeGoldenBorder, RoundedCornerShape(40.dp))
                .background(WelcomeButtonBackground)
                .clickable {
                    navController.navigate(Screen.Login.route) {
                        popUpTo(Screen.Welcome.route) { inclusive = true }
                    }
                },
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "Log in",
                fontFamily = CormorantGaramond,
                fontWeight = androidx.compose.ui.text.font.FontWeight.Bold,
                fontSize = 27.sp,
                color = TextSecondary
            )
        }

        Text(
            text = buildAnnotatedString {
                withStyle(
                    style = SpanStyle(
                        fontFamily = CormorantGaramond,
                        fontWeight = androidx.compose.ui.text.font.FontWeight.Bold,
                        fontSize = 24.sp,
                        color = TextSecondary
                    )
                ) {
                    append("Join as a ")
                }
                withStyle(
                    style = SpanStyle(
                        fontFamily = CormorantGaramond,
                        fontWeight = androidx.compose.ui.text.font.FontWeight.Bold,
                        fontSize = 24.sp,
                        color = WelcomeGoldenBorder,
                        textDecoration = TextDecoration.Underline
                    )
                ) {
                    append("guest")
                }
            },
            modifier = Modifier
                .align(Alignment.TopStart)
                .offset(x = 139.dp, y = 831.dp)
                .clickable {
                    navController.navigate(Screen.PopularMovies.route) {
                        popUpTo(Screen.Welcome.route) { inclusive = true }
                    }
                }
        )
    }
}

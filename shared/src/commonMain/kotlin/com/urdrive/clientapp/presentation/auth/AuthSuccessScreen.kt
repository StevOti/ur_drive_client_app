package com.urdrive.clientapp.presentation.auth

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.urdrive.clientapp.presentation.theme.UrDriveColors
import com.urdrive.clientapp.presentation.theme.UrDriveTypography

private val AccentPrimary = UrDriveColors.MarketplacePrimary

/**
 * Success screen shown after completing onboarding and email verification.
 * Features a celebration/success Lottie animation and a continue button.
 */
@Composable
fun AuthSuccessScreen(
    isDarkTheme: Boolean,
    onContinue: () -> Unit
) {
    val textColor = if (isDarkTheme) UrDriveColors.FontWhite else UrDriveColors.FontDark
    val subTextColor = if (isDarkTheme) UrDriveColors.Monochromatic07 else UrDriveColors.Monochromatic05

    Column(
        modifier = Modifier
            .fillMaxSize()
            .safeContentPadding()
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Spacer(modifier = Modifier.height(20.dp))

        // Center content with Lottie and success message
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.fillMaxWidth().weight(1f),
            verticalArrangement = Arrangement.Center
        ) {
            Box(
                modifier = Modifier.size(200.dp),
                contentAlignment = Alignment.Center
            ) {
                LottieAnimationView(
                    resourcePath = "drawable/intro_screen_one.json",
                    modifier = Modifier.size(180.dp)
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "You're all set!",
                style = UrDriveTypography.Heading1,
                color = textColor,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = "Your account has been successfully created and verified. Welcome to urDrive!",
                style = UrDriveTypography.ParagraphLargeRegular,
                color = subTextColor,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(horizontal = 16.dp)
            )
        }

        // Continue Button
        Button(
            onClick = onContinue,
            modifier = Modifier.fillMaxWidth().height(52.dp),
            shape = RoundedCornerShape(26.dp),
            colors = ButtonDefaults.buttonColors(containerColor = AccentPrimary)
        ) {
            Text(
                text = "Continue",
                style = UrDriveTypography.ParagraphLargeMedium,
                color = UrDriveColors.FontWhite
            )
        }
    }
}

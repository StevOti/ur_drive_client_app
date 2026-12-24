package com.urdrive.clientapp.presentation.auth

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.urdrive.clientapp.presentation.theme.UrDriveColors
import com.urdrive.clientapp.presentation.theme.UrDriveTypography

private val AccentPrimary = UrDriveColors.MarketplacePrimary

/**
 * Screen for entering the user's first and last name during onboarding.
 * Wrapped in a scrollable container to prevent button deformation when the keyboard is active.
 */
@Composable
fun EnterNameScreen(
    firstName: String,
    onFirstNameChange: (String) -> Unit,
    lastName: String,
    onLastNameChange: (String) -> Unit,
    isDarkTheme: Boolean,
    onBack: () -> Unit,
    onContinue: () -> Unit
) {
    val isValid = firstName.isNotBlank() && lastName.isNotBlank()
    val textColor = if (isDarkTheme) UrDriveColors.FontWhite else UrDriveColors.FontDark
    val subTextColor = if (isDarkTheme) UrDriveColors.Monochromatic07 else UrDriveColors.Monochromatic05
    val borderColor = if (isDarkTheme) UrDriveColors.Monochromatic03 else UrDriveColors.Monochromatic08

    Column(
        modifier = Modifier
            .fillMaxSize()
            .safeContentPadding()
            .padding(20.dp),
        horizontalAlignment = Alignment.Start,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.Start
        ) {
            // --- TOP BAR: Back Button ---
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onBack) {
                    Text(text = "←", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = textColor)
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // --- Lottie Female Avatar Animation aligned left above title ---
            Box(
                modifier = Modifier.fillMaxWidth().height(130.dp),
                contentAlignment = Alignment.CenterStart
            ) {
                LottieAnimationView(
                    resourcePath = "drawable/female_avatar.json",
                    modifier = Modifier.size(120.dp)
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "What's your name?",
                style = UrDriveTypography.Heading2,
                color = textColor
            )

            Spacer(modifier = Modifier.height(24.dp))

            // First Name Field
            Text(text = "First name *", style = UrDriveTypography.ParagraphSmallMedium, color = subTextColor)
            Spacer(modifier = Modifier.height(6.dp))

            TextField(
                value = firstName,
                onValueChange = onFirstNameChange,
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color.Transparent,
                    unfocusedContainerColor = Color.Transparent,
                    disabledContainerColor = Color.Transparent,
                    focusedTextColor = textColor,
                    unfocusedTextColor = textColor,
                    focusedIndicatorColor = AccentPrimary,
                    unfocusedIndicatorColor = borderColor
                ),
                placeholder = { Text("e.g. Alex", color = UrDriveColors.Monochromatic06) }
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Last Name Field
            Text(text = "Last name *", style = UrDriveTypography.ParagraphSmallMedium, color = subTextColor)
            Spacer(modifier = Modifier.height(6.dp))

            TextField(
                value = lastName,
                onValueChange = onLastNameChange,
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color.Transparent,
                    unfocusedContainerColor = Color.Transparent,
                    disabledContainerColor = Color.Transparent,
                    focusedTextColor = textColor,
                    unfocusedTextColor = textColor,
                    focusedIndicatorColor = AccentPrimary,
                    unfocusedIndicatorColor = borderColor
                ),
                placeholder = { Text("e.g. Smith", color = UrDriveColors.Monochromatic06) }
            )

            Spacer(modifier = Modifier.height(16.dp))
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Continue Button
        Button(
            onClick = onContinue,
            enabled = isValid,
            modifier = Modifier.fillMaxWidth().height(52.dp),
            shape = RoundedCornerShape(26.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = AccentPrimary,
                disabledContainerColor = borderColor
            )
        ) {
            Text(
                text = "Continue",
                style = UrDriveTypography.ParagraphLargeMedium,
                color = if (isValid) UrDriveColors.FontWhite else subTextColor
            )
        }
    }
}

package com.urdrive.clientapp.presentation.auth

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.urdrive.clientapp.presentation.theme.UrDriveColors
import com.urdrive.clientapp.presentation.theme.UrDriveTypography
import org.jetbrains.compose.resources.ExperimentalResourceApi
import org.jetbrains.compose.resources.painterResource
import ur_drive_client_app.shared.generated.resources.Res
import ur_drive_client_app.shared.generated.resources.ic_apple
import ur_drive_client_app.shared.generated.resources.ic_apple_dark
import ur_drive_client_app.shared.generated.resources.ic_google

private val AccentPrimary = UrDriveColors.MarketplacePrimary

/**
 * Dedicated Login Screen allowing users to sign in with their phone number,
 * switch country code, or authenticate via Apple / Google.
 * Includes the female avatar Lottie animation aligned left above the title.
 */
@OptIn(ExperimentalResourceApi::class)
@Composable
fun LoginScreen(
    phoneNumber: String,
    onPhoneNumberChange: (String) -> Unit,
    selectedCountry: CountryCode,
    isDarkTheme: Boolean,
    onSelectCountryClick: () -> Unit,
    onBack: () -> Unit,
    onContinue: () -> Unit,
    onDontHaveAccount: () -> Unit
) {
    val isValid = phoneNumber.length >= 7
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
        Column {
            // --- TOP BAR: Left-aligned back button ---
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
                text = "Log in to your account",
                style = UrDriveTypography.Heading2,
                color = textColor
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = "Enter your phone number to sign in and continue",
                style = UrDriveTypography.ParagraphSmallRegular,
                color = subTextColor
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Phone number *",
                style = UrDriveTypography.ParagraphSmallMedium,
                color = subTextColor
            )

            Spacer(modifier = Modifier.height(4.dp))

            // --- PHONE INPUT & COUNTRY CODE SELECTOR ---
            Column(modifier = Modifier.fillMaxWidth()) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .clickable(onClick = onSelectCountryClick)
                            .padding(vertical = 8.dp, horizontal = 2.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text(text = selectedCountry.flag, fontSize = 16.sp)
                            Text(text = selectedCountry.code, style = UrDriveTypography.ParagraphSmallMedium, color = textColor)
                            Text(text = "▼", fontSize = 10.sp, color = subTextColor)
                        }
                    }

                    TextField(
                        value = phoneNumber,
                        onValueChange = onPhoneNumberChange,
                        modifier = Modifier.weight(1f),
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
                        placeholder = { Text("7xx-xxx-xxx", color = UrDriveColors.Monochromatic06) },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
                    )
                }
                HorizontalDivider(modifier = Modifier.fillMaxWidth(), thickness = 1.dp, color = borderColor)
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Redirect to sign up / welcome if user doesn't have an account
            Text(
                text = "Don't have an account?",
                style = UrDriveTypography.ParagraphSmallMedium,
                color = AccentPrimary,
                modifier = Modifier.clickable { onDontHaveAccount() }
            )

            Spacer(modifier = Modifier.height(20.dp))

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

            Spacer(modifier = Modifier.height(16.dp))

            // Divider "or"
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                HorizontalDivider(modifier = Modifier.weight(1f), color = borderColor)
                Text(text = "  or  ", style = UrDriveTypography.ParagraphSmallRegular, color = subTextColor)
                HorizontalDivider(modifier = Modifier.weight(1f), color = borderColor)
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Continue with Apple Button
            OutlinedButton(
                onClick = onContinue,
                modifier = Modifier.fillMaxWidth().height(52.dp),
                shape = RoundedCornerShape(26.dp),
                border = BorderStroke(1.dp, borderColor),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = textColor)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Image(
                        painter = painterResource(if (isDarkTheme) Res.drawable.ic_apple_dark else Res.drawable.ic_apple),
                        contentDescription = null,
                        modifier = Modifier.size(20.dp)
                    )
                    Text(text = "Continue with Apple", style = UrDriveTypography.ParagraphLargeMedium)
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Continue with Google Button
            OutlinedButton(
                onClick = onContinue,
                modifier = Modifier.fillMaxWidth().height(52.dp),
                shape = RoundedCornerShape(26.dp),
                border = BorderStroke(1.dp, borderColor),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = textColor)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Image(
                        painter = painterResource(Res.drawable.ic_google),
                        contentDescription = null,
                        modifier = Modifier.size(20.dp)
                    )
                    Text(text = "Continue with Google", style = UrDriveTypography.ParagraphLargeMedium)
                }
            }
        }

        // Footer Branding
        Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(text = "powered by", style = UrDriveTypography.ParagraphSmallRegular, color = subTextColor)
                Text(text = "urDrive", style = UrDriveTypography.ParagraphSmallMedium, fontWeight = FontWeight.Bold, color = AccentPrimary)
            }
        }
    }
}

package com.urdrive.clientapp.presentation.auth

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.urdrive.clientapp.presentation.theme.UrDriveColors
import com.urdrive.clientapp.presentation.theme.UrDriveTypography

private val AccentPrimary = UrDriveColors.MarketplacePrimary

/**
 * Screen for entering the user's OTP verification code.
 * Wrapped in a scrollable container to prevent button squishing when the keyboard is active.
 */
@Composable
fun EnterOtpScreen(
    otpCode: String,
    onOtpChange: (String) -> Unit,
    phoneNumber: String,
    loginMethod: String,
    isDarkTheme: Boolean,
    onBack: () -> Unit,
    onTryAnotherMethod: () -> Unit,
    onVerified: () -> Unit
) {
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
        // Scrollable top content to prevent squishing when keyboard is open
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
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

            Spacer(modifier = Modifier.height(8.dp))

            // --- OTP Lottie Animation Illustration ---
            Box(
                modifier = Modifier.fillMaxWidth().height(110.dp),
                contentAlignment = Alignment.CenterStart
            ) {
                LottieAnimationView(
                    resourcePath = "drawable/verification_code_otp_v2.json",
                    modifier = Modifier.size(90.dp)
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Enter OTP sent via $loginMethod",
                style = UrDriveTypography.Heading2,
                color = textColor
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = "We've sent OTP code to $phoneNumber",
                style = UrDriveTypography.ParagraphSmallRegular,
                color = subTextColor
            )

            Spacer(modifier = Modifier.height(20.dp))

            Text(text = "OTP *", style = UrDriveTypography.ParagraphSmallMedium, color = subTextColor)
            Spacer(modifier = Modifier.height(6.dp))

            TextField(
                value = otpCode,
                onValueChange = { if (it.length <= 6 && it.all { ch -> ch.isDigit() }) onOtpChange(it) },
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
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
            )

            Spacer(modifier = Modifier.height(14.dp))

            // Resend notification banner
            Surface(
                shape = RoundedCornerShape(8.dp),
                color = if (isDarkTheme) Color(0xFF431407) else Color(0xFFFFF7ED),
                border = BorderStroke(1.dp, if (isDarkTheme) Color(0xFF9A3412) else Color(0xFFFED7AA))
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(12.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(text = "ℹ️", fontSize = 16.sp)
                    Text(
                        text = "There was an issue, so we resent your OTP via WhatsApp. Check your messages.",
                        style = UrDriveTypography.ParagraphSmallRegular,
                        color = if (isDarkTheme) Color(0xFFFFEDD5) else Color(0xFF9A3412)
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedButton(
                onClick = onTryAnotherMethod,
                shape = RoundedCornerShape(20.dp),
                border = BorderStroke(1.dp, borderColor),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = textColor)
            ) {
                Text(text = "Try another method", style = UrDriveTypography.ParagraphSmallMedium)
            }
            
            Spacer(modifier = Modifier.height(16.dp))
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Verify & Continue Button pinned at bottom
        Button(
            onClick = onVerified,
            modifier = Modifier.fillMaxWidth().height(52.dp),
            shape = RoundedCornerShape(26.dp),
            colors = ButtonDefaults.buttonColors(containerColor = AccentPrimary)
        ) {
            Text(text = "Verify & Continue", style = UrDriveTypography.ParagraphLargeMedium, color = UrDriveColors.FontWhite)
        }
    }
}

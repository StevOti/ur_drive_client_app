package com.urdrive.clientapp.presentation.auth

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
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

@Composable
fun OtherLoginMethodsScreen(
    isDarkTheme: Boolean,
    onBack: () -> Unit,
    onSelectMethod: (String) -> Unit,
    onCreateAccount: () -> Unit
) {
    val textColor = if (isDarkTheme) UrDriveColors.FontWhite else UrDriveColors.FontDark
    val subTextColor = if (isDarkTheme) UrDriveColors.Monochromatic07 else UrDriveColors.Monochromatic05
    val surfaceLight = if (isDarkTheme) UrDriveColors.Monochromatic02 else UrDriveColors.Monochromatic09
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
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onBack) {
                    Text(text = "←", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = textColor)
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Other ways to log in",
                style = UrDriveTypography.Heading2,
                color = textColor
            )

            Spacer(modifier = Modifier.height(24.dp))

            OtherMethodCard(icon = "📧", title = "OTP via E-mail", textColor = textColor, surfaceLight = surfaceLight, borderColor = borderColor, onClick = { onSelectMethod("Email") })
            Spacer(modifier = Modifier.height(12.dp))
            OtherMethodCard(icon = "💬", title = "OTP via WhatsApp", textColor = textColor, surfaceLight = surfaceLight, borderColor = borderColor, onClick = { onSelectMethod("WhatsApp") })
            Spacer(modifier = Modifier.height(12.dp))
            OtherMethodCard(icon = "✉️", title = "OTP via SMS", textColor = textColor, surfaceLight = surfaceLight, borderColor = borderColor, onClick = { onSelectMethod("SMS") })

            Spacer(modifier = Modifier.height(32.dp))

            Text(
                text = "Need help?",
                style = UrDriveTypography.Heading3,
                color = textColor
            )

            Spacer(modifier = Modifier.height(12.dp))

            OtherMethodCard(
                icon = "👤",
                title = "This is not my account. I want to create a new account.",
                textColor = textColor,
                surfaceLight = surfaceLight,
                borderColor = borderColor,
                onClick = onCreateAccount
            )
        }

        Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(text = "powered by", style = UrDriveTypography.ParagraphSmallRegular, color = subTextColor)
                Text(text = "urDrive", style = UrDriveTypography.ParagraphSmallMedium, fontWeight = FontWeight.Bold, color = AccentPrimary)
            }
        }
    }
}

@Composable
fun OtherMethodCard(icon: String, title: String, textColor: Color, surfaceLight: Color, borderColor: Color, onClick: () -> Unit) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(12.dp),
        color = surfaceLight,
        border = BorderStroke(1.dp, borderColor)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(16.dp), modifier = Modifier.weight(1f)) {
                Text(text = icon, fontSize = 22.sp)
                Text(text = title, style = UrDriveTypography.ParagraphSmallMedium, color = textColor)
            }
            Text(text = "→", fontSize = 16.sp, color = UrDriveColors.Monochromatic05)
        }
    }
}

package com.urdrive.clientapp.presentation.auth

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.urdrive.clientapp.presentation.theme.UrDriveColors
import com.urdrive.clientapp.presentation.theme.UrDriveTypography

private val AccentPrimary = UrDriveColors.MarketplacePrimary

@Composable
fun CountrySearchBottomSheet(
    isDarkTheme: Boolean,
    onDismiss: () -> Unit,
    onSelectCountry: (CountryCode) -> Unit
) {
    var query by remember { mutableStateOf("") }
    val textColor = if (isDarkTheme) UrDriveColors.FontWhite else UrDriveColors.FontDark
    val subTextColor = if (isDarkTheme) UrDriveColors.Monochromatic07 else UrDriveColors.Monochromatic05
    val sheetBackground = if (isDarkTheme) UrDriveColors.Monochromatic02 else UrDriveColors.Monochromatic10
    val borderColor = if (isDarkTheme) UrDriveColors.Monochromatic03 else UrDriveColors.Monochromatic08

    val countries = listOf(
        CountryCode("Kenya", "+254", "🇰🇪", true),
        CountryCode("United States", "+1", "🇺🇸", true),
        CountryCode("United Kingdom", "+44", "🇬🇧", true),
        CountryCode("Tanzania", "+255", "🇹🇿", false),
        CountryCode("Uganda", "+256", "🇺🇬", false),
        CountryCode("Nigeria", "+234", "🇳🇬", false),
        CountryCode("South Africa", "+27", "🇿🇦", false),
        CountryCode("Indonesia", "+62", "🇮🇩", false),
        CountryCode("Vietnam", "+84", "🇻🇳", false),
        CountryCode("Singapore", "+65", "🇸🇬", false),
        CountryCode("United Arab Emirates", "+971", "🇦🇪", false)
    )

    val filtered = countries.filter { it.name.contains(query, ignoreCase = true) || it.code.contains(query) }

    Surface(
        modifier = Modifier.fillMaxSize().background(Color.Black.copy(alpha = 0.5f)),
        color = Color.Transparent
    ) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.BottomCenter) {
            Surface(
                modifier = Modifier.fillMaxWidth().fillMaxHeight(0.85f),
                shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp),
                color = sheetBackground
            ) {
                Column(
                    modifier = Modifier.fillMaxSize().padding(20.dp)
                ) {
                    Box(
                        modifier = Modifier.fillMaxWidth().height(4.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Box(modifier = Modifier.size(36.dp, 4.dp).clip(RoundedCornerShape(2.dp)).background(borderColor))
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    Text(text = "Search country code", style = UrDriveTypography.Heading3, color = textColor)

                    Spacer(modifier = Modifier.height(16.dp))

                    TextField(
                        value = query,
                        onValueChange = { query = it },
                        placeholder = { Text("Type country name or country code", color = subTextColor) },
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
                        )
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    LazyColumn(
                        modifier = Modifier.weight(1f).fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        item {
                            Text(text = "Popular countries", style = UrDriveTypography.ParagraphSmallMedium, color = subTextColor, modifier = Modifier.padding(vertical = 8.dp))
                        }
                        items(filtered.filter { it.isPopular }) { country ->
                            CountryRow(country = country, textColor = textColor, subTextColor = subTextColor, onClick = { onSelectCountry(country) })
                        }
                        item {
                            Text(text = "All countries", style = UrDriveTypography.ParagraphSmallMedium, color = subTextColor, modifier = Modifier.padding(vertical = 8.dp))
                        }
                        items(filtered.filter { !it.isPopular }) { country ->
                            CountryRow(country = country, textColor = textColor, subTextColor = subTextColor, onClick = { onSelectCountry(country) })
                        }
                    }

                    TextButton(onClick = onDismiss, modifier = Modifier.align(Alignment.CenterHorizontally)) {
                        Text("Close", style = UrDriveTypography.ParagraphSmallMedium, color = AccentPrimary)
                    }
                }
            }
        }
    }
}

@Composable
fun CountryRow(country: CountryCode, textColor: Color, subTextColor: Color, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(vertical = 12.dp, horizontal = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Text(text = country.flag, fontSize = 20.sp)
            Text(text = country.name, style = UrDriveTypography.ParagraphLargeRegular, color = textColor)
        }
        Text(text = country.code, style = UrDriveTypography.ParagraphSmallMedium, color = subTextColor)
    }
}

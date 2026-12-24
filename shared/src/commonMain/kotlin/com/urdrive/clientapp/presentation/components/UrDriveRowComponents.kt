package com.urdrive.clientapp.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.urdrive.clientapp.presentation.theme.UrDriveColors
import com.urdrive.clientapp.presentation.theme.UrDriveTypography

/**
 * ============================================================================
 * PHASE 2 COMPONENT: ROWS (Screenshots 8, 9, 10)
 * Counter rows, review rows, section headers, and content rows with actions & toggles.
 * ============================================================================
 */

@Composable
fun UrDriveSectionHeaderRow(
    title: String,
    modifier: Modifier = Modifier,
    isDarkTheme: Boolean = false,
    showViewAll: Boolean = true,
    onViewAllClick: () -> Unit = {}
) {
    val textColor = if (isDarkTheme) UrDriveColors.FontWhite else UrDriveColors.FontDark

    Row(
        modifier = modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = title.uppercase(),
            style = UrDriveTypography.Heading5,
            color = textColor
        )

        if (showViewAll) {
            TextButton(onClick = onViewAllClick) {
                Text(
                    text = "View all",
                    style = UrDriveTypography.ParagraphSmallMedium,
                    color = UrDriveColors.Brand04
                )
            }
        }
    }
}

@Composable
fun UrDriveContentRow(
    title: String,
    subtitle: String,
    modifier: Modifier = Modifier,
    isDarkTheme: Boolean = false,
    leadingIcon: String = "📁",
    hasArrow: Boolean = true,
    hasToggle: Boolean = false,
    toggleState: Boolean = false,
    onToggleChanged: (Boolean) -> Unit = {},
    onClick: () -> Unit = {}
) {
    val backgroundColor = if (isDarkTheme) UrDriveColors.Monochromatic02 else UrDriveColors.Monochromatic10
    val textColor = if (isDarkTheme) UrDriveColors.FontWhite else UrDriveColors.FontDark
    val subTextColor = if (isDarkTheme) UrDriveColors.Monochromatic07 else UrDriveColors.Monochromatic05

    Card(
        onClick = onClick,
        modifier = modifier.fillMaxWidth(),
        shape = RectangleShape,
        colors = CardDefaults.cardColors(containerColor = backgroundColor)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                modifier = Modifier.weight(1f)
            ) {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(UrDriveColors.Monochromatic09),
                    contentAlignment = Alignment.Center
                ) {
                    Text(text = leadingIcon, fontSize = 18.sp)
                }

                Column {
                    Text(text = title, style = UrDriveTypography.Heading4, color = textColor)
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(text = subtitle, style = UrDriveTypography.ParagraphSmallRegular, color = subTextColor)
                }
            }

            when {
                hasToggle -> {
                    Switch(checked = toggleState, onCheckedChange = onToggleChanged)
                }
                hasArrow -> {
                    Text(text = "→", fontSize = 18.sp, color = subTextColor)
                }
            }
        }
    }
}

/**
 * ============================================================================
 * MARKETPLACE COMPONENT: LISTING ITEM ROW (Neighborfind Design System)
 * Used in Browse & Seller Profile screens for product listings with thumbnail,
 * title, condition, location, price, and status badge.
 * ============================================================================
 */
@Composable
fun UrDriveListingRow(
    title: String,
    subtitle: String,
    price: String,
    modifier: Modifier = Modifier,
    isDarkTheme: Boolean = false,
    statusBadge: String? = null, // e.g. "Sold" or "Available"
    onClick: () -> Unit = {}
) {
    val backgroundColor = if (isDarkTheme) UrDriveColors.Monochromatic02 else UrDriveColors.Monochromatic10
    val textColor = if (isDarkTheme) UrDriveColors.FontWhite else UrDriveColors.FontDark
    val subTextColor = if (isDarkTheme) UrDriveColors.Monochromatic07 else UrDriveColors.Monochromatic05

    Card(
        onClick = onClick,
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = backgroundColor)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.weight(1f)
            ) {
                // Thumbnail image placeholder
                Box(
                    modifier = Modifier
                        .size(64.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(UrDriveColors.Monochromatic08),
                    contentAlignment = Alignment.Center
                ) {
                    Text(text = "🖼️", fontSize = 20.sp)
                }

                Column(modifier = Modifier.weight(1f)) {
                    Text(text = title, style = UrDriveTypography.Heading4, color = textColor)
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(text = subtitle, style = UrDriveTypography.ParagraphSmallRegular, color = subTextColor)
                    Spacer(modifier = Modifier.height(4.dp))
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(text = price, style = UrDriveTypography.Heading6, color = textColor)
                        if (statusBadge != null) {
                            Surface(
                                shape = RoundedCornerShape(4.dp),
                                color = if (statusBadge.equals("Sold", ignoreCase = true)) UrDriveColors.Monochromatic07 else UrDriveColors.Success.copy(alpha = 0.2f)
                            ) {
                                Text(
                                    text = statusBadge,
                                    style = UrDriveTypography.ParagraphSmallMedium.copy(fontSize = 10.sp),
                                    color = if (statusBadge.equals("Sold", ignoreCase = true)) UrDriveColors.FontWhite else UrDriveColors.Success,
                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                )
                            }
                        }
                    }
                }
            }

            Text(text = "→", fontSize = 18.sp, color = subTextColor)
        }
    }
}

/**
 * ============================================================================
 * MARKETPLACE COMPONENT: CATEGORY FILTER CHIP (Neighborfind Design System)
 * Used in Browse screens for filtering categories (Home, Ceramics, Furniture, etc.)
 * with active crimson state and checkmark.
 * ============================================================================
 */
@Composable
fun UrDriveCategoryChip(
    text: String,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    hasCheckmark: Boolean = true
) {
    val backgroundColor = if (isSelected) UrDriveColors.MarketplacePrimary else UrDriveColors.Monochromatic10
    val contentColor = if (isSelected) UrDriveColors.FontWhite else UrDriveColors.FontDark
    val borderColor = if (isSelected) androidx.compose.ui.graphics.Color.Transparent else UrDriveColors.Monochromatic08

    Surface(
        onClick = onClick,
        modifier = modifier,
        shape = RoundedCornerShape(20.dp),
        color = backgroundColor,
        border = if (!isSelected) androidx.compose.foundation.BorderStroke(1.dp, borderColor) else null
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            if (isSelected && hasCheckmark) {
                Text(text = "✓", color = contentColor, fontSize = 14.sp)
            }
            Text(
                text = text,
                style = UrDriveTypography.ParagraphSmallMedium,
                color = contentColor
            )
        }
    }
}


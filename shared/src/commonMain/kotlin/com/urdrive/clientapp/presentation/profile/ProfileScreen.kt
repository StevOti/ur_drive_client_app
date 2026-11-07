package com.urdrive.clientapp.presentation.profile

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.urdrive.clientapp.presentation.components.UrDriveBottomNavigationBar
import com.urdrive.clientapp.presentation.components.UrDriveContentRow
import com.urdrive.clientapp.presentation.components.UrDriveSectionHeaderRow
import com.urdrive.clientapp.presentation.theme.UrDriveColors
import com.urdrive.clientapp.presentation.theme.UrDriveTypography

/**
 * ============================================================================
 * PROFILE SCREEN UI (Based on Figma specs and Phase 1-3 design components)
 * Features: Top Navbar with 3-dot dropdown (Profile, My Cars), horizontal section tabs,
 * profile avatar, stats counters, section headers, content rows, and bottom nav (with Settings).
 * ============================================================================
 */

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(
    isDarkTheme: Boolean = false,
    onNavigate: (String) -> Unit = {}
) {
    var selectedBottomNavIndex by remember { mutableStateOf(4) } // Settings/Profile tab selected
    var menuExpanded by remember { mutableStateOf(false) }
    var selectedTab by remember { mutableStateOf("Section 1") }

    val backgroundColor = if (isDarkTheme) UrDriveColors.Monochromatic01 else UrDriveColors.Monochromatic09
    val surfaceColor = if (isDarkTheme) UrDriveColors.Monochromatic02 else UrDriveColors.Monochromatic10
    val textColor = if (isDarkTheme) UrDriveColors.FontWhite else UrDriveColors.FontDark
    val subTextColor = if (isDarkTheme) UrDriveColors.Monochromatic07 else UrDriveColors.Monochromatic05

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = "Profile",
                            style = UrDriveTypography.Heading2,
                            color = textColor
                        )
                        Text(
                            text = "Manage your account & fleet",
                            style = UrDriveTypography.ParagraphSmallRegular,
                            color = subTextColor
                        )
                    }
                },
                actions = {
                    IconButton(onClick = { /* Search */ }) {
                        Text(text = "🔍", fontSize = 18.sp)
                    }
                    Box {
                        IconButton(onClick = { menuExpanded = true }) {
                            Text(text = "⋯", fontSize = 20.sp, fontWeight = FontWeight.Bold)
                        }
                        DropdownMenu(
                            expanded = menuExpanded,
                            onDismissRequest = { menuExpanded = false }
                        ) {
                            DropdownMenuItem(
                                text = { Text("Profile") },
                                onClick = {
                                    menuExpanded = false
                                    onNavigate("PROFILE")
                                }
                            )
                            DropdownMenuItem(
                                text = { Text("My Cars") },
                                onClick = {
                                    menuExpanded = false
                                    onNavigate("GARAGE")
                                }
                            )
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = surfaceColor)
            )
        },
        bottomBar = {
            // Bottom navigation footer replacing profile with settings icon
            UrDriveBottomNavigationBar(
                selectedIndex = selectedBottomNavIndex,
                onItemSelected = { index ->
                    selectedBottomNavIndex = index
                    when (index) {
                        0 -> onNavigate("HOME")
                        4 -> onNavigate("SETTINGS")
                    }
                },
                isDarkTheme = isDarkTheme
            )
        },
        containerColor = backgroundColor
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .verticalScroll(rememberScrollState())
                .padding(bottom = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            // --- 1. Horizontal Section Tabs ---
            val tabs = listOf("Section 1", "Section 2", "Section 3", "Section 4", "Section 5")
            LazyRow(
                modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(tabs) { tab ->
                    val isSelected = tab == selectedTab
                    Surface(
                        onClick = { selectedTab = tab },
                        shape = RoundedCornerShape(20.dp),
                        color = if (isSelected) UrDriveColors.Brand04 else surfaceColor
                    ) {
                        Text(
                            text = tab,
                            style = UrDriveTypography.ParagraphSmallMedium,
                            color = if (isSelected) UrDriveColors.FontWhite else textColor,
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                        )
                    }
                }
            }

            // --- 2. Profile Avatar Placeholder ---
            Spacer(modifier = Modifier.height(8.dp))
            Box(
                modifier = Modifier
                    .size(100.dp)
                    .clip(CircleShape)
                    .background(surfaceColor),
                contentAlignment = Alignment.Center
            ) {
                Text(text = "👤", fontSize = 48.sp)
            }

            // --- 3. Full Name & Role ---
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = "Full Name",
                    style = UrDriveTypography.Heading1,
                    color = textColor
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "User role",
                    style = UrDriveTypography.ParagraphSmallRegular,
                    color = subTextColor
                )
            }

            // --- 4. Counter Row (Stats) ---
            Card(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = surfaceColor)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceAround,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(text = "Label", style = UrDriveTypography.ParagraphSmallRegular, color = subTextColor)
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(text = "1986", style = UrDriveTypography.Heading3, color = textColor)
                    }
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(text = "Label", style = UrDriveTypography.ParagraphSmallRegular, color = subTextColor)
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(text = "2728", style = UrDriveTypography.Heading3, color = textColor)
                    }
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(text = "Label", style = UrDriveTypography.ParagraphSmallRegular, color = subTextColor)
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(text = "902", style = UrDriveTypography.Heading3, color = textColor)
                    }
                }
            }

            // --- 5. Section Header with View All ---
            UrDriveSectionHeaderRow(
                title = "Section Header",
                isDarkTheme = isDarkTheme,
                showViewAll = true,
                onViewAllClick = { /* View all */ }
            )

            // --- 6. Content Rows ---
            Column(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                UrDriveContentRow(
                    title = "Row Header",
                    subtitle = "Body copy description",
                    isDarkTheme = isDarkTheme,
                    leadingIcon = "👤",
                    hasArrow = true,
                    onClick = { /* Row click */ }
                )
                UrDriveContentRow(
                    title = "Row Header",
                    subtitle = "Body copy description",
                    isDarkTheme = isDarkTheme,
                    leadingIcon = "🚗",
                    hasArrow = true,
                    onClick = { /* Row click */ }
                )
            }
        }
    }
}

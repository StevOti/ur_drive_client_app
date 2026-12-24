package com.urdrive.clientapp.presentation.auth

import androidx.compose.animation.*
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.urdrive.clientapp.presentation.theme.UrDriveColors
import com.urdrive.clientapp.presentation.theme.UrDriveTypography
import io.github.alexzhirkevich.compottie.LottieCompositionSpec
import io.github.alexzhirkevich.compottie.animateLottieCompositionAsState
import io.github.alexzhirkevich.compottie.rememberLottieComposition
import io.github.alexzhirkevich.compottie.rememberLottiePainter
import kotlinx.coroutines.delay
import org.jetbrains.compose.resources.ExperimentalResourceApi
import ur_drive_client_app.shared.generated.resources.Res

private val AccentPrimary = UrDriveColors.MarketplacePrimary

/**
 * Steps / screens in the onboarding and authentication flow.
 */
enum class AuthStep {
    WELCOME_PAGER,
    LOGIN,
    PHONE_ENTRY,
    COUNTRY_CODE_SEARCH,
    OTHER_LOGIN_METHODS,
    ENTER_OTP,
    ENTER_NAME,
    ENTER_EMAIL,
    SUCCESS
}

/**
 * Represents a country and its international dialing code with flag.
 */
data class CountryCode(
    val name: String,
    val code: String,
    val flag: String,
    val isPopular: Boolean = false
)

/**
 * Data structure representing a single page in the onboarding welcome carousel.
 */
data class WelcomePageData(
    val title: String,
    val subtitle: String,
    val lottiePath: String
)

/**
 * Orchestrator composable that manages state and smooth animated transitions across all onboarding and auth screens.
 */
@Composable
fun UrDriveOnboardingFlow(
    onFinishOnboarding: () -> Unit
) {
    val isDarkTheme = isSystemInDarkTheme()
    var currentStep by remember { mutableStateOf(AuthStep.WELCOME_PAGER) }
    var selectedCountry by remember { mutableStateOf(CountryCode("Kenya", "+254", "🇰🇪", true)) }
    var phoneNumber by remember { mutableStateOf("") }
    var otpCode by remember { mutableStateOf("8591") }
    var firstName by remember { mutableStateOf("") }
    var lastName by remember { mutableStateOf("") }
    var userEmail by remember { mutableStateOf("") }
    var selectedLoginMethod by remember { mutableStateOf("SMS") }
    var showCountrySearch by remember { mutableStateOf(false) }

    val backgroundColor = if (isDarkTheme) UrDriveColors.Monochromatic01 else UrDriveColors.Monochromatic10

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = backgroundColor
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            // Smooth AnimatedContent transition between auth flow screens
            AnimatedContent(
                targetState = currentStep,
                transitionSpec = {
                    (fadeIn(animationSpec = tween(400)) + slideInHorizontally(animationSpec = tween(400)) { width -> width / 4 })
                        .togetherWith(fadeOut(animationSpec = tween(400)) + slideOutHorizontally(animationSpec = tween(400)) { width -> -width / 4 })
                },
                label = "AuthStepTransition"
            ) { step ->
                when (step) {
                    AuthStep.WELCOME_PAGER -> {
                        WelcomeScreen(
                            isDarkTheme = isDarkTheme,
                            onLoginClick = { currentStep = AuthStep.LOGIN },
                            onSignUpClick = { currentStep = AuthStep.PHONE_ENTRY }
                        )
                    }
                    AuthStep.LOGIN -> {
                        LoginScreen(
                            phoneNumber = phoneNumber,
                            onPhoneNumberChange = { phoneNumber = it },
                            selectedCountry = selectedCountry,
                            isDarkTheme = isDarkTheme,
                            onSelectCountryClick = { showCountrySearch = true },
                            onBack = { currentStep = AuthStep.WELCOME_PAGER },
                            onContinue = { currentStep = AuthStep.ENTER_OTP },
                            onDontHaveAccount = { currentStep = AuthStep.WELCOME_PAGER }
                        )
                    }
                    AuthStep.PHONE_ENTRY -> {
                        PhoneEntryScreen(
                            phoneNumber = phoneNumber,
                            onPhoneNumberChange = { phoneNumber = it },
                            selectedCountry = selectedCountry,
                            isDarkTheme = isDarkTheme,
                            onSelectCountryClick = { showCountrySearch = true },
                            onBack = { currentStep = AuthStep.WELCOME_PAGER },
                            onContinue = { currentStep = AuthStep.ENTER_OTP },
                            onAlreadyHaveAccount = { currentStep = AuthStep.WELCOME_PAGER }
                        )
                    }
                    AuthStep.COUNTRY_CODE_SEARCH -> {
                        // Managed via bottom sheet overlay
                    }
                    AuthStep.OTHER_LOGIN_METHODS -> {
                        OtherLoginMethodsScreen(
                            isDarkTheme = isDarkTheme,
                            onBack = { currentStep = AuthStep.PHONE_ENTRY },
                            onSelectMethod = { method ->
                                selectedLoginMethod = method
                                currentStep = AuthStep.ENTER_OTP
                            },
                            onCreateAccount = { currentStep = AuthStep.ENTER_NAME }
                        )
                    }
                    AuthStep.ENTER_OTP -> {
                        EnterOtpScreen(
                            otpCode = otpCode,
                            onOtpChange = { otpCode = it },
                            phoneNumber = "+254******678",
                            loginMethod = selectedLoginMethod,
                            isDarkTheme = isDarkTheme,
                            onBack = { currentStep = AuthStep.PHONE_ENTRY },
                            onTryAnotherMethod = { currentStep = AuthStep.OTHER_LOGIN_METHODS },
                            onVerified = { currentStep = AuthStep.ENTER_NAME }
                        )
                    }
                    AuthStep.ENTER_NAME -> {
                        EnterNameScreen(
                            firstName = firstName,
                            onFirstNameChange = { firstName = it },
                            lastName = lastName,
                            onLastNameChange = { lastName = it },
                            isDarkTheme = isDarkTheme,
                            onBack = { currentStep = AuthStep.PHONE_ENTRY },
                            onContinue = { currentStep = AuthStep.ENTER_EMAIL }
                        )
                    }
                    AuthStep.ENTER_EMAIL -> {
                        EnterEmailScreen(
                            email = userEmail,
                            onEmailChange = { userEmail = it },
                            isDarkTheme = isDarkTheme,
                            onBack = { currentStep = AuthStep.ENTER_NAME },
                            onContinue = { currentStep = AuthStep.SUCCESS }
                        )
                    }
                    AuthStep.SUCCESS -> {
                        AuthSuccessScreen(
                            isDarkTheme = isDarkTheme,
                            onContinue = onFinishOnboarding
                        )
                    }
                }
            }

            if (showCountrySearch) {
                CountrySearchBottomSheet(
                    isDarkTheme = isDarkTheme,
                    onDismiss = { showCountrySearch = false },
                    onSelectCountry = { country ->
                        selectedCountry = country
                        showCountrySearch = false
                    }
                )
            }
        }
    }
}

/**
 * Renders an optimized Lottie animation from JSON resource paths using Compottie.
 */
@OptIn(ExperimentalResourceApi::class)
@Composable
fun LottieAnimationView(resourcePath: String, modifier: Modifier = Modifier) {
    var jsonString by remember(resourcePath) { mutableStateOf("") }
    var hasError by remember(resourcePath) { mutableStateOf(false) }

    // Load Lottie JSON bytes asynchronously from resources
    LaunchedEffect(resourcePath) {
        try {
            val bytes = Res.readBytes(resourcePath)
            jsonString = bytes.decodeToString()
        } catch (_: Exception) {
            hasError = true
        }
    }

    when {
        hasError -> {
            Box(modifier = modifier, contentAlignment = Alignment.Center) {
                Text(text = "✨", fontSize = 48.sp)
            }
        }
        jsonString.isNotEmpty() -> {
            val composition by rememberLottieComposition(
                spec = LottieCompositionSpec.JsonString(jsonString)
            )
            val progress by animateLottieCompositionAsState(
                composition = composition,
                iterations = Int.MAX_VALUE
            )

            val painter = rememberLottiePainter(
                composition = composition,
                progress = { progress }
            )

            Image(
                painter = painter,
                contentDescription = null,
                contentScale = ContentScale.Fit,
                modifier = modifier
            )
        }
        else -> {
            Box(modifier = modifier, contentAlignment = Alignment.Center) {
                CircularProgressIndicator(modifier = Modifier.size(36.dp), color = AccentPrimary)
            }
        }
    }
}

/**
 * Welcome / Intro screen featuring an auto-sliding Lottie animation carousel,
 * language selector dropdown, terms of service notice, and primary login/signup actions.
 */
@Composable
fun WelcomeScreen(
    isDarkTheme: Boolean,
    onLoginClick: () -> Unit,
    onSignUpClick: () -> Unit
) {
    val textColor = if (isDarkTheme) UrDriveColors.FontWhite else UrDriveColors.FontDark
    val subTextColor = if (isDarkTheme) UrDriveColors.Monochromatic07 else UrDriveColors.Monochromatic05
    val borderColor = if (isDarkTheme) UrDriveColors.Monochromatic03 else UrDriveColors.Monochromatic08

    var activePageIndex by remember { mutableStateOf(0) }
    var selectedLanguage by remember { mutableStateOf("English") }
    var languageMenuExpanded by remember { mutableStateOf(false) }

    // Carousel pages definition
    val pages = listOf(
        WelcomePageData(
            title = "Welcome to urDrive!",
            subtitle = "Your go-to app for seamless vehicle management, local services, and marketplace finds.",
            lottiePath = "drawable/intro_screen_one.json"
        ),
        WelcomePageData(
            title = "Boost Productivity",
            subtitle = "Simplify tasks, book services, and stay ahead with powerful tools.",
            lottiePath = "drawable/intro_screen_two.json"
        ),
        WelcomePageData(
            title = "Secure Local Payments",
            subtitle = "Pay securely, message sellers instantly, and coordinate local pickups.",
            lottiePath = "drawable/intro_screen_three.json"
        )
    )

    // Automatically advance carousel page every 5 seconds
    LaunchedEffect(pages.size) {
        while (true) {
            delay(5000L)
            activePageIndex = (activePageIndex + 1) % pages.size
        }
    }

    val currentPage = pages[activePageIndex]

    Column(
        modifier = Modifier
            .fillMaxSize()
            .safeContentPadding()
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        // --- TOP BAR: Language Selector ---
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.End,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box {
                OutlinedButton(
                    onClick = { languageMenuExpanded = true },
                    shape = RoundedCornerShape(20.dp),
                    border = BorderStroke(1.dp, borderColor),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = textColor),
                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp),
                    modifier = Modifier.height(32.dp)
                ) {
                    Text(text = "🌐 $selectedLanguage", style = UrDriveTypography.ParagraphSmallRegular)
                }

                DropdownMenu(
                    expanded = languageMenuExpanded,
                    onDismissRequest = { languageMenuExpanded = false }
                ) {
                    listOf("English", "Swahili", "French", "Spanish").forEach { language ->
                        DropdownMenuItem(
                            text = { Text(language) },
                            onClick = {
                                selectedLanguage = language
                                languageMenuExpanded = false
                            }
                        )
                    }
                }
            }
        }

        // --- CENTER: Lottie Animation Carousel & Indicators ---
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .fillMaxWidth()
                .clickable {
                    activePageIndex = (activePageIndex + 1) % pages.size
                }
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(260.dp),
                contentAlignment = Alignment.Center
            ) {
                LottieAnimationView(
                    resourcePath = currentPage.lottiePath,
                    modifier = Modifier.size(240.dp)
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = currentPage.title,
                style = UrDriveTypography.Heading2,
                color = textColor,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = currentPage.subtitle,
                style = UrDriveTypography.ParagraphLargeRegular,
                color = subTextColor,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(horizontal = 16.dp)
            )

            Spacer(modifier = Modifier.height(20.dp))

            // Carousel Indicator Dots
            Row(
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                repeat(pages.size) { idx ->
                    val isActive = idx == activePageIndex
                    Box(
                        modifier = Modifier
                            .size(if (isActive) 18.dp else 6.dp, 6.dp)
                            .clip(RoundedCornerShape(3.dp))
                            .background(if (isActive) AccentPrimary else borderColor)
                    )
                }
            }
        }

        // --- BOTTOM: Terms & Login / Sign Up Actions ---
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = "By continuing, I consent to my personal data processing according to urDrive's Terms of Service & Privacy Notice.",
                style = UrDriveTypography.ParagraphSmallRegular.copy(fontSize = 11.sp),
                color = subTextColor,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(horizontal = 12.dp)
            )

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = onLoginClick,
                modifier = Modifier.fillMaxWidth().height(52.dp),
                shape = RoundedCornerShape(26.dp),
                colors = ButtonDefaults.buttonColors(containerColor = AccentPrimary)
            ) {
                Text(text = "Log in", style = UrDriveTypography.ParagraphLargeMedium, color = UrDriveColors.FontWhite)
            }

            Spacer(modifier = Modifier.height(10.dp))

            OutlinedButton(
                onClick = onSignUpClick,
                modifier = Modifier.fillMaxWidth().height(52.dp),
                shape = RoundedCornerShape(26.dp),
                border = BorderStroke(1.5.dp, AccentPrimary),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = AccentPrimary)
            ) {
                Text(text = "Sign up", style = UrDriveTypography.ParagraphLargeMedium)
            }
        }
    }
}

package com.example.honowa.presentation.common.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.googlefonts.Font
import androidx.compose.ui.text.googlefonts.GoogleFont
import com.example.honowa.R

// フォントは丸ゴシックの「Zen Maru Gothic」。ファイルはアプリに入れず、
// Google Play 開発者サービスから取り寄せる（ダウンロード式）。届くまでは標準フォントで表示される
private val fontProvider = GoogleFont.Provider(
    providerAuthority = "com.google.android.gms.fonts",
    providerPackage = "com.google.android.gms",
    certificates = R.array.com_google_android_gms_fonts_certs,
)

private val zenMaruGothic = GoogleFont("Zen Maru Gothic")

val HonowaFontFamily = FontFamily(
    Font(googleFont = zenMaruGothic, fontProvider = fontProvider, weight = FontWeight.Normal),
    Font(googleFont = zenMaruGothic, fontProvider = fontProvider, weight = FontWeight.Medium),
    Font(googleFont = zenMaruGothic, fontProvider = fontProvider, weight = FontWeight.Bold),
)

private val base = Typography()

// Material3 の文字の種類 15 個から、フォントだけを差し替える
val HonowaTypography = Typography(
    displayLarge = base.displayLarge.copy(fontFamily = HonowaFontFamily),
    displayMedium = base.displayMedium.copy(fontFamily = HonowaFontFamily),
    displaySmall = base.displaySmall.copy(fontFamily = HonowaFontFamily),
    headlineLarge = base.headlineLarge.copy(fontFamily = HonowaFontFamily),
    headlineMedium = base.headlineMedium.copy(fontFamily = HonowaFontFamily),
    headlineSmall = base.headlineSmall.copy(fontFamily = HonowaFontFamily),
    titleLarge = base.titleLarge.copy(fontFamily = HonowaFontFamily, fontWeight = FontWeight.Bold),
    titleMedium = base.titleMedium.copy(fontFamily = HonowaFontFamily, fontWeight = FontWeight.Bold),
    titleSmall = base.titleSmall.copy(fontFamily = HonowaFontFamily),
    bodyLarge = base.bodyLarge.copy(fontFamily = HonowaFontFamily),
    bodyMedium = base.bodyMedium.copy(fontFamily = HonowaFontFamily),
    bodySmall = base.bodySmall.copy(fontFamily = HonowaFontFamily),
    labelLarge = base.labelLarge.copy(fontFamily = HonowaFontFamily, fontWeight = FontWeight.Bold),
    labelMedium = base.labelMedium.copy(fontFamily = HonowaFontFamily),
    labelSmall = base.labelSmall.copy(fontFamily = HonowaFontFamily),
)

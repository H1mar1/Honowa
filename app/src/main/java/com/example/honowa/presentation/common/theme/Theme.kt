package com.example.honowa.presentation.common.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

// 今はライトのみ。ダークモードはバックログ（要件定義書 §7）で検討する。
// 端末の壁紙から色を取る「ダイナミックカラー」は、ほんのわの色を保つために使わない
private val HonowaColorScheme = lightColorScheme(
    primary = RibbonPink,
    onPrimary = Cocoa,
    primaryContainer = RibbonPinkPale,
    onPrimaryContainer = RibbonPinkDeep,
    secondary = Mint,
    onSecondary = MintDeep,
    secondaryContainer = MintPale,
    onSecondaryContainer = MintDeep,
    tertiary = Lavender,
    onTertiary = LavenderDeep,
    tertiaryContainer = LavenderPale,
    onTertiaryContainer = LavenderDeep,
    background = Cream,
    onBackground = Cocoa,
    surface = Cream,
    onSurface = Cocoa,
    surfaceVariant = Oatmeal,
    onSurfaceVariant = CocoaSoft,
    surfaceContainerLowest = CreamSurface,
    surfaceContainerLow = CreamSurface,
    surfaceContainer = CreamSurface,
    surfaceContainerHigh = Oatmeal,
    surfaceContainerHighest = Oatmeal,
    outline = Latte,
    outlineVariant = Oatmeal,
    error = Berry,
    errorContainer = BerryPale,
)

@Composable
fun HonowaTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = HonowaColorScheme,
        typography = HonowaTypography,
        shapes = HonowaShapes,
        content = content,
    )
}

package com.example.honowa.presentation.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.CollectionsBookmark
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.People
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.outlined.BarChart
import androidx.compose.material.icons.outlined.CollectionsBookmark
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.People
import androidx.compose.material.icons.outlined.Search
import androidx.compose.ui.graphics.vector.ImageVector

/** 下の 5 つのタブ（要件定義書 §5）。並び順がそのまま画面の並びになる */
enum class BottomTab(
    val route: String,
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
) {
    HOME(Routes.HOME, "ホーム", Icons.Filled.Home, Icons.Outlined.Home),
    SHELF(Routes.SHELF, "本棚", Icons.Filled.CollectionsBookmark, Icons.Outlined.CollectionsBookmark),
    RECORD(Routes.RECORD, "記録", Icons.Filled.BarChart, Icons.Outlined.BarChart),
    COMMUNITY(Routes.COMMUNITY, "みんな", Icons.Filled.People, Icons.Outlined.People),
    SEARCH(Routes.SEARCH, "さがす", Icons.Filled.Search, Icons.Outlined.Search),
}

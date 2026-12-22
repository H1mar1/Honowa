package com.example.honowa

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

/**
 * アプリ全体の入口。@HiltAndroidApp を付けると、Hilt がここを起点に
 * 部品（Repository など）を作って配れるようになる。
 */
@HiltAndroidApp
class HonowaApplication : Application()

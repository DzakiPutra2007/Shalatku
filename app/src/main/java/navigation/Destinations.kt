package com.example.shalatku.navigation

import kotlinx.serialization.Serializable

@Serializable
object Home

@Serializable
object Tracker

@Serializable
object Tasbih

// Dinamai LogRoute agar tidak bentrok dengan android.util.Log saat import
@Serializable
object LogRoute

@Serializable
data class PrayerDetail(val name: String)
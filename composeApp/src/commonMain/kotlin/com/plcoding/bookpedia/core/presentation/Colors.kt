package com.plcoding.bookpedia.core.presentation

import androidx.compose.ui.graphics.Color

val DarkBlue = Color(0xFF0B405E)
val DesertWhite = Color(0xFFF7F7F7)
val SandYellow = Color(0xFFFFBD64)
val LightBlue = Color(0xFF9AD9FF)

// Presentation (View) -> Domain <- Data (Model)

// Presentation layer contain UI code like XML, Jetpack Composer and ViewModel
// Data layer contain local database, api network client and repository
// Domain layer is the inner layer between Data and Presentation contain Business Logic, Data class or Business Model

// These three layers will be included in each feature module
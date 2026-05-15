package com.hastakala.shop.ui.navigation

sealed class Route(val path: String) {
    data object Splash : Route("splash")
    data object Home : Route("home")
    data object AddSale : Route("add_sale")
    data object Dashboard : Route("dashboard")
    data object Income : Route("income")
}


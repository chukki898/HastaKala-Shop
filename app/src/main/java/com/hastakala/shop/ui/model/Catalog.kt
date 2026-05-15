package com.hastakala.shop.ui.model

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Backpack
import androidx.compose.material.icons.outlined.Brush
import androidx.compose.material.icons.outlined.Checkroom
import androidx.compose.material.icons.outlined.Extension
import androidx.compose.material.icons.outlined.LocalMall
import androidx.compose.material.icons.outlined.Style
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import com.hastakala.shop.ui.theme.AccentBlue
import com.hastakala.shop.ui.theme.AccentOrange
import com.hastakala.shop.ui.theme.AccentPink
import com.hastakala.shop.ui.theme.AccentPurple

data class ProductItem(
    val name: String,
    val icon: ImageVector,
)

object Catalog {
    val products: List<ProductItem> = listOf(
        ProductItem("Bag", Icons.Outlined.LocalMall),
        ProductItem("Keychain", Icons.Outlined.Extension),
        ProductItem("Bracelet", Icons.Outlined.Style),
        ProductItem("Handmade Art", Icons.Outlined.Brush),
        ProductItem("Pouch", Icons.Outlined.Backpack),
        ProductItem("Cloth Item", Icons.Outlined.Checkroom),
    )

    // Stored in DB as simple names for beginner-friendly Room usage.
    val colorOptions: List<Pair<String, Color>> = listOf(
        "Purple" to AccentPurple,
        "Blue" to AccentBlue,
        "Orange" to AccentOrange,
        "Pink" to AccentPink,
        "White" to Color(0xFFF1F3FF),
        "Green" to Color(0xFF34D399),
    )
}


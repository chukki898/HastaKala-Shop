package com.hastakala.shop.domain

data class LabeledCount(
    val label: String,
    val count: Int,
    val percentage: Int = 0,
)

data class BestHighlight(
    val title: String,
    val value: String,
    val supporting: String,
)


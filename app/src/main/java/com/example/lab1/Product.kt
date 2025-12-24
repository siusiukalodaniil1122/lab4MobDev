package com.example.lab1

sealed class Product(
    open val id: Int,
    open val name: String,
    open val price: Double,
    open val category: String,
    open val brand: String
)

data class RegularProduct(
    override val id: Int,
    override val name: String,
    override val price: Double,
    override val category: String,
    override val brand: String,
    val inStock: Boolean,
    val description: String
) : Product(id, name, price, category, brand)

data class PromotionProduct(
    override val id: Int,
    override val name: String,
    override val price: Double,
    override val category: String,
    override val brand: String,
    val oldPrice: Double,
    val discountPercent: Int,
    val promotionEndDate: String,
    val description: String
) : Product(id, name, price, category, brand)
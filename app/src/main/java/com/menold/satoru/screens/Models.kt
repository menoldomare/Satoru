package com.example.trailora

data class Product(
    val id: Int,
    val name: String,
    val price: Int,
    val oldPrice: Int?,
    val rating: Double,
    val reviews: Int,
    val imageUrl: String,
    val discount: String? = null
)

object SampleProducts {
    val all = listOf(
        Product(1, "Summit Backpack", 129, 159, 4.8, 320,
            "https://images.unsplash.com/photo-1553062407-98eeb64c6a62?w=900", "20% OFF"),
        Product(2, "Explorer Pro", 99, 120, 4.6, 210,
            "https://images.unsplash.com/photo-1622560480654-d96214fdc887?w=900", "20% OFF"),
        Product(3, "Trail Daypack", 79, null, 4.7, 184,
            "https://images.unsplash.com/photo-1581605405669-faae3f9da5b4?w=900"),
        Product(4, "Alpine Carry", 115, null, 4.5, 96,
            "https://images.unsplash.com/photo-1472396961693-142e6e269027?w=900")
    )
}

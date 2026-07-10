package gbcorp.c001.vertexaegis.hub.data.repository

import gbcorp.c001.vertexaegis.hub.data.model.Product
import gbcorp.c001.vertexaegis.hub.data.model.ProductCategory
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

class ProductRepository {
    private val products: List<Product> = listOf(
        Product(
            id = 1,
            title = "Cold-Pressed Olive Oil — 750ml",
            description = "Single-estate extra virgin olive oil, cold-pressed within hours of harvest. Peppery finish with notes of green tomato and almond. Ideal for finishing dishes or dipping. Bottled in dark glass to preserve freshness.",
            category = ProductCategory.PANTRY,
            price = 14.50,
            imageUrl = "https://images.unsplash.com/photo-1585386959984-a4155224a1ad?w=800",
        ),
        Product(
            id = 2,
            title = "Smart Fitness Tracker Band",
            description = "Lightweight wrist band with heart-rate monitoring, sleep tracking, and 14-day battery life. Syncs with a companion app over Bluetooth. Water resistant to 50 metres, ideal for swimming and running.",
            category = ProductCategory.TECH,
            price = 39.99,
            imageUrl = "https://images.unsplash.com/photo-1523275335684-37898b6baf30?w=800",
        ),
        Product(
            id = 3,
            title = "Linen Blend Summer Shirt",
            description = "Breathable linen-cotton blend shirt with a relaxed fit and mother-of-pearl buttons. Garment-dyed for a soft, lived-in look. Machine washable. Available in S, M, L, XL.",
            category = ProductCategory.APPAREL,
            price = 34.00,
            imageUrl = "https://images.unsplash.com/photo-1602143407151-7111542de6e8?w=800",
        ),
        Product(
            id = 4,
            title = "Ceramic Pour-Over Dripper Set",
            description = "Hand-glazed ceramic dripper with matching mug and 40 paper filters. Slow, even extraction for a cleaner cup. Dishwasher and microwave safe. Fits most standard carafes.",
            category = ProductCategory.LIVING,
            price = 27.50,
            imageUrl = "https://images.unsplash.com/photo-1556742049-0cfed4f6a45d?w=800",
        ),
        Product(
            id = 5,
            title = "Magnesium Sleep Support Capsules",
            description = "Magnesium glycinate blended with L-theanine to support relaxation and restful sleep. 60 vegetarian capsules, third-party tested. Non-drowsy formula, suitable for nightly use.",
            category = ProductCategory.WELLNESS,
            price = 21.00,
            imageUrl = "https://images.unsplash.com/photo-1556228453-efd6c1ff04f6?w=800",
        ),
        Product(
            id = 6,
            title = "Portable Espresso Maker",
            description = "Manual, battery-free espresso maker for travel and camping. Compatible with ground coffee and compostable pods. Compact enough for a backpack side pocket. Includes travel pouch.",
            category = ProductCategory.PANTRY,
            price = 32.99,
            imageUrl = "https://images.unsplash.com/photo-1587440871875-191322ee64b0?w=800",
        ),
        Product(
            id = 7,
            title = "Noise-Isolating Studio Headphones",
            description = "Over-ear headphones with 40mm drivers, passive noise isolation, and a foldable travel design. Detachable braided cable included. Plush memory-foam ear cushions for extended wear.",
            category = ProductCategory.TECH,
            price = 64.95,
            imageUrl = "https://images.unsplash.com/photo-1542291026-7eec264c27ff?w=800",
        ),
        Product(
            id = 8,
            title = "Merino Wool Crew Jumper",
            description = "Fine-gauge merino wool jumper that regulates temperature in any season. Naturally odour-resistant and itch-free. Ribbed collar, cuffs, and hem. Available in charcoal, oat, and forest.",
            category = ProductCategory.APPAREL,
            price = 55.00,
            imageUrl = "https://images.unsplash.com/photo-1571781926291-c477ebfd024b?w=800",
        ),
        Product(
            id = 9,
            title = "Terracotta Planter Trio",
            description = "Set of three unglazed terracotta planters in graduated sizes with drainage holes and matching saucers. Porous clay helps prevent overwatering. Indoor or covered outdoor use.",
            category = ProductCategory.LIVING,
            price = 23.99,
            imageUrl = "https://images.unsplash.com/photo-1602928321679-560bb453f190?w=800",
        ),
        Product(
            id = 10,
            title = "Foam Roller & Recovery Kit",
            description = "High-density foam roller paired with a massage ball and resistance band for post-workout recovery. Includes a quick-start guide for common muscle groups. Compact and travel-friendly.",
            category = ProductCategory.WELLNESS,
            price = 26.50,
            imageUrl = "https://images.unsplash.com/photo-1571019613454-1cb2f99b2d8b?w=800",
        ),
    )

    fun observeById(id: Int): Flow<Product?> {
        val item = products.find { it.id == id }
        return flowOf(item)
    }

    fun getById(id: Int): Product? {
        return products.find { it.id == id }
    }

    fun observeAll(): Flow<List<Product>> {
        return flowOf(products)
    }
}

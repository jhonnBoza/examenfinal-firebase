package edu.pe.tecsup.productmanager.data.model

data class Product(
    val id: String = "",
    val name: String = "",
    val price: Double = 0.0,
    val stock: Int = 0,
    val category: String = "",
    val userId: String = ""
) {
    fun toMap(): Map<String, Any> {
        return mapOf(
            "name" to name,
            "price" to price,
            "stock" to stock,
            "category" to category,
            "userId" to userId
        )
    }

    companion object {
        fun fromMap(id: String, map: Map<String, Any>): Product {
            return Product(
                id = id,
                name = map["name"] as? String ?: "",
                price = (map["price"] as? Number)?.toDouble() ?: 0.0,
                stock = (map["stock"] as? Number)?.toInt() ?: 0,
                category = map["category"] as? String ?: "",
                userId = map["userId"] as? String ?: ""
            )
        }
    }
}


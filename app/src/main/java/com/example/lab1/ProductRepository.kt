package com.example.lab1

class ProductRepository {

    fun getProducts(): List<Product> {
        return listOf(
            RegularProduct(
                id = 1,
                name = "Ноутбук HP Pavilion 15",
                price = 15999.0,
                category = "Електроніка",
                brand = "HP",
                inStock = true,
                description = "Потужний ноутбук для роботи та розваг. Процесор Intel Core i5, 16 ГБ оперативної пам'яті, SSD 512 ГБ."
            ),
            RegularProduct(
                id = 3,
                name = "Навушники Sony WH-1000XM5",
                price = 8999.0,
                category = "Аксесуари",
                brand = "Sony",
                inStock = true,
                description = "Бездротові навушники з активним шумозаглушенням. Тривалість роботи до 30 годин."
            ),
            PromotionProduct(
                id = 4,
                name = "Планшет Apple iPad Air",
                price = 21999.0,
                category = "Електроніка",
                brand = "Apple",
                oldPrice = 25999.0,
                discountPercent = 15,
                promotionEndDate = "15.01.2025",
                description = "Легкий та потужний планшет з дисплеєм Retina. Підтримка Apple Pencil 2 покоління."
            ),
            RegularProduct(
                id = 5,
                name = "Клавіатура Logitech MX Keys",
                price = 3499.0,
                category = "Аксесуари",
                brand = "Logitech",
                inStock = false,
                description = "Бездротова клавіатура з підсвіткою клавіш. Підтримка підключення до 3 пристроїв."
            ),
            PromotionProduct(
                id = 6,
                name = "Монітор Dell UltraSharp 27",
                price = 12499.0,
                category = "Електроніка",
                brand = "Dell",
                oldPrice = 15999.0,
                discountPercent = 22,
                promotionEndDate = "20.12.2024",
                description = "4K монітор з технологією IPS. Ідеально підходить для роботи з графікою та відео."
            ),
            RegularProduct(
                id = 7,
                name = "Миша Logitech MX Master 3S",
                price = 2799.0,
                category = "Аксесуари",
                brand = "Logitech",
                inStock = true,
                description = "Ергономічна бездротова миша з точним сенсором. Підтримка швидкої прокрутки."
            ),
            PromotionProduct(
                id = 8,
                name = "Ноутбук ASUS ROG Strix G15",
                price = 35999.0,
                category = "Електроніка",
                brand = "ASUS",
                oldPrice = 42999.0,
                discountPercent = 16,
                promotionEndDate = "25.12.2024",
                description = "Ігровий ноутбук з відеокартою NVIDIA RTX 4060. 32 ГБ RAM, SSD 1 ТБ, дисплей 144 Гц."
            )
        )
    }
}
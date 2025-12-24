package com.example.lab1.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(
    entities = [UserEntity::class, OrderEntity::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
    abstract fun orderDao(): OrderDao
    abstract fun orderWithUserDao(): OrderWithUserDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "app_database"
                )
                    .fallbackToDestructiveMigration()
                    .build()

                CoroutineScope(Dispatchers.IO).launch {
                    populateDatabase(instance)
                }

                INSTANCE = instance
                instance
            }
        }

        private suspend fun populateDatabase(database: AppDatabase) {
            val userDao = database.userDao()
            val orderDao = database.orderDao()

            if (userDao.getUserById(1) == null) {
                val userId1 = userDao.insertUser(
                    UserEntity(
                        name = "Олексій Коваленко",
                        email = "oleksiy.kovalenko@example.com",
                        phone = "+380 50 123 4567"
                    )
                )

                val userId2 = userDao.insertUser(
                    UserEntity(
                        name = "Марія Шевченко",
                        email = "maria.shevchenko@example.com",
                        phone = "+380 67 987 6543"
                    )
                )

                orderDao.insertOrder(
                    OrderEntity(
                        userId = userId1.toInt(),
                        productName = "Ноутбук HP Pavilion 15",
                        quantity = 1,
                        totalPrice = 15999.0,
                        orderDate = "2024-12-01",
                        status = "Доставлено"
                    )
                )

                orderDao.insertOrder(
                    OrderEntity(
                        userId = userId1.toInt(),
                        productName = "Миша Logitech MX Master 3S",
                        quantity = 2,
                        totalPrice = 5598.0,
                        orderDate = "2024-12-03",
                        status = "В обробці"
                    )
                )

                orderDao.insertOrder(
                    OrderEntity(
                        userId = userId2.toInt(),
                        productName = "Смартфон Samsung Galaxy S23",
                        quantity = 1,
                        totalPrice = 18999.0,
                        orderDate = "2024-11-28",
                        status = "Відправлено"
                    )
                )
            }
        }
    }
}
package com.example.lab1

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.lab1.database.*
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class OrdersViewModel(application: Application) : AndroidViewModel(application) {
    private val database = AppDatabase.getDatabase(application)
    private val userDao = database.userDao()
    private val orderDao = database.orderDao()
    private val orderWithUserDao = database.orderWithUserDao()

    private val _ordersWithUsers = MutableStateFlow<List<OrderWithUser>>(emptyList())
    val ordersWithUsers: StateFlow<List<OrderWithUser>> = _ordersWithUsers

    private val _users = MutableStateFlow<List<UserEntity>>(emptyList())
    val users: StateFlow<List<UserEntity>> = _users

    init {
        loadOrdersWithUsers()
        loadUsers()
    }

    private fun loadOrdersWithUsers() {
        viewModelScope.launch {
            orderWithUserDao.getOrdersWithUsers().collect {
                _ordersWithUsers.value = it
            }
        }
    }

    private fun loadUsers() {
        viewModelScope.launch {
            userDao.getAllUsers().collect {
                _users.value = it
            }
        }
    }

    // CRUD для замовлень
    fun addOrder(userId: Int, productName: String, quantity: Int, totalPrice: Double, orderDate: String, status: String) {
        viewModelScope.launch {
            orderDao.insertOrder(
                OrderEntity(
                    userId = userId,
                    productName = productName,
                    quantity = quantity,
                    totalPrice = totalPrice,
                    orderDate = orderDate,
                    status = status
                )
            )
        }
    }

    fun updateOrder(order: OrderEntity) {
        viewModelScope.launch {
            orderDao.updateOrder(order)
        }
    }

    fun deleteOrder(order: OrderEntity) {
        viewModelScope.launch {
            orderDao.deleteOrder(order)
        }
    }

    // CRUD для користувачів
    fun addUser(name: String, email: String, phone: String) {
        viewModelScope.launch {
            userDao.insertUser(
                UserEntity(
                    name = name,
                    email = email,
                    phone = phone
                )
            )
        }
    }

    fun updateUser(user: UserEntity) {
        viewModelScope.launch {
            userDao.updateUser(user)
        }
    }

    fun deleteUser(user: UserEntity) {
        viewModelScope.launch {
            userDao.deleteUser(user)
        }
    }
}
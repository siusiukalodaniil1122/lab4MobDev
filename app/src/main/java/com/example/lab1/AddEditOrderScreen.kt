package com.example.lab1

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.lab1.database.OrderEntity
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddEditOrderScreen(
    viewModel: OrdersViewModel,
    orderId: Int?,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val users by viewModel.users.collectAsState()
    val ordersWithUsers by viewModel.ordersWithUsers.collectAsState()
    val scope = rememberCoroutineScope()

    val existingOrder = ordersWithUsers.find { it.order.id == orderId }?.order

    var selectedUserId by remember { mutableStateOf(existingOrder?.userId ?: 0) }
    var productName by remember { mutableStateOf(existingOrder?.productName ?: "") }
    var quantity by remember { mutableStateOf(existingOrder?.quantity?.toString() ?: "1") }
    var totalPrice by remember { mutableStateOf(existingOrder?.totalPrice?.toString() ?: "") }
    var orderDate by remember {
        mutableStateOf(
            existingOrder?.orderDate ?: SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Date())
        )
    }
    var status by remember { mutableStateOf(existingOrder?.status ?: "В обробці") }

    var expandedUser by remember { mutableStateOf(false) }
    var expandedStatus by remember { mutableStateOf(false) }

    val statuses = listOf("В обробці", "Відправлено", "Доставлено")

    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = { Text(if (orderId == null) "Нове замовлення" else "Редагувати замовлення") },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.Default.ArrowBack, "Назад")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            ExposedDropdownMenuBox(
                expanded = expandedUser,
                onExpandedChange = { expandedUser = it }
            ) {
                OutlinedTextField(
                    value = users.find { it.id == selectedUserId }?.name ?: "Оберіть користувача",
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Користувач") },
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expandedUser) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .menuAnchor(),
                    colors = ExposedDropdownMenuDefaults.outlinedTextFieldColors()
                )

                ExposedDropdownMenu(
                    expanded = expandedUser,
                    onDismissRequest = { expandedUser = false }
                ) {
                    users.forEach { user ->
                        DropdownMenuItem(
                            text = { Text(user.name) },
                            onClick = {
                                selectedUserId = user.id
                                expandedUser = false
                            }
                        )
                    }
                }
            }

            OutlinedTextField(
                value = productName,
                onValueChange = { productName = it },
                label = { Text("Назва товару") },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = quantity,
                onValueChange = { if (it.all { char -> char.isDigit() }) quantity = it },
                label = { Text("Кількість") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = totalPrice,
                onValueChange = {
                    if (it.isEmpty() || it.matches(Regex("^\\d*\\.?\\d*$"))) {
                        totalPrice = it
                    }
                },
                label = { Text("Загальна сума (грн)") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = orderDate,
                onValueChange = { orderDate = it },
                label = { Text("Дата замовлення (РРРР-ММ-ДД)") },
                modifier = Modifier.fillMaxWidth()
            )

            ExposedDropdownMenuBox(
                expanded = expandedStatus,
                onExpandedChange = { expandedStatus = it }
            ) {
                OutlinedTextField(
                    value = status,
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Статус") },
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expandedStatus) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .menuAnchor(),
                    colors = ExposedDropdownMenuDefaults.outlinedTextFieldColors()
                )

                ExposedDropdownMenu(
                    expanded = expandedStatus,
                    onDismissRequest = { expandedStatus = false }
                ) {
                    statuses.forEach { statusOption ->
                        DropdownMenuItem(
                            text = { Text(statusOption) },
                            onClick = {
                                status = statusOption
                                expandedStatus = false
                            }
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                OutlinedButton(
                    onClick = onBackClick,
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Скасувати")
                }

                Button(
                    onClick = {
                        scope.launch {
                            val quantityInt = quantity.toIntOrNull() ?: 1
                            val priceDouble = totalPrice.toDoubleOrNull() ?: 0.0

                            if (selectedUserId > 0 && productName.isNotBlank()) {
                                if (orderId == null) {
                                    viewModel.addOrder(
                                        userId = selectedUserId,
                                        productName = productName,
                                        quantity = quantityInt,
                                        totalPrice = priceDouble,
                                        orderDate = orderDate,
                                        status = status
                                    )
                                } else {
                                    viewModel.updateOrder(
                                        OrderEntity(
                                            id = orderId,
                                            userId = selectedUserId,
                                            productName = productName,
                                            quantity = quantityInt,
                                            totalPrice = priceDouble,
                                            orderDate = orderDate,
                                            status = status
                                        )
                                    )
                                }
                                onBackClick()
                            }
                        }
                    },
                    modifier = Modifier.weight(1f),
                    enabled = selectedUserId > 0 && productName.isNotBlank()
                ) {
                    Text(if (orderId == null) "Додати" else "Зберегти")
                }
            }
        }
    }
}
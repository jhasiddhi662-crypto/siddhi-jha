package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.ui.theme.*
import com.example.ui.viewmodel.ZematoViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CartCheckoutScreen(
    viewModel: ZematoViewModel,
    onBack: () -> Unit,
    onSubmitOrderSuccess: () -> Unit,
    modifier: Modifier = Modifier
) {
    val cartItems by viewModel.cartItems.collectAsState()

    val subtotal = cartItems.sumOf { it.price * it.quantity }
    val deliveryFee = if (subtotal > 0) 30.0 else 0.0
    val taxesAndCharges = if (subtotal > 0) 22.50 else 0.0
    val grandTotal = subtotal + deliveryFee + taxesAndCharges

    val restaurantName = if (cartItems.isNotEmpty()) cartItems[0].restaurantName else "Restaurant"

    var showSuccessDialog by remember { mutableStateOf(false) }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(EarthyBackground)
    ) {
        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            // --- TOP HEADER ---
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.White)
                    .padding(horizontal = 8.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = onBack,
                    modifier = Modifier.testTag("cart_back_button")
                ) {
                    Icon(
                        imageVector = Icons.Default.ArrowBack,
                        contentDescription = "Back",
                        tint = EarthyCharcoal
                    )
                }
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Checkout - $restaurantName",
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp,
                    color = EarthyCharcoal
                )
            }

            if (cartItems.isEmpty()) {
                // Empty State
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(32.dp),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(
                        imageVector = Icons.Default.ShoppingCart,
                        contentDescription = "Empty Basket",
                        tint = WarmGrey,
                        modifier = Modifier.size(80.dp)
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = "Your Cart is Empty",
                        fontWeight = FontWeight.Bold,
                        color = EarthyCharcoal,
                        fontSize = 18.sp
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Add delicious dishes from recommended menus to start cooking your fast delivery!",
                        color = WarmGrey,
                        fontSize = 13.sp,
                        textAlign = TextAlign.Center
                    )
                    Spacer(modifier = Modifier.height(24.dp))
                    Button(
                        onClick = onBack,
                        colors = ButtonDefaults.buttonColors(containerColor = EarthyOrange)
                    ) {
                        Text("Browse Restaurants", color = Color.White, fontWeight = FontWeight.Bold)
                    }
                }
            } else {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    // 1. CARRIED ITEMS LIST CARD
                    item {
                        Text(
                            text = "Selected Items",
                            fontWeight = FontWeight.Bold,
                            color = EarthyCharcoal,
                            fontSize = 14.sp
                        )
                    }

                    items(cartItems) { item ->
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            colors = CardDefaults.cardColors(containerColor = Color.White),
                            shape = RoundedCornerShape(16.dp),
                            border = borderStateOf(WarmDivider)
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(12.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                                    modifier = Modifier.weight(1f)
                                ) {
                                    AsyncImage(
                                        model = item.imageUrl,
                                        contentDescription = item.dishName,
                                        modifier = Modifier
                                            .size(50.dp)
                                            .clip(RoundedCornerShape(8.dp)),
                                        contentScale = ContentScale.Crop
                                    )

                                    Column {
                                        Text(
                                            text = item.dishName,
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 14.sp,
                                            color = EarthyCharcoal
                                        )
                                        Text(
                                            text = "₹${item.price} each",
                                            fontSize = 12.sp,
                                            color = WarmGrey
                                        )
                                    }
                                }

                                // Interactive counter
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                                    modifier = Modifier
                                        .border(1.dp, EarthyOrange, RoundedCornerShape(12.dp))
                                        .padding(horizontal = 8.dp, vertical = 4.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Remove,
                                        contentDescription = "Subtract",
                                        tint = EarthyOrange,
                                        modifier = Modifier
                                            .size(16.dp)
                                            .clickable { viewModel.removeMenuItemFromCart(item.dishId) }
                                    )
                                    Text(
                                        text = item.quantity.toString(),
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 13.sp,
                                        color = EarthyCharcoal
                                    )
                                    Icon(
                                        imageVector = Icons.Default.Add,
                                        contentDescription = "Add",
                                        tint = EarthyOrange,
                                        modifier = Modifier
                                            .size(16.dp)
                                            .clickable {
                                                // Quick add back
                                                viewModel.addMenuItemToCart(
                                                    com.example.data.model.MenuItem(
                                                        id = item.dishId,
                                                        name = item.dishName,
                                                        category = "Veg",
                                                        description = "",
                                                        price = item.price,
                                                        rating = 4.5,
                                                        imageUrl = item.imageUrl
                                                    ),
                                                    item.restaurantId,
                                                    item.restaurantName
                                                )
                                            }
                                    )
                                }
                            }
                        }
                    }

                    // 2. DELIVERY ADDRESS WIDGET
                    item {
                        Text(
                            text = "Delivery Details",
                            fontWeight = FontWeight.Bold,
                            color = EarthyCharcoal,
                            fontSize = 14.sp
                        )
                    }

                    item {
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            colors = CardDefaults.cardColors(containerColor = Color.White),
                            shape = RoundedCornerShape(16.dp),
                            border = borderStateOf(WarmDivider)
                        ) {
                            Column(
                                modifier = Modifier.padding(14.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Home,
                                        contentDescription = "Home Pin",
                                        tint = EarthyOrange,
                                        modifier = Modifier.size(20.dp)
                                    )
                                    Text(
                                        text = "Delivering to Home",
                                        fontWeight = FontWeight.Bold,
                                        color = EarthyCharcoal,
                                        fontSize = 14.sp
                                    )
                                }
                                Text(
                                    text = "124, Green Park, New Delhi, 110016\nLandmark: Ground floor opposite Community Fountain",
                                    color = WarmGrey,
                                    fontSize = 12.sp
                                )

                                Spacer(modifier = Modifier.height(2.dp))
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.ElectricBike,
                                        contentDescription = "Bike",
                                        tint = EarthyGreen,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Text(
                                        text = "No-Contact safe doorstep drop enabled",
                                        fontSize = 11.sp,
                                        color = LeafGreen,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }
                    }

                    // 3. BILLING CALCULATION CARD
                    item {
                        Text(
                            text = "Bill Details",
                            fontWeight = FontWeight.Bold,
                            color = EarthyCharcoal,
                            fontSize = 14.sp
                        )
                    }

                    item {
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            colors = CardDefaults.cardColors(containerColor = Color.White),
                            shape = RoundedCornerShape(16.dp),
                            border = borderStateOf(WarmDivider)
                        ) {
                            Column(
                                modifier = Modifier.padding(14.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text("Item Total (Subtotal)", color = WarmGrey, fontSize = 13.sp)
                                    Text("₹$subtotal", color = EarthyCharcoal, fontSize = 13.sp)
                                }
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text("Delivery Partner Fee", color = WarmGrey, fontSize = 13.sp)
                                    Text("₹$deliveryFee", color = EarthyCharcoal, fontSize = 13.sp)
                                }
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text("Govt. Taxes & Packaging Fees", color = WarmGrey, fontSize = 13.sp)
                                    Text("₹$taxesAndCharges", color = EarthyCharcoal, fontSize = 13.sp)
                                }

                                Divider(color = SoftCream, thickness = 1.dp, modifier = Modifier.padding(vertical = 4.dp))

                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text("Grand Total", fontWeight = FontWeight.Bold, color = EarthyCharcoal, fontSize = 15.sp)
                                    Text("₹$grandTotal", fontWeight = FontWeight.Bold, color = EarthyOrange, fontSize = 17.sp)
                                }
                            }
                        }
                    }

                    // Bottom empty spacing for scroll space
                    item { Spacer(modifier = Modifier.height(80.dp)) }
                }
            }
        }

        // --- STICKY LOWER PLACE ORDER BAR ---
        if (cartItems.isNotEmpty()) {
            Card(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                shape = RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp),
                border = borderStateOf(WarmDivider),
                elevation = CardDefaults.cardElevation(8.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp, vertical = 14.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text("Paying via Credit Card", fontSize = 11.sp, color = WarmGrey)
                            Text("Axis Bank Card Ending 4820", fontWeight = FontWeight.Bold, fontSize = 12.sp, color = EarthyCharcoal)
                        }
                        Text("₹$grandTotal", fontWeight = FontWeight.Bold, color = EarthyOrange, fontSize = 16.sp)
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    Button(
                        onClick = {
                            viewModel.processCheckout(restaurantName, grandTotal)
                            showSuccessDialog = true
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(46.dp)
                            .testTag("checkout_place_order"),
                        colors = ButtonDefaults.buttonColors(containerColor = EarthyOrange),
                        shape = RoundedCornerShape(24.dp)
                    ) {
                        Text(
                            "Place Order & Pay",
                            color = Color.White,
                            fontWeight = FontWeight.Bold,
                            fontSize = 15.sp
                        )
                    }
                }
            }
        }

        // --- ORDER PLACED SUCCESS POPUP OVERLAY ---
        if (showSuccessDialog) {
            AlertDialog(
                onDismissRequest = {
                    showSuccessDialog = false
                    onSubmitOrderSuccess()
                },
                confirmButton = {
                    Button(
                        onClick = {
                            showSuccessDialog = false
                            onSubmitOrderSuccess() // Return to Home Delivery Screen / Orders Tab
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = EarthyOrange)
                    ) {
                        Text("Track Delivery State", color = Color.White)
                    }
                },
                title = {
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Box(
                            modifier = Modifier
                                .size(64.dp)
                                .clip(CircleShape)
                                .background(SoftGreenBg),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Check,
                                contentDescription = "Success",
                                tint = DarkGreen,
                                modifier = Modifier.size(36.dp)
                              )
                        }
                        Spacer(modifier = Modifier.height(16.dp))
                        Text(
                            text = "Order Placed Successfully!",
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp,
                            color = EarthyCharcoal,
                            textAlign = TextAlign.Center
                        )
                    }
                },
                text = {
                    Text(
                        text = "Delicious food from $restaurantName is being prepared. Your rider has been dispatched to pick up the harvest batch!\n\nEstimated drop: 25 mins.",
                        color = WarmGrey,
                        fontSize = 13.sp,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.fillMaxWidth()
                    )
                },
                containerColor = Color.White,
                shape = RoundedCornerShape(24.dp)
            )
        }
    }
}

package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.*
import com.example.ui.viewmodel.ZematoViewModel
import java.text.SimpleDateFormat
import java.util.*

@Composable
fun MoneyScreen(
    viewModel: ZematoViewModel,
    modifier: Modifier = Modifier
) {
    val orders by viewModel.orders.collectAsState()

    // Date formatting helper
    val dateFormatter = remember { SimpleDateFormat("MMM d, yyyy @ h:mm a", Locale.getDefault()) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(EarthyBackground)
    ) {
        // --- TITLE ---
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.White)
                .padding(horizontal = 20.dp, vertical = 16.dp)
        ) {
            Text(
                text = "Zemato Coins & History",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = EarthyCharcoal
            )
            Text(
                text = "Manage your credits, cashback balances, and view past orders",
                fontSize = 12.sp,
                color = WarmGrey
              )
        }

        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // --- MAIN COINS WALLET CARD ---
            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("money_wallet_card"),
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = EarthyCharcoal),
                    elevation = CardDefaults.cardElevation(4.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text(
                                    text = "AVAILABLE ZEMATO COINS",
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = SoftGreenBg,
                                    letterSpacing = 1.sp
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.MonetizationOn,
                                        contentDescription = "Gold Coin",
                                        tint = GoldStar,
                                        modifier = Modifier.size(24.dp)
                                    )
                                    Text(
                                        text = "340 Coins",
                                        fontSize = 22.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = Color.White
                                    )
                                }
                            }

                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(Color.White.copy(alpha = 0.15f))
                                    .padding(horizontal = 10.dp, vertical = 6.dp)
                            ) {
                                Text(
                                    text = "1 Coin = ₹1",
                                    color = EarthyBackground,
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(18.dp))
                        Divider(color = Color.White.copy(alpha = 0.15f), thickness = 1.dp)
                        Spacer(modifier = Modifier.height(14.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text(
                                    text = "Zemato Edition Gold Membership",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White
                                )
                                Text(
                                    text = "Valid till Oct 2026 • Free Deliveries Active",
                                    fontSize = 11.sp,
                                    color = MutedGrey
                                )
                            }

                            Icon(
                                imageVector = Icons.Default.WorkspacePremium,
                                contentDescription = "Premium Badge",
                                tint = GoldStar,
                                modifier = Modifier.size(28.dp)
                            )
                        }
                    }
                }
            }

            // --- PAST ORDERS SUMMARY HEADER ---
            item {
                Text(
                    text = "Your Recent Order History (${orders.size})",
                    fontWeight = FontWeight.Bold,
                    color = EarthyCharcoal,
                    fontSize = 15.sp
                )
            }

            if (orders.isEmpty()) {
                item {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 12.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        shape = RoundedCornerShape(16.dp),
                        border = borderStateOf(WarmDivider)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(24.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.ReceiptLong,
                                contentDescription = "No receipts",
                                tint = WarmGrey,
                                modifier = Modifier.size(44.dp)
                            )
                            Text(
                                text = "No past orders detected.",
                                fontWeight = FontWeight.Bold,
                                color = EarthyCharcoal,
                                fontSize = 14.sp
                            )
                            Text(
                                text = "Check out yummy items and book food meals in Delivery screen to build transaction entries!",
                                color = WarmGrey,
                                fontSize = 12.sp,
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                }
            }

            items(orders) { order ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("order_history_card_${order.id}"),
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
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text(
                                    text = order.restaurantName,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 15.sp,
                                    color = EarthyCharcoal
                                )
                                Text(
                                    text = dateFormatter.format(Date(order.timestamp)),
                                    fontSize = 11.sp,
                                    color = WarmGrey
                                )
                            }

                            Card(
                                colors = CardDefaults.cardColors(
                                    containerColor = if (order.status == "Delivered") SoftGreenBg else EarthyHighlight
                                ),
                                shape = RoundedCornerShape(8.dp)
                            ) {
                                Text(
                                    text = order.status,
                                    color = if (order.status == "Delivered") LeafGreen else EarthyOrange,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 10.sp,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                )
                            }
                        }

                        Divider(color = SoftCream, thickness = 1.dp)

                        Text(
                            text = "Items Ordered:",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = WarmGrey
                        )
                        Text(
                            text = order.itemsSummary,
                            fontSize = 12.sp,
                            color = EarthyCharcoal,
                            fontWeight = FontWeight.Medium
                        )

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = 4.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.FiberManualRecord,
                                    contentDescription = "Status dot",
                                    tint = if (order.status == "Delivered") DarkGreen else EarthyOrange,
                                    modifier = Modifier.size(8.dp)
                                )
                                Text(
                                    text = if (order.status == "Preparing") "Prep phase: Food box on stove!" else "Rider picked up harvest container safely",
                                    fontSize = 11.sp,
                                    color = WarmGrey
                                )
                            }

                            Text(
                                text = "Paid: ₹${order.totalAmount}",
                                fontWeight = FontWeight.Bold,
                                fontSize = 13.sp,
                                color = EarthyCharcoal
                            )
                        }
                    }
                }
            }

            item { Spacer(modifier = Modifier.height(100.dp)) }
        }
    }
}

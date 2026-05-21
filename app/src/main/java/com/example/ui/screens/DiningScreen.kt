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
import com.example.data.model.MockData
import com.example.data.model.Restaurant
import com.example.ui.theme.*
import com.example.ui.viewmodel.ZematoViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DiningScreen(
    viewModel: ZematoViewModel,
    modifier: Modifier = Modifier
) {
    val bookings by viewModel.bookings.collectAsState()
    val availableRestaurants = remember { MockData.items }

    var selectedRestaurantForBooking by remember { mutableStateOf<Restaurant?>(null) }

    // Table parameters form states
    var bookingDate by remember { mutableStateOf("May 22, 2026") }
    var bookingTime by remember { mutableStateOf("7:30 PM") }
    var guestsCount by remember { mutableStateOf(2) }
    var customerName by remember { mutableStateOf("Siddhi Jha") }
    var customerPhone by remember { mutableStateOf("+91 98730 XXXX") }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(EarthyBackground)
    ) {
        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            // --- TITLE BLOCK ---
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.White)
                    .padding(horizontal = 20.dp, vertical = 16.dp)
            ) {
                Text(
                    text = "Dine-out & Bookings",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = EarthyCharcoal
                )
                Text(
                    text = "Save up to 40% with premium table reservation reservations",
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
                // --- ACTIVE BOOKINGS FROM DB BLOCK ---
                if (bookings.isNotEmpty()) {
                    item {
                        Text(
                            text = "Your Active Reservations (${bookings.size})",
                            fontWeight = FontWeight.Bold,
                            color = EarthyCharcoal,
                            fontSize = 15.sp
                        )
                    }

                    items(bookings) { booking ->
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("active_booking_card_${booking.id}"),
                            colors = CardDefaults.cardColors(containerColor = SoftGreenBg),
                            shape = RoundedCornerShape(16.dp),
                            border = borderStateOf(EarthyGreen.copy(alpha = 0.5f))
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(14.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = booking.restaurantName,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 15.sp,
                                        color = LeafGreen
                                    )
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                                    ) {
                                        Text(
                                            text = "${booking.bookingDate} @ ${booking.bookingTime}",
                                            fontSize = 12.sp,
                                            color = EarthyCharcoal,
                                            fontWeight = FontWeight.Medium
                                        )
                                        Box(
                                            modifier = Modifier
                                                .clip(RoundedCornerShape(6.dp))
                                                .background(LeafGreen)
                                                .padding(horizontal = 6.dp, vertical = 2.dp)
                                        ) {
                                            Text(
                                                text = "${booking.guestsCount} Guests",
                                                color = Color.White,
                                                fontSize = 9.sp,
                                                fontWeight = FontWeight.Bold
                                            )
                                        }
                                    }
                                    Text(
                                        text = "Name: ${booking.customerName} • Status: ${booking.status}",
                                        fontSize = 11.sp,
                                        color = WarmGrey
                                    )
                                }

                                IconButton(
                                    onClick = { viewModel.cancelTableBooking(booking.id) },
                                    modifier = Modifier.testTag("cancel_booking_btn_${booking.id}")
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Cancel,
                                        contentDescription = "Cancel booking",
                                        tint = Color(0xFFC62828),
                                        modifier = Modifier.size(24.dp)
                                    )
                                }
                            }
                        }
                    }
                }

                // --- DINE-OUT RESTAURANTS ---
                item {
                    Text(
                        text = "Curated Dine-out Table Highlights",
                        fontWeight = FontWeight.Bold,
                        color = EarthyCharcoal,
                        fontSize = 15.sp
                    )
                }

                items(availableRestaurants) { restaurant ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { selectedRestaurantForBooking = restaurant }
                            .testTag("dine_out_card_${restaurant.id}"),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        shape = RoundedCornerShape(20.dp),
                        border = borderStateOf(WarmDivider)
                    ) {
                        Column {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(130.dp)
                            ) {
                                AsyncImage(
                                    model = restaurant.imageUrl,
                                    contentDescription = restaurant.name,
                                    modifier = Modifier.fillMaxSize(),
                                    contentScale = ContentScale.Crop
                                )

                                Box(
                                    modifier = Modifier
                                        .align(Alignment.BottomStart)
                                        .padding(10.dp)
                                        .clip(RoundedCornerShape(6.dp))
                                        .background(DarkGreen)
                                        .padding(horizontal = 10.dp, vertical = 4.dp)
                                ) {
                                    Text(
                                        text = "BOOK & GET 20% OFF",
                                        color = Color.White,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 10.sp
                                    )
                                }
                            }

                            Column(modifier = Modifier.padding(14.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = restaurant.name,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 16.sp,
                                        color = EarthyCharcoal
                                    )

                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(2.dp)
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.Star,
                                            contentDescription = "Star",
                                            tint = GoldStar,
                                            modifier = Modifier.size(14.dp)
                                        )
                                        Text(
                                            text = restaurant.rating.toString(),
                                            fontWeight = FontWeight.Bold,
                                            color = EarthyCharcoal,
                                            fontSize = 12.sp
                                        )
                                    }
                                }

                                Text(
                                    text = restaurant.cuisines.joinToString(" • "),
                                    color = WarmGrey,
                                    fontSize = 12.sp
                                )

                                Spacer(modifier = Modifier.height(10.dp))

                                Button(
                                    onClick = { selectedRestaurantForBooking = restaurant },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(38.dp)
                                        .testTag("book_button_${restaurant.id}"),
                                    colors = ButtonDefaults.buttonColors(containerColor = EarthyOrange),
                                    shape = RoundedCornerShape(19.dp)
                                ) {
                                    Text(
                                        "Book a Table",
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 13.sp,
                                        color = Color.White
                                    )
                                }
                            }
                        }
                    }
                }

                item { Spacer(modifier = Modifier.height(80.dp)) }
            }
        }

        // --- TABLE PARAMETERS BOOKING SHEET OVERLAY ---
        if (selectedRestaurantForBooking != null) {
            val bookRest = selectedRestaurantForBooking!!
            AlertDialog(
                onDismissRequest = { selectedRestaurantForBooking = null },
                confirmButton = {
                    Button(
                        onClick = {
                            viewModel.bookTableReservation(
                                restaurantId = bookRest.id,
                                restaurantName = bookRest.name,
                                date = bookingDate,
                                time = bookingTime,
                                guests = guestsCount,
                                userName = customerName,
                                phone = customerPhone
                            )
                            selectedRestaurantForBooking = null
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = EarthyOrange),
                        modifier = Modifier.testTag("dialog_confirm_booking")
                    ) {
                        Text("Secure Table", color = Color.White)
                    }
                },
                dismissButton = {
                    TextButton(onClick = { selectedRestaurantForBooking = null }) {
                        Text("Cancel", color = EarthyCharcoal)
                    }
                },
                title = {
                    Text(
                        text = "Book: ${bookRest.name}",
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp,
                        color = EarthyCharcoal
                    )
                },
                text = {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        // Date picker row toggles
                        Text(
                            text = "Select Schedule",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = WarmGrey
                        )

                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            listOf("May 22, 2026", "May 23, 2026").forEach { date ->
                                Box(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(8.dp))
                                        .background(if (bookingDate == date) EarthyOrange else SoftCream)
                                        .clickable { bookingDate = date }
                                        .padding(horizontal = 12.dp, vertical = 6.dp)
                                ) {
                                    Text(
                                        text = date,
                                        fontSize = 11.sp,
                                        color = if (bookingDate == date) Color.White else EarthyCharcoal,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }

                        // Time slots row toggles
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            listOf("7:30 PM", "8:15 PM", "9:00 PM").forEach { time ->
                                Box(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(8.dp))
                                        .background(if (bookingTime == time) EarthyOrange else SoftCream)
                                        .clickable { bookingTime = time }
                                        .padding(horizontal = 10.dp, vertical = 6.dp)
                                ) {
                                    Text(
                                        text = time,
                                        fontSize = 11.sp,
                                        color = if (bookingTime == time) Color.White else EarthyCharcoal,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }

                        // Guests Counter
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = "Number of Diners:",
                                fontSize = 13.sp,
                                color = EarthyCharcoal,
                                fontWeight = FontWeight.Bold
                            )

                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                IconButton(
                                    onClick = { if (guestsCount > 1) guestsCount -= 1 },
                                    modifier = Modifier
                                        .size(32.dp)
                                        .background(SoftCream, CircleShape)
                                ) {
                                    Icon(Icons.Default.Remove, "Less", tint = EarthyCharcoal, modifier = Modifier.size(14.dp))
                                }

                                Text(
                                    text = guestsCount.toString(),
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 14.sp,
                                    color = EarthyCharcoal
                                )

                                IconButton(
                                    onClick = { if (guestsCount < 20) guestsCount += 1 },
                                    modifier = Modifier
                                        .size(32.dp)
                                        .background(SoftCream, CircleShape)
                                ) {
                                    Icon(Icons.Default.Add, "More", tint = EarthyCharcoal, modifier = Modifier.size(14.dp))
                                }
                            }
                        }

                        // Guest name fields input
                        OutlinedTextField(
                            value = customerName,
                            onValueChange = { customerName = it },
                            label = { Text("Your Registered Name", fontSize = 11.sp) },
                            textStyle = MaterialTheme.typography.bodyMedium,
                            modifier = Modifier.fillMaxWidth().testTag("booking_name_input"),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = EarthyOrange,
                                unfocusedBorderColor = WarmDivider
                            ),
                            singleLine = true
                        )

                        OutlinedTextField(
                            value = customerPhone,
                            onValueChange = { customerPhone = it },
                            label = { Text("Contact Number", fontSize = 11.sp) },
                            textStyle = MaterialTheme.typography.bodyMedium,
                            modifier = Modifier.fillMaxWidth(),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = EarthyOrange,
                                unfocusedBorderColor = WarmDivider
                            ),
                            singleLine = true
                        )
                    }
                },
                containerColor = Color.White,
                shape = RoundedCornerShape(24.dp)
            )
        }
    }
}

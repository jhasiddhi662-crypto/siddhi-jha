package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LiveTv
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.ui.theme.*

data class LiveEvent(
    val id: String,
    val title: String,
    val host: String,
    val timeLabel: String,
    val viewersCount: String,
    val imageUrl: String,
    val isLiveNow: Boolean
)

data class FoodStory(
    val id: String,
    val userName: String,
    val imageUrl: String,
    val isUnseen: Boolean
)

@Composable
fun LiveScreen(
    modifier: Modifier = Modifier
) {
    // Elegant mock stories representing culinary community uploads
    val stories = remember {
        listOf(
            FoodStory("st_1", "Sanjay", "https://images.unsplash.com/photo-1544025162-d76694265947?w=300&q=80", true),
            FoodStory("st_2", "Chef Maria", "https://images.unsplash.com/photo-1556910103-1c02745aae4d?w=300&q=80", true),
            FoodStory("st_3", "Aisha", "https://images.unsplash.com/photo-1506084868230-bb9d95c24759?w=300&q=80", false),
            FoodStory("st_4", "Rohan S.", "https://images.unsplash.com/photo-1490645935967-10de6ba17061?w=300&q=80", false),
            FoodStory("st_5", "Tanya Deep", "https://images.unsplash.com/photo-1565299624946-b28f40a0ae38?w=300&q=80", true)
        )
    }

    // Dynamic culinary live masterclasses
    val liveEvents = remember {
        listOf(
            LiveEvent(
                id = "live_1",
                title = "Secrets of Mughlai Butter Chicken Masterclass",
                host = "Chef Kunal Kapur",
                timeLabel = "Streaming LIVE now",
                viewersCount = "4.2K watching",
                imageUrl = "https://images.unsplash.com/photo-1603894584373-5ac82b2ae398?w=500&q=80",
                isLiveNow = true
            ),
            LiveEvent(
                id = "live_2",
                title = "Art of 48hr Sourdough Neapolitan Crusts",
                host = "La Piazza Pizza Master",
                timeLabel = "Starts in 15 mins",
                viewersCount = "1.8K registered",
                imageUrl = "https://images.unsplash.com/photo-1513104890138-7c749659a591?w=500&q=80",
                isLiveNow = false
            ),
            LiveEvent(
                id = "live_3",
                title = "Conquering Traditional Vegan Acai Bowls",
                host = "Green Oasis Dietician",
                timeLabel = "Starts Today @ 5:30 PM",
                viewersCount = "920 set alarm",
                imageUrl = "https://images.unsplash.com/photo-1512621776951-a57141f2eefd?w=500&q=80",
                isLiveNow = false
            )
        )
    }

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
                text = "Culinary Live & Stories",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = EarthyCharcoal
            )
            Text(
                text = "Watch live masterclasses and browse community dish reviews",
                fontSize = 12.sp,
                color = WarmGrey
            )
        }

        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            contentPadding = PaddingValues(bottom = 100.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // --- CULINARY REEL STORIES ROW ---
            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color.White)
                        .padding(vertical = 12.dp)
                ) {
                    Text(
                        text = "Dish Reels",
                        fontWeight = FontWeight.Bold,
                        color = EarthyCharcoal,
                        fontSize = 14.sp,
                        modifier = Modifier.padding(start = 16.dp, end = 16.dp, bottom = 10.dp)
                    )

                    LazyRow(
                        modifier = Modifier.fillMaxWidth(),
                        contentPadding = PaddingValues(horizontal = 16.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(stories) { story ->
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(4.dp),
                                modifier = Modifier.testTag("story_bubble_${story.id}")
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(68.dp)
                                        .border(
                                            width = 2.dp,
                                            color = if (story.isUnseen) EarthyOrange else WarmDivider,
                                            shape = CircleShape
                                        )
                                        .padding(3.dp)
                                        .clip(CircleShape)
                                ) {
                                    AsyncImage(
                                        model = story.imageUrl,
                                        contentDescription = story.userName,
                                        modifier = Modifier.fillMaxSize(),
                                        contentScale = ContentScale.Crop
                                    )
                                }
                                Text(
                                    text = story.userName,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Medium,
                                    color = EarthyCharcoal,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                    modifier = Modifier.width(64.dp)
                                )
                            }
                        }
                    }
                }
            }

            // --- FESTIVAL MAIN FEATURE CARD ---
            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                        .testTag("live_fest_banner"),
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = SoftGreenBg),
                    border = borderStateOf(EarthyGreen.copy(alpha = 0.5f))
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(56.dp)
                                .clip(CircleShape)
                                .background(EarthyOrange.copy(alpha = 0.15f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.LiveTv,
                                contentDescription = "TV Fest",
                                tint = EarthyOrange,
                                modifier = Modifier.size(28.dp)
                            )
                        }

                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Zemato Food Carnival 2026",
                                fontWeight = FontWeight.Bold,
                                fontSize = 15.sp,
                                color = LeafGreen
                            )
                            Text(
                                text = "Over 40 top chefs showcasing organic farm recipe methods. Open registration starts today!",
                                fontSize = 11.sp,
                                color = WarmGrey,
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                }
            }

            // --- EVENT FEED FEED ---
            item {
                Text(
                    text = "Culinary Workshops & Streams",
                    fontWeight = FontWeight.Bold,
                    color = EarthyCharcoal,
                    fontSize = 15.sp,
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
            }

            items(liveEvents) { event ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                        .testTag("live_event_${event.id}"),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    shape = RoundedCornerShape(20.dp),
                    border = borderStateOf(WarmDivider)
                ) {
                    Column {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(150.dp)
                        ) {
                            AsyncImage(
                                model = event.imageUrl,
                                contentDescription = event.title,
                                modifier = Modifier.fillMaxSize(),
                                contentScale = ContentScale.Crop
                            )

                            // Status tags top-left overlay
                            Box(
                                modifier = Modifier
                                    .align(Alignment.TopStart)
                                    .padding(12.dp)
                                    .clip(RoundedCornerShape(6.dp))
                                    .background(if (event.isLiveNow) Color(0xFFC62828) else EarthyCharcoal)
                                    .padding(horizontal = 8.dp, vertical = 4.dp)
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    if (event.isLiveNow) {
                                        Box(
                                            modifier = Modifier
                                                .size(6.dp)
                                                .clip(CircleShape)
                                                .background(Color.White)
                                        )
                                    }
                                    Text(
                                        text = if (event.isLiveNow) "LIVE NOW" else "SCHEDULED",
                                        color = Color.White,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 9.sp
                                    )
                                }
                            }

                            // Viewers Overlay
                            Box(
                                modifier = Modifier
                                    .align(Alignment.BottomEnd)
                                    .padding(12.dp)
                                    .clip(RoundedCornerShape(6.dp))
                                    .background(Color.Black.copy(alpha = 0.6f))
                                    .padding(horizontal = 8.dp, vertical = 4.dp)
                            ) {
                                Text(
                                    text = event.viewersCount,
                                    color = Color.White,
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Medium
                                )
                            }
                        }

                        // Text details
                        Column(modifier = Modifier.padding(14.dp)) {
                            Text(
                                text = event.title,
                                fontWeight = FontWeight.Bold,
                                fontSize = 15.sp,
                                color = EarthyCharcoal,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                text = "Conducted by ${event.host} • ${event.timeLabel}",
                                color = WarmGrey,
                                fontSize = 12.sp
                            )

                            Spacer(modifier = Modifier.height(12.dp))

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Button(
                                    onClick = { },
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(38.dp),
                                    colors = ButtonDefaults.buttonColors(containerColor = EarthyOrange),
                                    shape = RoundedCornerShape(10.dp)
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.PlayArrow,
                                            contentDescription = "Watch",
                                            tint = Color.White,
                                            modifier = Modifier.size(16.dp)
                                        )
                                        Text(
                                            text = if (event.isLiveNow) "Tune In Stream" else "Setup Notification",
                                            fontSize = 12.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = Color.White
                                        )
                                    }
                                }

                                Spacer(modifier = Modifier.width(12.dp))

                                IconButton(
                                    onClick = { },
                                    modifier = Modifier
                                        .size(38.dp)
                                        .clip(RoundedCornerShape(10.dp))
                                        .background(SoftCream)
                                ) {
                                    Icon(Icons.Default.Share, "Share Event", tint = WarmGrey, modifier = Modifier.size(16.dp))
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

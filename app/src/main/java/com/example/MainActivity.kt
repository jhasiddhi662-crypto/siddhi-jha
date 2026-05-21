package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.database.ZematoDatabase
import com.example.data.repository.ZematoRepository
import com.example.ui.screens.*
import com.example.ui.theme.*
import com.example.ui.viewmodel.ZematoViewModel
import com.example.ui.viewmodel.ZematoViewModelFactory

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Support full bleed and Edge-to-Edge safe drawables
        enableEdgeToEdge()

        // Room Database Setup
        val database = ZematoDatabase.getDatabase(this)
        val repository = ZematoRepository(database.zematoDao())

        setContent {
            MyApplicationTheme {
                val viewModel: ZematoViewModel by viewModels {
                    ZematoViewModelFactory(repository)
                }

                val currentTab by viewModel.currentTab.collectAsState()
                val selectedRestaurant by viewModel.selectedRestaurant.collectAsState()
                
                var isViewingCart by remember { mutableStateOf(false) }

                Scaffold(
                    modifier = Modifier
                        .fillMaxSize()
                        .statusBarsPadding(), // Keeps status bars safe off camera notch!
                    bottomBar = {
                        // Draw bottom navigation row ONLY if we are NOT on a deep detail restaurant subscreen
                        if (selectedRestaurant == null && !isViewingCart) {
                            ZematoBottomNavigationBar(
                                currentTab = currentTab,
                                onTabSelected = { tab ->
                                    viewModel.selectTab(tab)
                                }
                            )
                        }
                    }
                ) { innerPadding ->
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(bottom = innerPadding.calculateBottomPadding()) // Adapt to bottom bar sizing
                    ) {
                        // --- SCREEN DESCRIPTIVE ROUTING ----
                        if (isViewingCart) {
                            CartCheckoutScreen(
                                viewModel = viewModel,
                                onBack = { isViewingCart = false },
                                onSubmitOrderSuccess = {
                                    isViewingCart = false
                                    viewModel.selectRestaurant(null) // Return home
                                    viewModel.selectTab("Money") // Go to Order Log history!
                                }
                            )
                        } else if (selectedRestaurant != null) {
                            RestaurantDetailScreen(
                                viewModel = viewModel,
                                restaurant = selectedRestaurant!!,
                                onBack = { viewModel.selectRestaurant(null) },
                                onViewCart = { isViewingCart = true }
                            )
                        } else {
                            when (currentTab) {
                                "Delivery" -> {
                                    DeliveryScreen(viewModel = viewModel)
                                }
                                "Dining" -> {
                                    DiningScreen(viewModel = viewModel)
                                }
                                "Live" -> {
                                    LiveScreen()
                                }
                                "Money" -> {
                                    MoneyScreen(viewModel = viewModel)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ZematoBottomNavigationBar(
    currentTab: String,
    onTabSelected: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    // Elegant custom bottom bar mapping the exact dimensions and branding of Zomato specs
    Row(
        modifier = modifier
            .fillMaxWidth()
            .background(Color.White)
            .border(1.dp, WarmDivider, RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp))
            .windowInsetsPadding(WindowInsets.navigationBars) // Ensure touch navigation gestural pills do not cut labels!
            .padding(vertical = 10.dp),
        horizontalArrangement = Arrangement.SpaceAround,
        verticalAlignment = Alignment.CenterVertically
    ) {
        val navItems = listOf(
            Triple("Delivery", Icons.Default.ElectricBike, Icons.Outlined.ElectricBike),
            Triple("Dining", Icons.Default.Dining, Icons.Outlined.Dining),
            Triple("Live", Icons.Default.LiveTv, Icons.Outlined.LiveTv),
            Triple("Money", Icons.Default.MonetizationOn, Icons.Outlined.MonetizationOn)
        )

        navItems.forEach { (tabName, filledIcon, outlinedIcon) ->
            val isActive = currentTab == tabName

            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(4.dp),
                modifier = Modifier
                    .width(80.dp)
                    .clickable { onTabSelected(tabName) }
                    .testTag("nav_tab_$tabName")
            ) {
                // Active status pill container background matches earthy highlight
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(18.dp))
                        .background(if (isActive) EarthyHighlight else Color.Transparent)
                        .padding(horizontal = 20.dp, vertical = 6.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = if (isActive) filledIcon else outlinedIcon,
                        contentDescription = "$tabName icon",
                        tint = if (isActive) EarthyOrange else WarmGrey,
                        modifier = Modifier.size(24.dp)
                    )
                }

                Text(
                    text = tabName,
                    fontSize = 10.sp,
                    fontWeight = if (isActive) FontWeight.Bold else FontWeight.Medium,
                    color = if (isActive) EarthyOrange else WarmGrey
                )
            }
        }
    }
}

package com.example.basic_ui

import android.R
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewScreenSizes
import androidx.compose.ui.unit.dp
import com.example.basic_ui.ui.theme.Basic_uiTheme
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.magnifier
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.Surface
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.remember
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.modifier.modifierLocalConsumer
import coil.compose.AsyncImage
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import androidx.compose.material.icons.filled.*
import androidx.compose.ui.Alignment

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Basic_uiTheme {
                Basic_uiApp()
            }
        }
    }
}

@PreviewScreenSizes
@Composable
fun Basic_uiApp() {
    var currentDestination by rememberSaveable {
        mutableStateOf(AppDestinations.HOME)
    }

    NavigationSuiteScaffold(
        navigationSuiteItems = {
            AppDestinations.entries.forEach {
                item(
                    icon = {
                        Icon(
                            it.icon,
                            contentDescription = it.label
                        )
                    },
                    label = { Text(it.label) },
                    selected = it == currentDestination,
                    onClick = { currentDestination = it }
                )
            }
        }
    ) {
        Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->

            when (currentDestination) {
                AppDestinations.HOME -> {
                    FoodHomeScreen()
                }

                AppDestinations.FAVORITES -> {
                    FavoritesScreen(modifier = Modifier.padding(innerPadding))
                }

                AppDestinations.PROFILE -> {
                    ProfileScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}


enum class AppDestinations(
    val label: String,
    val icon: ImageVector,
) {
    HOME("Home", Icons.Default.Home),
    FAVORITES("Favorites", Icons.Default.Favorite),
    PROFILE("Profile", Icons.Default.AccountBox),
}

data class HomeItem(
    val title: String,
    val subtitle: String,
    val imageUrl: String
)


val homeItems = listOf<HomeItem>(
    HomeItem(
        title = "Apple",
        subtitle = "Fresh red apples",
        imageUrl = "https://imgs.search.brave.com/u_wiy9m8FwLOUvA1ur4icrw1oD4CtA_CKbZjqljmElM/rs:fit:860:0:0:0/g:ce/aHR0cHM6Ly9pbWcu/ZnJlZXBpay5jb20v/cHJlbWl1bS1waG90/by9mcmVzaC1yZWQt/YXBwbGUtZnJ1aXQt/d2l0aC1zbGljZWQt/Z3JlZW4tbGVhdmVz/LWlzb2xhdGVkLXdo/aXRlLWJhY2tncm91/bmRfMjUyOTY1LTgu/anBnP3NlbXQ9YWlz/X2h5YnJpZCZ3PTc0/MCZxPTgw"
    ),
    HomeItem(
        title = "Banana",
        subtitle = "Healthy yellow bananas",
        imageUrl = "https://imgs.search.brave.com/BZeKvGexwDy_xb28KV6nd_sCcYB8PxofEA83Q-VKz_A/rs:fit:860:0:0:0/g:ce/aHR0cHM6Ly9pbWcu/ZnJlZXBpay5jb20v/cHJlbWl1bS1waG90/by95ZWxsb3ctYmFu/YW5hLWZydWl0LWJh/Y2tncm91bmQtYmFu/YW5hcy1waG90by13/YWxscGFwZXJfNTY4/ODg2LTgwNzQuanBn/P3NlbXQ9YWlzX2h5/YnJpZCZ3PTc0MCZx/PTgw"
    ),
    HomeItem(
        title = "Orange",
        subtitle = "Juicy oranges",
        imageUrl = "https://imgs.search.brave.com/bNBbPNuYGWCrqYo52sQ6oecfvWby8iEXo06PXeaZnew/rs:fit:860:0:0:0/g:ce/aHR0cHM6Ly9zdGF0/aWMudmVjdGVlenku/Y29tL3N5c3RlbS9y/ZXNvdXJjZXMvdGh1/bWJuYWlscy8wMjYv/NTY1LzkzNC9zbWFs/bC9vcmFuZ2UtZnJ1/aXQtanVpY3kteWVs/bG93LXJpcGUtYXJ0/LWlsbHVzdHJhdGlv/bi1mcmVlLXZlY3Rv/ci5qcGc"
    ),
    HomeItem(
        title = "Orange",
        subtitle = "Juicy oranges",
        imageUrl = "https://imgs.search.brave.com/bNBbPNuYGWCrqYo52sQ6oecfvWby8iEXo06PXeaZnew/rs:fit:860:0:0:0/g:ce/aHR0cHM6Ly9zdGF0/aWMudmVjdGVlenku/Y29tL3N5c3RlbS9y/ZXNvdXJjZXMvdGh1/bWJuYWlscy8wMjYv/NTY1LzkzNC9zbWFs/bC9vcmFuZ2UtZnJ1/aXQtanVpY3kteWVs/bG93LXJpcGUtYXJ0/LWlsbHVzdHJhdGlv/bi1mcmVlLXZlY3Rv/ci5qcGc"
    ),
    HomeItem(
        title = "Orange",
        subtitle = "Juicy oranges",
        imageUrl = "https://imgs.search.brave.com/bNBbPNuYGWCrqYo52sQ6oecfvWby8iEXo06PXeaZnew/rs:fit:860:0:0:0/g:ce/aHR0cHM6Ly9zdGF0/aWMudmVjdGVlenku/Y29tL3N5c3RlbS9y/ZXNvdXJjZXMvdGh1/bWJuYWlscy8wMjYv/NTY1LzkzNC9zbWFs/bC9vcmFuZ2UtZnJ1/aXQtanVpY3kteWVs/bG93LXJpcGUtYXJ0/LWlsbHVzdHJhdGlv/bi1mcmVlLXZlY3Rv/ci5qcGc"
    ),
    HomeItem(
        title = "Orange",
        subtitle = "Juicy oranges",
        imageUrl = "https://imgs.search.brave.com/bNBbPNuYGWCrqYo52sQ6oecfvWby8iEXo06PXeaZnew/rs:fit:860:0:0:0/g:ce/aHR0cHM6Ly9zdGF0/aWMudmVjdGVlenku/Y29tL3N5c3RlbS9y/ZXNvdXJjZXMvdGh1/bWJuYWlscy8wMjYv/NTY1LzkzNC9zbWFs/bC9vcmFuZ2UtZnJ1/aXQtanVpY3kteWVs/bG93LXJpcGUtYXJ0/LWlsbHVzdHJhdGlv/bi1mcmVlLXZlY3Rv/ci5qcGc"
    )
)






data class CategoryItem(val name: String, val emoji: String)
data class PartnerItem(
    val name: String,
    val distanceKm: String,
    val rating: String,
    val tags: String,
    val imageUrl: String
)

enum class FeedTab(val label: String) { Nearby("Nearby"), Sales("Sales"), Rate("Rate"), Fast("Fast") }

// -----------------------------
// Screen
// -----------------------------
@Composable
fun FoodHomeScreen() {
    var selectedTab by remember { mutableStateOf(FeedTab.Nearby) }
    var bottomSelected by remember { mutableStateOf(0) }

    val categories = remember {
        listOf(
            CategoryItem("Sandwich", "🥪"),
            CategoryItem("Pizza", "🍕"),
            CategoryItem("Burgers", "🍔"),
            CategoryItem("Donut", "🍩"),
            CategoryItem("Coffee", "☕"),

        )
    }

    val partners = remember {
        listOf(
            PartnerItem(
                name = "Subway",
                distanceKm = "1.5km",
                rating = "4.8",
                tags = "Open • Snack Lab, CA 85322",
                imageUrl = "https://imgs.search.brave.com/VkP5WnAlH3pcFc2VVaDVVSHIjwlBtoOmMOlgLvgqSwg/rs:fit:860:0:0:0/g:ce/aHR0cHM6Ly90NC5m/dGNkbi5uZXQvanBn/LzAyLzQ0LzYxLzE5/LzM2MF9GXzI0NDYx/MTkyN195cmgwWklZ/d09HVER1clZuQ01B/dDdDcThEUjRzQmtC/MC5qcGc"
            ),
            PartnerItem(
                name = "Taco Bell",
                distanceKm = "2.1km",
                rating = "4.6",
                tags = "Close • Snack Bell",
                imageUrl = "https://imgs.search.brave.com/3jvsVIR-NYTN-hi7QeEB2jhH91FaJZxI8p_9kUTHl_I/rs:fit:860:0:0:0/g:ce/aHR0cHM6Ly90NC5m/dGNkbi5uZXQvanBn/LzE0Lzg4LzI4Lzc5/LzM2MF9GXzE0ODgy/ODc5MzZfOGtlWEZt/UXVXNG9DejA0QWlV/c3hmVXowZ21tQkhU/MHguanBn"
            ),
            PartnerItem(
                name = "Taco Bell",
                distanceKm = "2.1km",
                rating = "4.6",
                tags = "Close • Snack Bell",
                imageUrl = "https://imgs.search.brave.com/3jvsVIR-NYTN-hi7QeEB2jhH91FaJZxI8p_9kUTHl_I/rs:fit:860:0:0:0/g:ce/aHR0cHM6Ly90NC5m/dGNkbi5uZXQvanBn/LzE0Lzg4LzI4Lzc5/LzM2MF9GXzE0ODgy/ODc5MzZfOGtlWEZt/UXVXNG9DejA0QWlV/c3hmVXowZ21tQkhU/MHguanBn"
            ),
            PartnerItem(
                name = "Taco Bell",
                distanceKm = "2.1km",
                rating = "4.6",
                tags = "Close • Snack Bell",
                imageUrl = "https://imgs.search.brave.com/3jvsVIR-NYTN-hi7QeEB2jhH91FaJZxI8p_9kUTHl_I/rs:fit:860:0:0:0/g:ce/aHR0cHM6Ly90NC5m/dGNkbi5uZXQvanBn/LzE0Lzg4LzI4Lzc5/LzM2MF9GXzE0ODgy/ODc5MzZfOGtlWEZt/UXVXNG9DejA0QWlV/c3hmVXowZ21tQkhU/MHguanBn"
            ),
        )
    }

    val restaurants = remember {
        listOf(
            PartnerItem(
                name = "Burger King",
                distanceKm = "0.8km",
                rating = "4.8",
                tags = "Open • Fastfood • Burger",
                imageUrl = "https://imgs.search.brave.com/Vqx3SB63pj26z7KTX4Kl_5sZxvFHPHoOzgF1UAif_fE/rs:fit:860:0:0:0/g:ce/aHR0cHM6Ly9tZWRp/YS5nZXR0eWltYWdl/cy5jb20vaWQvMTIx/MDkxMzc0L3Bob3Rv/L3NhbmR3aWNoLXdp/dGgtc21va2VkLWhh/bS1jaGVlc2UtYW5k/LXZlZ2V0YWJsZS5q/cGc_cz02MTJ4NjEy/Jnc9MCZrPTIwJmM9/TXVEZmw3UTRRZDFD/ek1fUmx5VVR1Wk9u/MEtJbm82azFod0RI/MWdhWUVPQT0"
            ),
            PartnerItem(
                name = "Taco Bell",
                distanceKm = "1.0km",
                rating = "4.0",
                tags = "Open • Fastfood • Seafood",
                imageUrl = "https://imgs.search.brave.com/czm4APVmNFiP-5mIHK_GKYemoQECNTORRCkj9JN-G2I/rs:fit:860:0:0:0/g:ce/aHR0cHM6Ly9tZWRp/YS5pc3RvY2twaG90/by5jb20vaWQvMTkx/OTQ3Njk1Ni9waG90/by9zZWFmb29kLXBs/YXR0ZXItd2l0aC1n/cmlsbGVkLWxhbmdv/dXN0aW5lLWNyYWIt/c2hyaW1wcy1zcXVp/ZC1hbmQtc2FsYWQu/anBnP3M9NjEyeDYx/MiZ3PTAmaz0yMCZj/PV9aam5NcjYxNnRN/YlQzdEJtcHRIZzJo/OVdEcTVfbXJuRTRU/R3ZyTERucFU9"
            ),
            PartnerItem(
                name = "Taco Bell",
                distanceKm = "1.0km",
                rating = "4.0",
                tags = "Open • Fastfood • Seafood",
                imageUrl = "https://imgs.search.brave.com/czm4APVmNFiP-5mIHK_GKYemoQECNTORRCkj9JN-G2I/rs:fit:860:0:0:0/g:ce/aHR0cHM6Ly9tZWRp/YS5pc3RvY2twaG90/by5jb20vaWQvMTkx/OTQ3Njk1Ni9waG90/by9zZWFmb29kLXBs/YXR0ZXItd2l0aC1n/cmlsbGVkLWxhbmdv/dXN0aW5lLWNyYWIt/c2hyaW1wcy1zcXVp/ZC1hbmQtc2FsYWQu/anBnP3M9NjEyeDYx/MiZ3PTAmaz0yMCZj/PV9aam5NcjYxNnRN/YlQzdEJtcHRIZzJo/OVdEcTVfbXJuRTRU/R3ZyTERucFU9"
            ),
            PartnerItem(
                name = "Taco Bell",
                distanceKm = "1.0km",
                rating = "4.0",
                tags = "Open • Fastfood • Seafood",
                imageUrl = "https://imgs.search.brave.com/czm4APVmNFiP-5mIHK_GKYemoQECNTORRCkj9JN-G2I/rs:fit:860:0:0:0/g:ce/aHR0cHM6Ly9tZWRp/YS5pc3RvY2twaG90/by5jb20vaWQvMTkx/OTQ3Njk1Ni9waG90/by9zZWFmb29kLXBs/YXR0ZXItd2l0aC1n/cmlsbGVkLWxhbmdv/dXN0aW5lLWNyYWIt/c2hyaW1wcy1zcXVp/ZC1hbmQtc2FsYWQu/anBnP3M9NjEyeDYx/MiZ3PTAmaz0yMCZj/PV9aam5NcjYxNnRN/YlQzdEJtcHRIZzJo/OVdEcTVfbXJuRTRU/R3ZyTERucFU9"
            ),
        )
    }

    Scaffold(
        containerColor = Color(0xFFF7F7F7),
//        bottomBar = {
//            NavigationBar {
//                NavigationBarItem(
//                    selected = bottomSelected == 0,
//                    onClick = { bottomSelected = 0 },
//                    icon = { Icon(Icons.Default.Home, null) },
//                    label = { Text("Home") }
//                )
//                NavigationBarItem(
//                    selected = bottomSelected == 1,
//                    onClick = { bottomSelected = 1 },
//                    icon = { Icon(Icons.Default.ReceiptLong, null) },
//                    label = { Text("Orders") }
//                )
//                NavigationBarItem(
//                    selected = bottomSelected == 2,
//                    onClick = { bottomSelected = 2 },
//                    icon = { Icon(Icons.Default.ChatBubbleOutline, null) },
//                    label = { Text("Chat") }
//                )
//                NavigationBarItem(
//                    selected = bottomSelected == 3,
//                    onClick = { bottomSelected = 3 },
//                    icon = { Icon(Icons.Default.Person, null) },
//                    label = { Text("Profile") }
//                )
//            }
//        }
    ) { inner ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(inner)
        ) {
            // Scrollable body
            val scroll = rememberScrollState()
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(scroll)
                    .padding(bottom = 12.dp)
            ) {
                Spacer(Modifier.height(8.dp))

                // Top header card
                HomeHeaderCard(
                    address = "1014 Prospect Vall",
                    modifier = Modifier.padding(horizontal = 16.dp)
                )

                Spacer(Modifier.height(14.dp))

                // Category
                SectionHeader(
                    title = "Category",
                    action = "See all",
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
                Spacer(Modifier.height(10.dp))
                CategoryRow(
                    items = categories,
                    modifier = Modifier.padding(horizontal = 16.dp)
                )

                Spacer(Modifier.height(18.dp))

                // Best Partners
                SectionHeader(
                    title = "Best Partners",
                    action = "See all",
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
                Spacer(Modifier.height(10.dp))
                PartnerHorizontalRow(
                    items = partners,
                    modifier = Modifier.padding(horizontal = 16.dp)
                )

                Spacer(Modifier.height(16.dp))

                // Tabs
                FeedTabs(
                    selected = selectedTab,
                    onSelect = { selectedTab = it },
                    modifier = Modifier.padding(horizontal = 16.dp)
                )

                Spacer(Modifier.height(12.dp))

                // Restaurant cards (vertical)
                restaurants.forEach { r ->
                    RestaurantCard(
                        item = r,
                        modifier = Modifier
                            .padding(horizontal = 16.dp)
                            .padding(bottom = 12.dp)
                    )
                }

                Spacer(Modifier.height(12.dp))
            }
        }
    }
}

@Composable
fun NavigationBarItem(
    selected: Boolean,
    onClick: () -> Unit,
    label: () -> Unit
) {
    TODO("Not yet implemented")
}

// -----------------------------
// Components
// -----------------------------
val text = "";
@Composable
fun HomeHeaderCard(
    address: String,
    modifier: Modifier = Modifier,
    onSearchClick: () -> Unit = {},
    onAddressClick: () -> Unit = {},
    onFilterClick: () -> Unit = {}
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(28.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Search
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp)
                    .clickable { onSearchClick() },
                shape = RoundedCornerShape(18.dp),
                color = Color(0xFFF3F4F6)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxSize(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Default.Place, null, tint = Color(0xFF9CA3AF))
                    Spacer(Modifier.width(10.dp))
//                    Text(
//                        "Search on Coody",
//                        color = Color(0xFF9CA3AF),
//                        style = MaterialTheme.typography.bodyLarge
//                    )
                    TextField(
                        value = text,
                        onValueChange = {
                        },
                        shape = RoundedCornerShape(18.dp)
                    )
                }
            }

            // Delivery + Filter
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    modifier = Modifier.weight(1f),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Default.Navigation, null, tint = Color(0xFF9CA3AF))
                    Spacer(Modifier.width(12.dp))

                    Column(Modifier.clickable { onAddressClick() }) {
                        Text(
                            "Delivery to",
                            color = Color(0xFFF59E0B),
                            style = MaterialTheme.typography.labelLarge
                        )
                        Spacer(Modifier.height(4.dp))
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                address,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.SemiBold
                            )
                            Icon(
                                Icons.Default.ArrowDropDown,
                                null,
                                tint = Color(0xFFF59E0B)
                            )
                        }
                    }
                }

                Surface(
                    modifier = Modifier
                        .height(48.dp)
                        .clickable { onFilterClick() },
                    shape = RoundedCornerShape(18.dp),
                    color = Color(0xFFF3F4F6)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxHeight()
                            .padding(horizontal = 16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Default.Tune, null, tint = Color(0xFF9CA3AF))
                        Spacer(Modifier.width(10.dp))
                        Text("Filter", fontWeight = FontWeight.SemiBold)
                    }
                }
            }

            // little handle
            Box(Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                Box(
                    Modifier
                        .width(56.dp)
                        .height(6.dp)
                        .clip(RoundedCornerShape(999.dp))
                        .background(Color(0xFFE5E7EB))
                )
            }
        }
    }
}

@Composable
fun SectionHeader(title: String, action: String, modifier: Modifier = Modifier) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            title,
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.weight(1f)
        )
        Text(
            action,
            color = Color(0xFFF59E0B),
            style = MaterialTheme.typography.labelLarge
        )
    }
}

@Composable
fun CategoryRow(items: List<CategoryItem>, modifier: Modifier = Modifier) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .horizontalScroll(rememberScrollState()),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items.forEach { c ->
            CategoryChip(
                title = c.name,
                emoji = c.emoji,
//                modifier = Modifier.weight(1f)
            )
//            if (c != items.last()) Spacer(Modifier.width(12.dp))
        }
    }
}

@Composable
fun CategoryChip(title: String, emoji: String, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier.height(110.dp).width(110.dp),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .size(54.dp)
                    .clip(CircleShape)
                    .background(Color(0xFFF3F4F6)),
                contentAlignment = Alignment.Center
            ) {
                Text(emoji, style = MaterialTheme.typography.headlineSmall)
            }
            Spacer(Modifier.height(10.dp))
            Text(title, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold)
        }
    }
}

@Composable
fun PartnerHorizontalRow(items: List<PartnerItem>, modifier: Modifier = Modifier) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .horizontalScroll(rememberScrollState()),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items.forEach { p ->
            PartnerCard(item = p)
        }
    }
}

@Composable
fun PartnerCard(item: PartnerItem) {
    Card(
        modifier = Modifier.width(230.dp),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column {
            AsyncImage(
                model = item.imageUrl,
                contentDescription = item.name,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(120.dp),
                contentScale = ContentScale.Crop,
            )
            Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text(item.name, fontWeight = FontWeight.Bold)
                Text(item.tags, color = Color(0xFF6B7280), style = MaterialTheme.typography.bodySmall)
                Row(verticalAlignment = Alignment.CenterVertically) {
                    AssistChipSmall(text = item.rating, icon = Icons.Default.Star)
                    Spacer(Modifier.width(8.dp))
                    AssistChipSmall(text = item.distanceKm, icon = Icons.Default.Place)
                }
            }
        }
    }
}

@Composable
fun FeedTabs(selected: FeedTab, onSelect: (FeedTab) -> Unit, modifier: Modifier = Modifier) {
    val tabs = FeedTab.entries
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(18.dp))
            .background(Color.White)
            .padding(6.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        tabs.forEach { t ->
            val isSel = t == selected
            Box(
                modifier = Modifier
                    .weight(1f)
                    .height(40.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(if (isSel) Color(0xFFFDE68A) else Color.Transparent)
                    .clickable { onSelect(t) },
                contentAlignment = Alignment.Center
            ) {
                Text(
                    t.label,
                    fontWeight = if (isSel) FontWeight.Bold else FontWeight.Medium,
                    color = if (isSel) Color(0xFF111827) else Color(0xFF6B7280)
                )
            }
            if (t != tabs.last()) Spacer(Modifier.width(6.dp))
        }
    }
}

@Composable
fun RestaurantCard(item: PartnerItem, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column {
            AsyncImage(
                model = item.imageUrl,
                contentDescription = item.name,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(160.dp),
                contentScale = ContentScale.Crop
            )
            Column(
                modifier = Modifier.padding(12.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Text(item.name, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
                Text(item.tags, color = Color(0xFF6B7280), style = MaterialTheme.typography.bodySmall)

                Row(verticalAlignment = Alignment.CenterVertically) {
                    AssistChipSmall(text = item.rating, icon = Icons.Default.Star)
                    Spacer(Modifier.width(8.dp))
                    AssistChipSmall(text = item.distanceKm, icon = Icons.Default.Place)
                    Spacer(Modifier.width(8.dp))
                    AssistChipSmall(text = "Free shipping", icon = Icons.Default.LocalShipping)
                }
            }
        }
    }
}

@Composable
fun AssistChipSmall(text: String, icon: ImageVector) {
    Surface(
        shape = RoundedCornerShape(999.dp),
        color = Color(0xFFF3F4F6)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(icon, null, modifier = Modifier.size(16.dp), tint = Color(0xFF6B7280))
            Spacer(Modifier.width(6.dp))
            Text(text, style = MaterialTheme.typography.labelMedium, color = Color(0xFF374151))
        }
    }
}




@Composable
fun GreetingSection(userName: String) {
    var text by remember { mutableStateOf("") }
    Column {
        TextField(
            value = text,
            onValueChange = { newText ->
                text = newText
            },
            label = { Text("Enter your name") },
            modifier = Modifier.fillMaxWidth(),
        )
        Row() {

            Column() {
                Text(
                    modifier = Modifier.padding(top = 10.dp),
                    text = "Good Morning,",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.Gray
                )
                Text(
                    text = userName,
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,

                    )
            }
        }

    }
}



@Composable
fun QuickActions() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        ActionCard("Profile", icon = Icons.Default.Person)
        ActionCard("Settings", Icons.Default.Settings)
        ActionCard("Help", Icons.Default.Build)
    }
}


@Composable
fun ActionCard(title: String, icon: ImageVector) {
    Card(
        modifier = Modifier.size(100.dp),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(icon, contentDescription = title)
            Spacer(modifier = Modifier.height(8.dp))
            Text(title, style = MaterialTheme.typography.bodySmall)
        }
    }
}


@Composable
fun SectionTitle(title: String) {
    Text(
        text = title,
        style = MaterialTheme.typography.titleMedium,
        modifier = Modifier.padding(vertical = 8.dp)
    )
}


@Composable
fun HomeListItem(
    title: String,
    subtitle: String,
    imageUrl: String
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(10.dp),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(12.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {

            AsyncImage(
                model = imageUrl,
                contentDescription = null,
                modifier = Modifier
                    .size(60.dp)
                    .clip(RoundedCornerShape(8.dp)),
                contentScale = ContentScale.Crop
            )
            Column() {
                Text(title, fontWeight = FontWeight.Bold)
                Text(subtitle, color = Color.Gray)
            }
        }
    }
}



@Composable
fun FavoritesScreen(modifier: Modifier = Modifier) {
   Scaffold(
       modifier = modifier.fillMaxSize().padding(14.dp)
   ) {innerPadding ->
       // Use LazyColumn for lists to enable scrolling and proper layout
       LazyColumn(
           modifier = Modifier
               .fillMaxSize()
               .padding(innerPadding) // Apply Scaffold padding here
               .padding(14.dp),       // Your custom screen padding
           verticalArrangement = Arrangement.spacedBy(16.dp) // Gap between items
       ) {
           items(6) { // Renders 6 items (index 0 to 5)
               FavItems()
           }
       }
   }
}


@Composable
fun FavItems(){
    Row(verticalAlignment = Alignment.CenterVertically) {
        Card(
            modifier =  Modifier.size(110.dp),
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
        ) {
            AsyncImage(
                model = "https://imgs.search.brave.com/5QyDcRumKv-_svhUY4WUHQBjOp9AyJT5fFmpkamthyY/rs:fit:860:0:0:0/g:ce/aHR0cHM6Ly9tZWRp/YS5nZXR0eWltYWdl/cy5jb20vaWQvMTkx/NTE3ODg2Mi9waG90/by9idXJnZXIta2lu/Zy1sb2dvLWlzLXNl/ZW4tYXQtdGhlLXNo/b3BwaW5nLW1hbGwt/aW4ta3Jha293LXBv/bGFuZC1vbi1qYW51/YXJ5LTEwLTIwMjQu/anBnP3M9NjEyeDYx/MiZ3PTAmaz0yMCZj/PUZfbkUwYnhiejc1/UGJKRzR5OE5FVm4w/OWpOdWR1QkZXTnNN/SFdhMlo5b2M9",
                contentDescription = "",
                modifier = Modifier
                    .fillMaxWidth()
                    .height(120.dp),
                contentScale = ContentScale.Crop
            )
        }

        Spacer(Modifier.width(12.dp)) // Manual gap after card

        Column(modifier = Modifier.weight(1f)) { // This expands to fill space
            Text("Burger King")
            Text("2.5 USD . Food")
        }

        Icon(Icons.Default.Favorite, contentDescription = null)
    }



}


@Composable
fun ProfileScreen(modifier: Modifier = Modifier) {
    Text(
        text = "Profile Screen",
        modifier = modifier
    )
}


@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Basic_uiTheme {
       // Greeting("Tester")
    }

}
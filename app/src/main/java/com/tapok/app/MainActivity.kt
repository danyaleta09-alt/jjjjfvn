package com.tapok.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid
import androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridCells
import androidx.compose.foundation.lazy.staggeredgrid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.tapok.app.ui.components.ElasticOverscroll
import com.tapok.app.ui.theme.TapokTheme
import kotlin.random.Random

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TapokTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    FeedScreen()
                }
            }
        }
    }
}

enum class GridLayout(val label: String) {
    MASONRY("Masonry"),
    BALANCED("Balanced"),
    SINGLE("Single"),
    MAGAZINE("Magazine"),
    THREE_COL("3 columns"),
}

data class PinItem(
    val id: Int,
    val imageUrl: String,
    val heightDp: Int,
    val placeholderColor: Long,
    val author: String,
    val authorColor: Long,
    val authorInitial: String,
)

private val AUTHORS = listOf(
    "marina" to 0xFFE07A5F,
    "alex.walk" to 0xFF3D8B8F,
    "kira_n" to 0xFF6A3FA0,
    "sonyа" to 0xFFC56F1C,
    "nikita.f" to 0xFF575FC8,
    "lera" to 0xFFCE4F7D,
    "ivan_p" to 0xFF1E875C,
    "olya" to 0xFFA85F63,
    "den.is" to 0xFF3C8F5A,
    "vika" to 0xFF5E6593,
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FeedScreen() {
    var layout by remember { mutableStateOf(GridLayout.BALANCED) }
    var menuOpen by remember { mutableStateOf(false) }

    val pins = remember {
        val palette = longArrayOf(
            0xFFE8D5C4, 0xFFD4E5E8, 0xFFE5D4E8, 0xFFD4E8D5,
            0xFFE8E0D4, 0xFFD4D8E8, 0xFFE8D4D8, 0xFFD8E8E0
        )
        List(48) { index ->
            val id = index + 1
            val height = when (id % 7) {
                0 -> Random(id).nextInt(280, 380)
                1, 2 -> Random(id).nextInt(160, 210)
                3 -> Random(id).nextInt(320, 420)
                else -> Random(id).nextInt(200, 280)
            }
            val (name, color) = AUTHORS[id % AUTHORS.size]
            PinItem(
                id = id,
                imageUrl = "https://picsum.photos/seed/tapok$id/480/$height",
                heightDp = height,
                placeholderColor = palette[id % palette.size],
                author = name,
                authorColor = color,
                authorInitial = name.first().uppercaseChar().toString(),
            )
        }
    }

    Scaffold(
        containerColor = Color.Transparent,
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Box {
                        Text(
                            text = "тапок",
                            fontWeight = FontWeight.Bold,
                            fontSize = 22.sp,
                            color = Color.White,
                            modifier = Modifier.clickable { menuOpen = true }
                        )
                        DropdownMenu(
                            expanded = menuOpen,
                            onDismissRequest = { menuOpen = false }
                        ) {
                            GridLayout.entries.forEach { option ->
                                DropdownMenuItem(
                                    text = {
                                        Text(
                                            text = option.label,
                                            fontWeight = if (option == layout) FontWeight.Bold else FontWeight.Normal
                                        )
                                    },
                                    onClick = {
                                        layout = option
                                        menuOpen = false
                                    }
                                )
                            }
                        }
                    }
                },
                actions = {
                    IconButton(onClick = { }) {
                        Icon(
                            imageVector = Icons.Default.Search,
                            contentDescription = "Поиск",
                            tint = Color.White
                        )
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = Color.Transparent,
                    titleContentColor = Color.White,
                    actionIconContentColor = Color.White
                ),
                modifier = Modifier.statusBarsPadding()
            )
        }
    ) { innerPadding ->
        ElasticOverscroll(
            modifier = Modifier.fillMaxSize(),
            maxVertical = 72.dp
        ) {
            Box(modifier = Modifier.fillMaxSize()) {
                when (layout) {
                    GridLayout.MASONRY -> MasonryFeed(pins, innerPadding)
                    GridLayout.BALANCED -> BalancedFeed(pins, innerPadding)
                    GridLayout.SINGLE -> SingleFeed(pins, innerPadding)
                    GridLayout.MAGAZINE -> MagazineFeed(pins, innerPadding)
                    GridLayout.THREE_COL -> ThreeColFeed(pins, innerPadding)
                }

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(150.dp)
                        .align(Alignment.TopCenter)
                        .background(
                            brush = Brush.verticalGradient(
                                colors = listOf(
                                    Color.Black.copy(alpha = 0.50f),
                                    Color.Black.copy(alpha = 0.18f),
                                    Color.Transparent
                                )
                            )
                        )
                )
            }
        }
    }
}

@Composable
private fun MasonryFeed(pins: List<PinItem>, padding: PaddingValues) {
    LazyVerticalStaggeredGrid(
        columns = StaggeredGridCells.Adaptive(minSize = 158.dp),
        contentPadding = PaddingValues(
            start = 10.dp, end = 10.dp,
            top = padding.calculateTopPadding() + 6.dp,
            bottom = 24.dp
        ),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        verticalItemSpacing = 10.dp,
        modifier = Modifier.fillMaxSize()
    ) {
        items(pins, key = { it.id }) { pin ->
            PinCard(pin = pin, imageHeight = pin.heightDp.dp)
        }
    }
}

@Composable
private fun BalancedFeed(pins: List<PinItem>, padding: PaddingValues) {
    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        contentPadding = PaddingValues(
            start = 10.dp, end = 10.dp,
            top = padding.calculateTopPadding() + 6.dp,
            bottom = 24.dp
        ),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
        modifier = Modifier.fillMaxSize()
    ) {
        items(pins, key = { it.id }) { pin ->
            PinCard(pin = pin, imageHeight = 170.dp)
        }
    }
}

@Composable
private fun SingleFeed(pins: List<PinItem>, padding: PaddingValues) {
    LazyColumn(
        contentPadding = PaddingValues(
            start = 12.dp, end = 12.dp,
            top = padding.calculateTopPadding() + 6.dp,
            bottom = 24.dp
        ),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier.fillMaxSize()
    ) {
        items(pins, key = { it.id }) { pin ->
            PinCard(pin = pin, imageHeight = 220.dp)
        }
    }
}

@Composable
private fun MagazineFeed(pins: List<PinItem>, padding: PaddingValues) {
    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        contentPadding = PaddingValues(
            start = 10.dp, end = 10.dp,
            top = padding.calculateTopPadding() + 6.dp,
            bottom = 24.dp
        ),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
        modifier = Modifier.fillMaxSize()
    ) {
        pins.forEachIndexed { index, pin ->
            val isHero = index % 5 == 0
            item(
                key = pin.id,
                span = { GridItemSpan(if (isHero) 2 else 1) }
            ) {
                PinCard(
                    pin = pin,
                    imageHeight = if (isHero) 180.dp else 150.dp
                )
            }
        }
    }
}

@Composable
private fun ThreeColFeed(pins: List<PinItem>, padding: PaddingValues) {
    LazyVerticalGrid(
        columns = GridCells.Fixed(3),
        contentPadding = PaddingValues(
            start = 8.dp, end = 8.dp,
            top = padding.calculateTopPadding() + 6.dp,
            bottom = 24.dp
        ),
        horizontalArrangement = Arrangement.spacedBy(6.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp),
        modifier = Modifier.fillMaxSize()
    ) {
        items(pins, key = { it.id }) { pin ->
            PinCard(pin = pin, imageHeight = 130.dp, compact = true)
        }
    }
}

@Composable
fun PinCard(
    pin: PinItem,
    imageHeight: Dp,
    modifier: Modifier = Modifier,
    compact: Boolean = false
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(if (compact) 10.dp else 14.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column {
            val context = LocalContext.current
            AsyncImage(
                model = ImageRequest.Builder(context)
                    .data(pin.imageUrl)
                    .crossfade(280)
                    .size(480, (imageHeight.value * 2).toInt().coerceAtLeast(200))
                    .build(),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(imageHeight)
                    .background(Color(pin.placeholderColor))
            )
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(
                        horizontal = if (compact) 6.dp else 9.dp,
                        vertical = if (compact) 5.dp else 7.dp
                    )
            ) {
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .size(if (compact) 16.dp else 20.dp)
                        .clip(CircleShape)
                        .background(Color(pin.authorColor))
                ) {
                    Text(
                        text = pin.authorInitial,
                        color = Color.White,
                        fontSize = if (compact) 8.sp else 9.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
                Spacer(modifier = Modifier.width(if (compact) 5.dp else 7.dp))
                Text(
                    text = pin.author,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.88f),
                    fontSize = if (compact) 10.sp else 12.sp,
                    fontWeight = FontWeight.Medium,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f)
                )
                Text(
                    text = "⋮",
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.45f),
                    fontSize = if (compact) 12.sp else 14.sp,
                    modifier = Modifier.padding(start = 4.dp)
                )
            }
        }
    }
}

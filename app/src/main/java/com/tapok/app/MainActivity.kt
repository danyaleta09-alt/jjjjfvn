package com.tapok.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid
import androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridCells
import androidx.compose.foundation.lazy.staggeredgrid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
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

data class PinItem(
    val id: Int,
    val imageUrl: String,
    /** Target height in dp — drives the staggered masonry look */
    val heightDp: Int,
    /** Soft placeholder colour while image loads (reduces perceived lag) */
    val placeholderColor: Long
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FeedScreen() {
    // 50 pins with deliberately varied aspect ratios for a natural Pinterest feel.
    // Heights are fixed at creation time so the grid never jumps after load.
    // Placeholder colours are muted pastels that match the eventual photo vibe.
    val pins = remember {
        val palette = longArrayOf(
            0xFFE8D5C4, 0xFFD4E5E8, 0xFFE5D4E8, 0xFFD4E8D5,
            0xFFE8E0D4, 0xFFD4D8E8, 0xFFE8D4D8, 0xFFD8E8E0
        )
        List(50) { index ->
            val id = index + 1
            // Wider height range → more dramatic staggered columns
            val height = when (id % 7) {
                0 -> Random(id).nextInt(280, 380)   // tall
                1, 2 -> Random(id).nextInt(160, 210) // short
                3 -> Random(id).nextInt(320, 420)   // very tall
                else -> Random(id).nextInt(200, 280) // medium
            }
            PinItem(
                id = id,
                // picsum + seed = stable image; Coil requests WebP when possible
                imageUrl = "https://picsum.photos/seed/tapok$id/480/$height",
                heightDp = height,
                placeholderColor = palette[id % palette.size]
            )
        }
    }

    Scaffold(
        containerColor = Color.Transparent,
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        text = "тапок",
                        fontWeight = FontWeight.Bold,
                        fontSize = 22.sp,
                        color = Color.White
                    )
                },
                actions = {
                    IconButton(onClick = { /* TODO: search */ }) {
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
        // ElasticOverscroll replaces the default Android stretch/glow
        // with a smooth iOS-style rubber-band translation (from Letify).
        ElasticOverscroll(
            modifier = Modifier.fillMaxSize(),
            maxVertical = 72.dp
        ) {
            Box(modifier = Modifier.fillMaxSize()) {
                LazyVerticalStaggeredGrid(
                    columns = StaggeredGridCells.Adaptive(minSize = 158.dp),
                    contentPadding = PaddingValues(
                        start = 10.dp,
                        end = 10.dp,
                        top = innerPadding.calculateTopPadding() + 6.dp,
                        bottom = 24.dp
                    ),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalItemSpacing = 10.dp,
                    modifier = Modifier.fillMaxSize()
                ) {
                    items(
                        items = pins,
                        key = { it.id }
                    ) { pin ->
                        PinCard(pin = pin)
                    }
                }

                // Soft gallery-style top fade under the transparent header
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
fun PinCard(pin: PinItem) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        )
    ) {
        val context = LocalContext.current
        AsyncImage(
            model = ImageRequest.Builder(context)
                .data(pin.imageUrl)
                .crossfade(300)
                // Decode at roughly the display size → less memory, less lag
                .size(480, pin.heightDp * 2)
                .build(),
            contentDescription = "Pin ${pin.id}",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxWidth()
                .height(pin.heightDp.dp)
                .background(Color(pin.placeholderColor))
        )
    }
}

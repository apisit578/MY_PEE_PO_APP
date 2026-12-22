package com.example.mypeepoapp.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.background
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Shuffle
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mypeepoapp.model.PeepoFlavor
import com.example.mypeepoapp.ui.components.PeepoCupView
import com.example.mypeepoapp.ui.components.PeepoFlavorItemCard
import com.example.mypeepoapp.ui.components.PeepoStatsDialog
import com.example.mypeepoapp.viewmodel.PeepoViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PeepoHomeScreen(
    viewModel: PeepoViewModel,
    modifier: Modifier = Modifier
) {
    val uiState by viewModel.uiState.collectAsState()
    var showStatsDialog by remember { mutableStateOf(false) }

    val currentFlavor = uiState.selectedFlavor

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(text = "🍬", fontSize = 24.sp)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Peepo Jelly Studio",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.ExtraBold,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                    }
                },
                actions = {
                    IconButton(onClick = { showStatsDialog = true }) {
                        Icon(
                            imageVector = Icons.Default.EmojiEvents,
                            contentDescription = "Stats",
                            tint = Color(0xFFFFB300)
                        )
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.3f)
                )
            )
        },
        modifier = modifier
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // 1. Hero Card (Interactive Peepo Jelly Cup)
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(28.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = currentFlavor.primaryColor.copy(alpha = 0.08f)
                    ),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        // Badge Tag
                        Surface(
                            shape = CircleShape,
                            color = currentFlavor.primaryColor,
                            contentColor = Color.White
                        ) {
                            Text(
                                text = "${currentFlavor.emoji} ${currentFlavor.nameTh}",
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp)
                            )
                        }

                        Spacer(modifier = Modifier.height(8.dp))

                        // Interactive Canvas Peepo Cup
                        PeepoCupView(
                            flavor = currentFlavor,
                            isLidPeeled = uiState.isLidPeeled,
                            isPeeling = uiState.isPeeling,
                            peelTrigger = uiState.peelTrigger,
                            onPeelClick = { viewModel.peelPeepo() }
                        )

                        // Feedback Message / Toast Banner
                        AnimatedVisibility(
                            visible = true,
                            enter = fadeIn() + slideInVertically(),
                            exit = fadeOut() + slideOutVertically()
                        ) {
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = MaterialTheme.colorScheme.surface,
                                shadowElevation = 2.dp
                            ) {
                                Text(
                                    text = uiState.feedbackMessage,
                                    style = MaterialTheme.typography.bodyMedium,
                                    fontWeight = FontWeight.SemiBold,
                                    color = currentFlavor.primaryColor,
                                    textAlign = TextAlign.Center,
                                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp)
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        // Action Buttons: Peel & Randomize
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Button(
                                onClick = { viewModel.peelPeepo() },
                                modifier = Modifier
                                    .weight(1f)
                                    .height(52.dp),
                                enabled = !uiState.isPeeling,
                                shape = RoundedCornerShape(16.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = currentFlavor.primaryColor
                                )
                            ) {
                                Text(
                                    text = if (uiState.isLidPeeled) "ทานเพิ่ม! 😋" else "แกะฝาเลย! ✨",
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }

                            OutlinedButton(
                                onClick = { viewModel.randomizeFlavor() },
                                modifier = Modifier
                                    .height(52.dp),
                                enabled = !uiState.isPeeling,
                                shape = RoundedCornerShape(16.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Shuffle,
                                    contentDescription = "Randomize",
                                    modifier = Modifier.size(20.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(text = "สุ่มรส", fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }
            }

            // 2. Section Header: Select Flavor
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "เลือกรสชาติปีโป้ 🌈",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "รวม 5 รสยอดนิยม",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            // 3. Flavor Cards List
            items(PeepoFlavor.ALL_FLAVORS, key = { it.id }) { flavor ->
                val count = uiState.flavorPeeledCounts[flavor.id] ?: 0
                PeepoFlavorItemCard(
                    flavor = flavor,
                    isSelected = flavor.id == currentFlavor.id,
                    peeledCount = count,
                    onSelect = { viewModel.selectFlavor(flavor) }
                )
            }
        }
    }

    // Dialog for Statistics & CI/CD status showcase
    if (showStatsDialog) {
        PeepoStatsDialog(
            totalPeeled = uiState.totalPeeled,
            flavorCounts = uiState.flavorPeeledCounts,
            favoriteFlavor = viewModel.getFavoriteFlavor(),
            onReset = { viewModel.resetStats() },
            onDismiss = { showStatsDialog = false }
        )
    }
}

@Preview(showBackground = true)
@Composable
fun PeepoHomeScreenPreview() {
    com.example.mypeepoapp.ui.theme.MyPeepoAppTheme {
        PeepoHomeScreen(viewModel = PeepoViewModel())
    }
}


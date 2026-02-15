package com.example.balldontliesoccer.screens


import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding


import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.balldontliesoccer.R
import com.example.balldontliesoccer.factorys.PlayerViewModelFactory
import com.example.balldontliesoccer.models.Player
import com.example.balldontliesoccer.repositorys.PlayerRepository
import com.example.balldontliesoccer.services.RetrofitInstance
import com.example.balldontliesoccer.states.PlayerState
import com.example.balldontliesoccer.viewmodels.PlayerViewModel

@Composable
fun PlayerScreen(
    modifier: Modifier,
    viewModel: PlayerViewModel = viewModel(
        factory = PlayerViewModelFactory(PlayerRepository(RetrofitInstance.api))
    )
) {

    val state by viewModel.state.observeAsState(PlayerState.Loading)

    when (state) {

        is PlayerState.Loading -> {
            CircularProgressIndicator()
        }

        is PlayerState.Success -> {

            val players = (state as PlayerState.Success).players
            LazyColumn {
                items(players) { player ->
                    PlayerItems(player = player)
                }
            }
        }

        is PlayerState.Error -> {
            Text((state as PlayerState.Error).message ?: "Unknown Error")
        }
    }
}

@Composable
fun PlayerItems(
    player: Player
) {
    Column(
        modifier = Modifier
            .padding(10.dp)
            .fillMaxWidth()
    ) {

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            shape = RoundedCornerShape(10.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color.White
            ),
            elevation = CardDefaults.cardElevation(
                defaultElevation = 10.dp
            )
        ) {

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(500.dp)
                ) {

                    Image(
                        painter = painterResource(id = R.drawable.player),
                        contentDescription = "Player Profile",
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )
                    Column(
                        modifier = Modifier
                            .align(Alignment.BottomStart)
                            .padding(20.dp)
                    ) {

                        Text(
                            text = "#${player.id}",
                            fontSize = 30.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.Red
                        )

                        Text(
                            text = "${player.display_name ?: "-"}",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                        Text(
                            text = "${player.citizenship ?: "-"}",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = "Information Player",
                    fontSize = 30.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(10.dp))
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(10.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color.Black,
                        contentColor = Color.White
                    ),

                    ) {
                    Column(
                        modifier = Modifier
                            .padding(10.dp)
                            .fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = "Full Name: "
                            )
                            Text(" ${player.first_name ?: "-"} ${player.last_name ?: "-"}")
                        }

                        InfoRow("Short Name: ", player.short_name ?: "-")
                        InfoRow("Age: ", player.age.toString() ?: "-")
                        InfoRow("Height: ", player.height ?: "-")
                        InfoRow("Weight: ", player.weight ?: "-")
                        InfoRow("Born: ", player.date_of_birth ?: "-")
                    }

                }

            }
        }

    }
}

@Composable
fun InfoRow(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text("${label}", fontWeight = FontWeight.Medium)
        Text("${value}")
    }
}


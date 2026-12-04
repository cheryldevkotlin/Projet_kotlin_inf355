package com.example.ccinf355.ui.theme
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp





@Composable
fun RendezVousScreen2() {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(horizontal = 20.dp)
    ) {

        Spacer(modifier = Modifier.height(45.dp))

        // TITRE
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(55.dp)
                    .background(VertClair, RoundedCornerShape(15.dp)),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "‹",
                    fontSize = 40.sp,
                    color = Green
                )
            }

            Spacer(modifier = Modifier.width(20.dp))

            Text(
                text = "Détail du RDV",
                fontSize = 25.sp,
                fontWeight = FontWeight.Bold,
                color = Texte
            )
        }

        Spacer(modifier = Modifier.height(35.dp))

        // INFORMATIONS DU CLIENT
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color.White
            ),
            elevation = CardDefaults.cardElevation(2.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {

                Box(
                    modifier = Modifier
                        .size(75.dp)
                        .background(VertClair, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "P",
                        color = Green,
                        fontSize = 25.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                Spacer(modifier = Modifier.width(15.dp))

                Column(
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        text = "Paul M.",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = Texte
                    )

                    Text(
                        text = "0+237 6 00 00 00 00",
                        fontSize = 15.sp,
                        color = Gris
                    )
                }

                Box(
                    modifier = Modifier
                        .background(
                            Color(0xFFFFF1CF),
                            RoundedCornerShape(20.dp)
                        )
                        .padding(horizontal = 13.dp, vertical = 9.dp)
                ) {
                    Text(
                        text = "En attente",
                        color = Color(0xFF986326),
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.sp
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(28.dp))

        // INFORMATIONS DU RENDEZ-VOUS
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color.White
            ),
            elevation = CardDefaults.cardElevation(2.dp)
        ) {

            Column(
                modifier = Modifier.padding(20.dp)
            ) {

                // SERVICE
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Box(
                        modifier = Modifier
                            .size(90.dp)
                            .background(
                                VertClair,
                                RoundedCornerShape(15.dp)
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "💇",
                            fontSize = 43.sp
                        )
                    }

                    Spacer(modifier = Modifier.width(15.dp))

                    Text(
                        text = "Coloration",
                        fontSize = 23.sp,
                        fontWeight = FontWeight.Bold,
                        color = Texte
                    )
                }

                Spacer(modifier = Modifier.height(25.dp))

                // DATE
                InfoRow(
                    label = "Date",
                    value = "Lun 23 nov. 2026"
                )

                Spacer(modifier = Modifier.height(13.dp))

                // HEURE
                InfoRow(
                    label = "Heure",
                    value = "11:15"
                )

                Spacer(modifier = Modifier.height(13.dp))

                // DUREE
                InfoRow(
                    label = "Durée",
                    value = "1 h 30"
                )

                Spacer(modifier = Modifier.height(13.dp))

                // PRIX
                InfoRow(
                    label = "Prix",
                    value = "15 000 FCFA"
                )
            }
        }

        // ESPACE FLEXIBLE
        Spacer(modifier = Modifier.weight(1f))

        // BOUTON CONFIRMER
        Button(
            onClick = {
                // Action de confirmation
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(65.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Green
            ),
            shape = RoundedCornerShape(18.dp)
        ) {
            Text(
                text = "Confirmer le rendez-vous",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(15.dp))

        // BOUTON APPELER
        Button(
            onClick = {
                // Action pour appeler le client
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(65.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = VertClair
            ),
            shape = RoundedCornerShape(18.dp)
        ) {
            Text(
                text = "Appeler le client",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Green
            )
        }

        Spacer(modifier = Modifier.height(15.dp))

        // BOUTON ANNULER
        OutlinedButton(
            onClick = {
                // Action d'annulation
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(65.dp),
            colors = ButtonDefaults.outlinedButtonColors(
                containerColor = Color(0xFFFFF5F5)
            ),
            border = androidx.compose.foundation.BorderStroke(
                1.dp,
                Color(0xFFE6AAAA)
            ),
            shape = RoundedCornerShape(18.dp)
        ) {
            Text(
                text = "✕  Annuler ce rendez-vous",
                fontSize = 17.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFFB84B4B)
            )
        }

        Spacer(modifier = Modifier.height(30.dp))
    }
}

@Composable
fun InfoRow(
    label: String,
    value: String
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = label,
            fontSize = 17.sp,
            color = Gris
        )

        Text(
            text = value,
            fontSize = 17.sp,
            fontWeight = FontWeight.Bold,
            color = Texte
        )
    }
}
@Preview(showSystemUi = true, showBackground = true)
@Composable
fun visuelrendezvous (){
    RendezVousScreen2()
}
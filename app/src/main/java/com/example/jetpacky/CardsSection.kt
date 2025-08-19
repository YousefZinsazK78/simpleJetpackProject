package com.example.jetpacky

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.jetpacky.ui.theme.BlueEnd
import com.example.jetpacky.ui.theme.BlueStart
import com.example.jetpacky.ui.theme.GreenEnd
import com.example.jetpacky.ui.theme.GreenStart
import com.example.jetpacky.ui.theme.OrangeEnd
import com.example.jetpacky.ui.theme.OrangeStart
import com.example.jetpacky.ui.theme.PurpleEnd
import com.example.jetpacky.ui.theme.PurpleStart

val cards = listOf(
    Card(
        cardType = "VISA",
        cardNumber = "3656 5854 5682 1234",
        cardName = "Business",
        balance = 23.132123,
        color = getGradient(PurpleStart, PurpleEnd),
    ),

    Card(
        cardType = "Master Card",
        cardNumber = "3656 5854 5682 1234",
        cardName = "Savings",
        balance = 50.999999999,
        color = getGradient(BlueStart, BlueEnd),
    ),

    Card(
        cardType = "VISA",
        cardNumber = "3656 5854 5682 1234",
        cardName = "School",
        balance = 15.23621255,
        color = getGradient(OrangeStart, OrangeEnd),
    ),

    Card(
        cardType = "Master Card",
        cardNumber = "3656 5854 5682 1234",
        cardName = "Trips",
        balance = 26.57,
        color = getGradient(GreenStart, GreenEnd),
    ),
)

fun getGradient(startColor: Color, endColor: Color): Brush {
    return Brush.horizontalGradient(
        colors = listOf(startColor, endColor)
    )
}


@Preview
@Composable
fun CardsSection(modifier: Modifier = Modifier) {
    LazyRow {
        items(cards.size) { index ->
            CardItem(index)
        }
    }
}

@Composable
fun CardItem(index: Int) {
    val card = cards[index]
    var lastItemPadding = 0.dp
    if (index == cards.size - 1) {
        lastItemPadding = 16.dp
    }

    var image = painterResource(R.drawable.ic_visa)
    if (card.cardType == "Master Card") {
        image = painterResource(R.drawable.ic_mastercard)
    }

    Box(
        modifier = Modifier
            .padding(
                start = 16.dp,
                end = lastItemPadding
            )
    ) {
        Column(
            modifier = Modifier
                .clip(RoundedCornerShape(25.dp))
                .background(card.color)
                .width(270.dp)
                .height(170.dp)
                .clickable {}
                .padding(vertical = 12.dp, horizontal = 16.dp),
            verticalArrangement = Arrangement.SpaceBetween,
        ) {
            Image(
                painter = image,
                contentDescription = "image loaded",
                modifier = Modifier.width(60.dp),
            )

            Spacer(modifier = Modifier.height(15.dp))

            Text(
                text = card.cardName,
                color = Color.White,
                fontSize = 17.sp,
                fontWeight = FontWeight.Bold,
            )

            Text(
                text = "$ ${card.balance}",
                color = Color.White,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
            )

            Text(
                text = card.cardNumber,
                color = Color.White,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
             )
        }
    }
}


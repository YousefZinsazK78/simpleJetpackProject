package com.example.jetpacky

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.ArrowUpward
import androidx.compose.material.icons.rounded.AttachMoney
import androidx.compose.material.icons.rounded.CurrencyYen
import androidx.compose.material.icons.rounded.Euro
import androidx.compose.material.icons.rounded.KeyboardArrowDown
import androidx.compose.material.icons.rounded.KeyboardArrowUp
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.jetpacky.ui.theme.GreenStart

val CurrencyList = listOf(
    CurrencyClass(
        name = "USD",
        buy = 23.23f,
        sell = 23.20f,
        icon = Icons.Rounded.AttachMoney,
    ),
    CurrencyClass(
        name = "EUR",
        buy = 13.23f,
        sell = 12.20f,
        icon = Icons.Rounded.Euro,
    ),
    CurrencyClass(
        name = "YEN",
        buy = 20.23f,
        sell = 20.20f,
        icon = Icons.Rounded.CurrencyYen,
    ),
    CurrencyClass(
        name = "USD",
        buy = 23.23f,
        sell = 23.20f,
        icon = Icons.Rounded.AttachMoney,
    ),
    CurrencyClass(
        name = "EUR",
        buy = 13.23f,
        sell = 12.20f,
        icon = Icons.Rounded.Euro,
    ),
    CurrencyClass(
        name = "YEN",
        buy = 20.23f,
        sell = 20.20f,
        icon = Icons.Rounded.CurrencyYen,
    ),
    CurrencyClass(
        name = "USD",
        buy = 23.23f,
        sell = 23.20f,
        icon = Icons.Rounded.AttachMoney,
    ),
    CurrencyClass(
        name = "EUR",
        buy = 13.23f,
        sell = 12.20f,
        icon = Icons.Rounded.Euro,
    ),
    CurrencyClass(
        name = "YEN",
        buy = 20.23f,
        sell = 20.20f,
        icon = Icons.Rounded.CurrencyYen,
    ),
)


@Preview(showBackground = false)
@Composable
fun CurrenciesSection(modifier: Modifier = Modifier) {
    var isVisible by remember {
        mutableStateOf(false)
    }

    var iconState by remember {
        mutableStateOf(Icons.Rounded.KeyboardArrowUp)
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(top = 32.dp),
        contentAlignment = Alignment.BottomCenter,
    ) {
        Column(
            modifier = Modifier
                .clip(RoundedCornerShape(topStart = 30.dp, topEnd = 30.dp))
                .background(MaterialTheme.colorScheme.inverseOnSurface)
                .animateContentSize()
        ) {
            Row(
                modifier = Modifier
                    .padding(16.dp)
                    .animateContentSize()
                    .fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Box(
                    modifier = Modifier
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.secondary)
                        .clickable {
                            isVisible = !isVisible
                            if (isVisible) iconState = Icons.Rounded.KeyboardArrowUp
                            else iconState = Icons.Rounded.KeyboardArrowDown
                        }) {
                    Icon(
                        modifier = Modifier.size(25.dp),
                        imageVector = iconState,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onSecondary,
                    )
                }

                Spacer(modifier = Modifier.width(20.dp))

                Text(
                    text = "Currencies",
                    fontSize = 20.sp,
                    color = MaterialTheme.colorScheme.onSecondaryContainer,
                    fontWeight = FontWeight.Bold,
                )
            }

            Spacer(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(16.dp)
            )

            if (isVisible) {
                BoxWithConstraints(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 16.dp)
                        .clip(RoundedCornerShape(topStart = 25.dp, topEnd = 25.dp))
                        .background(MaterialTheme.colorScheme.background),
                ) {
                    val boxWithConstraintsScope = this
                    val width = boxWithConstraintsScope.maxWidth / 3

                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp),
                    ) {
                        Spacer(Modifier.height(16.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                modifier = Modifier.width(width),
                                text = "Currency",
                                fontSize = 16.sp,
                                color = MaterialTheme.colorScheme.onBackground,
                                fontWeight = FontWeight.Bold,
                            )
                            Text(
                                text = "Buy",
                                modifier = Modifier.width(width),
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onBackground,
                                textAlign = TextAlign.End,
                            )
                            Text(
                                text = "Sell",
                                modifier = Modifier.width(width),
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onBackground,
                                textAlign = TextAlign.End,
                            )

                        }
                        Spacer(Modifier.height(16.dp))
                        LazyColumn {
                            items(CurrencyList.size) { index ->
                                CurrencyItem(index, width)
                            }
                        }
                    }
                }
            }

        }
    }
}

@Composable
fun CurrencyItem(index: Int, width: Dp) {
    val currency = CurrencyList[index]
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 16.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(
            modifier = Modifier
                .clip(RoundedCornerShape(8.dp))
                .background(GreenStart)
                .padding(4.dp)
        ) {
            Icon(
                modifier = Modifier.size(18.dp),
                imageVector = currency.icon,
                contentDescription = currency.name,
                tint = Color.White,
            )
        }

        Text(
            text = currency.name,
            fontSize = 17.sp,
            fontWeight = FontWeight.Medium,
            color = MaterialTheme.colorScheme.onBackground,
        )


        Text(
            text = "${currency.buy}",
            modifier = Modifier
                .width(width)
                .padding(start = 10.dp),
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onBackground,
            textAlign = TextAlign.End,
        )
        Text(
            text = "${currency.sell}",
            modifier = Modifier
                .width(width)
                .padding(start = 10.dp),
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onBackground,
            textAlign = TextAlign.End,
        )
    }
}
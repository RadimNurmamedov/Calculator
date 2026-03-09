package com.lavalama.calculator

import android.util.Log
import android.view.RoundedCorner
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.lavalama.calculator.ui.theme.CalculatorTheme

@Composable
fun Calculator(
    modifier: Modifier,
    viewModel: ViewModel = viewModel()
) {
    val state = viewModel.state.collectAsState()
    Column(
        modifier = modifier
            .fillMaxHeight(),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(
                    RoundedCornerShape(
                        topStart = 0.dp,
                        topEnd = 0.dp,
                        bottomStart = 40.dp,
                        bottomEnd = 40.dp
                    )
                )
                .background(MaterialTheme.colorScheme.primaryContainer)
                .weight(1f)
                .padding(bottom = 16.dp, end = 40.dp, start = 40.dp),

            verticalArrangement = Arrangement.Bottom,
            horizontalAlignment = Alignment.End,
        ) {

            when(val currentState = state.value){
                CalculatorState.Initial -> { }

                is CalculatorState.Input -> {
                    Box() {
                        Text(
                            fontSize = 36.sp,
                            lineHeight = 36.sp,
                            fontWeight = FontWeight.SemiBold,
                            text = currentState.expression,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                    }
                    Box() {
                        Text(
                            fontSize = 17.sp,
                            lineHeight = 17.sp,
                            text = currentState.result,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.onSecondaryContainer
                        )
                    }
                }

                is CalculatorState.Error -> {
                    Box() {
                        Text(
                            fontSize = 36.sp,
                            lineHeight = 36.sp,
                            fontWeight = FontWeight.SemiBold,
                            text = currentState.expression,
                            color = MaterialTheme.colorScheme.error
                        )
                    }
                    Box() {
                        Text(
                            fontSize = 17.sp,
                            lineHeight = 17.sp,
                            text = "",
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.onSecondaryContainer
                        )
                    }
                }
                is CalculatorState.Success -> {
                    Box() {
                        Text(
                            fontSize = 36.sp,
                            lineHeight = 36.sp,
                            fontWeight = FontWeight.SemiBold,
                            text = currentState.result,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                    }
                    Box() {
                        Text(
                            fontSize = 17.sp,
                            lineHeight = 17.sp,
                            text = "",
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.onSecondaryContainer
                        )
                    }
                }
            }
        }

        Row(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Box(
                modifier = Modifier
                    .weight(1f)
                    .clickable{viewModel.processCommand(CalculatorCommand.Input(Symbol.SQRT))},
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "√",
                    textAlign = TextAlign.Center,
                    fontSize = 30.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onBackground
                )
            }
            Box(
                modifier = Modifier
                    .weight(1f)
                    .clickable{viewModel.processCommand(CalculatorCommand.Input(Symbol.PI))},

                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "π",
                    textAlign = TextAlign.Center,
                    fontSize = 30.sp,
                    color = MaterialTheme.colorScheme.onBackground
                )
            }
            Box(
                modifier = Modifier
                    .weight(1f)
                    .clickable{viewModel.processCommand(CalculatorCommand.Input(Symbol.POWER))},
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "^",
                    textAlign = TextAlign.Center,
                    fontSize = 30.sp,
                    color = MaterialTheme.colorScheme.onBackground
                )
            }
            Box(
                modifier = Modifier
                    .weight(1f)
                    .clickable{viewModel.processCommand(CalculatorCommand.Input(Symbol.FACTORIAL))},
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "!",
                    textAlign = TextAlign.Center,
                    fontSize = 30.sp,
                    color = MaterialTheme.colorScheme.onBackground
                )
            }
        }

        //MyRow(true, listOf("AC", "( )", "%", "÷"))
        Row(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Box(
                modifier = Modifier
                    .clip(CircleShape)
                    .weight(1f)
                    .aspectRatio(1 / 1f)
                    .background(MaterialTheme.colorScheme.secondary)
                    .clickable{viewModel.processCommand(CalculatorCommand.Clear)},

                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "AC",
                    fontSize = 40.sp,
                    color = MaterialTheme.colorScheme.onBackground
                )
            }
            Box(
                modifier = Modifier
                    .clip(CircleShape)
                    .weight(1f)
                    .aspectRatio(1 / 1f)
                    .background(MaterialTheme.colorScheme.tertiary)
                    .clickable{viewModel.processCommand(CalculatorCommand.Input(Symbol.PARENTHESIS))},
                contentAlignment = Alignment.Center

            ) {
                Text(
                    text = "( )",
                    fontSize = 40.sp,
                    color = MaterialTheme.colorScheme.onBackground
                )
            }
            Box(
                modifier = Modifier
                    .clip(CircleShape)
                    .weight(1f)
                    .aspectRatio(1 / 1f)
                    .background(MaterialTheme.colorScheme.tertiary)
                    .clickable{viewModel.processCommand(CalculatorCommand.Input(Symbol.PERCENT))},
                contentAlignment = Alignment.Center

            ) {
                Text(
                    text = "%",
                    fontSize = 40.sp,
                    color = MaterialTheme.colorScheme.onBackground
                )
            }
            Box(
                modifier = Modifier
                    .clip(CircleShape)
                    .weight(1f)
                    .aspectRatio(1 / 1f)
                    .background(MaterialTheme.colorScheme.tertiary)
                    .clickable{viewModel.processCommand(CalculatorCommand.Input(Symbol.DIVIDE))},
                contentAlignment = Alignment.Center

            ) {
                Text(
                    text = "÷",
                    fontSize = 40.sp,
                    color = MaterialTheme.colorScheme.onBackground
                )
            }
        }

//        MyRow(arg = listOf("7", "8", "9", "X"))
        Row(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Box(
                modifier = Modifier
                    .clip(CircleShape)
                    .weight(1f)
                    .aspectRatio(1 / 1f)
                    .background(MaterialTheme.colorScheme.primary)
                    .clickable{viewModel.processCommand(CalculatorCommand.Input(Symbol.DIGIT_7))},
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "7",
                    fontSize = 40.sp,
                    color = MaterialTheme.colorScheme.onBackground
                )
            }
            Box(
                modifier = Modifier
                    .clip(CircleShape)
                    .weight(1f)
                    .aspectRatio(1 / 1f)
                    .background(MaterialTheme.colorScheme.primary)
                    .clickable{viewModel.processCommand(CalculatorCommand.Input(Symbol.DIGIT_8))},

                contentAlignment = Alignment.Center

            ) {
                Text(
                    text = "8",
                    fontSize = 40.sp,
                    color = MaterialTheme.colorScheme.onBackground
                )
            }
            Box(
                modifier = Modifier
                    .clip(CircleShape)
                    .weight(1f)
                    .aspectRatio(1 / 1f)
                    .background(MaterialTheme.colorScheme.primary)
                    .clickable{viewModel.processCommand(CalculatorCommand.Input(Symbol.DIGIT_9))},

                contentAlignment = Alignment.Center

            ) {
                Text(
                    text = "9",
                    fontSize = 40.sp,
                    color = MaterialTheme.colorScheme.onBackground
                )
            }
            Box(
                modifier = Modifier
                    .clip(CircleShape)
                    .weight(1f)
                    .aspectRatio(1 / 1f)
                    .background(MaterialTheme.colorScheme.tertiary)
                    .clickable{viewModel.processCommand(CalculatorCommand.Input(Symbol.MULTIPLY))},

                contentAlignment = Alignment.Center

            ) {
                Text(
                    text = "X",
                    fontSize = 40.sp,
                    color = MaterialTheme.colorScheme.onBackground
                )
            }
        }

//        MyRow(arg = listOf("4", "5", "6", "-"))
        Row(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Box(
                modifier = Modifier
                    .clip(CircleShape)
                    .weight(1f)
                    .aspectRatio(1 / 1f)
                    .background(MaterialTheme.colorScheme.primary)
                    .clickable{viewModel.processCommand(CalculatorCommand.Input(Symbol.DIGIT_4))},
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "4",
                    fontSize = 40.sp,
                    color = MaterialTheme.colorScheme.onBackground
                )
            }
            Box(
                modifier = Modifier
                    .clip(CircleShape)
                    .weight(1f)
                    .aspectRatio(1 / 1f)
                    .background(MaterialTheme.colorScheme.primary)
                    .clickable{viewModel.processCommand(CalculatorCommand.Input(Symbol.DIGIT_5))},

                contentAlignment = Alignment.Center

            ) {
                Text(
                    text = "5",
                    fontSize = 40.sp,
                    color = MaterialTheme.colorScheme.onBackground
                )
            }
            Box(
                modifier = Modifier
                    .clip(CircleShape)
                    .weight(1f)
                    .aspectRatio(1 / 1f)
                    .background(MaterialTheme.colorScheme.primary)
                    .clickable{viewModel.processCommand(CalculatorCommand.Input(Symbol.DIGIT_6))},

                contentAlignment = Alignment.Center

            ) {
                Text(
                    text = "6",
                    fontSize = 40.sp,
                    color = MaterialTheme.colorScheme.onBackground
                )
            }
            Box(
                modifier = Modifier
                    .clip(CircleShape)
                    .weight(1f)
                    .aspectRatio(1 / 1f)
                    .background(MaterialTheme.colorScheme.tertiary)
                    .clickable{viewModel.processCommand(CalculatorCommand.Input(Symbol.SUBTRACT))},

                contentAlignment = Alignment.Center

            ) {
                Text(
                    text = "-",
                    fontSize = 40.sp,
                    color = MaterialTheme.colorScheme.onBackground
                )
            }
        }

//        MyRow(arg = listOf("1", "2", "3", "+"))
        Row(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Box(
                modifier = Modifier
                    .clip(CircleShape)
                    .weight(1f)
                    .aspectRatio(1 / 1f)
                    .background(MaterialTheme.colorScheme.primary)
                    .clickable{viewModel.processCommand(CalculatorCommand.Input(Symbol.DIGIT_1))},
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "1",
                    fontSize = 40.sp,
                    color = MaterialTheme.colorScheme.onBackground
                )
            }
            Box(
                modifier = Modifier
                    .clip(CircleShape)
                    .weight(1f)
                    .aspectRatio(1 / 1f)
                    .background(MaterialTheme.colorScheme.primary)
                    .clickable{viewModel.processCommand(CalculatorCommand.Input(Symbol.DIGIT_2))},

                contentAlignment = Alignment.Center

            ) {
                Text(
                    text = "2",
                    fontSize = 40.sp,
                    color = MaterialTheme.colorScheme.onBackground
                )
            }
            Box(
                modifier = Modifier
                    .clip(CircleShape)
                    .weight(1f)
                    .aspectRatio(1 / 1f)
                    .background(MaterialTheme.colorScheme.primary)
                    .clickable{viewModel.processCommand(CalculatorCommand.Input(Symbol.DIGIT_3))},

                contentAlignment = Alignment.Center

            ) {
                Text(
                    text = "3",
                    fontSize = 40.sp,
                    color = MaterialTheme.colorScheme.onBackground
                )
            }
            Box(
                modifier = Modifier
                    .clip(CircleShape)
                    .weight(1f)
                    .aspectRatio(1 / 1f)
                    .background(MaterialTheme.colorScheme.tertiary)
                    .clickable{viewModel.processCommand(CalculatorCommand.Input(Symbol.ADD))},

                contentAlignment = Alignment.Center

            ) {
                Text(
                    text = "+",
                    fontSize = 40.sp,
                    color = MaterialTheme.colorScheme.onBackground
                )
            }
        }

        Row(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Box(
                modifier = Modifier
                    .clip(CircleShape)
                    .weight(2f)
                    .aspectRatio(2 / 1f)
                    .background(MaterialTheme.colorScheme.primary)
                    .clickable{viewModel.processCommand(CalculatorCommand.Input(Symbol.DIGIT_0))},

                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "0",
                    fontSize = 40.sp,
                    color = MaterialTheme.colorScheme.onBackground
                )
            }
            Box(
                modifier = Modifier
                    .clip(CircleShape)
                    .weight(1f)
                    .aspectRatio(1 / 1f)
                    .background(MaterialTheme.colorScheme.primary)
                    .clickable{viewModel.processCommand(CalculatorCommand.Input(Symbol.DOT))},

                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = ",",
                    fontSize = 40.sp,
                    color = MaterialTheme.colorScheme.onBackground
                )
            }
            Box(
                modifier = Modifier
                    .clip(CircleShape)
                    .weight(1f)
                    .aspectRatio(1 / 1f)
                    .background(MaterialTheme.colorScheme.secondary)
                    .clickable{viewModel.processCommand(CalculatorCommand.Evaluate)},

                contentAlignment = Alignment.Center

            ) {
                Text(
                    text = "=",
                    fontSize = 40.sp,
                    color = MaterialTheme.colorScheme.onBackground
                )
            }
        }
    }
}
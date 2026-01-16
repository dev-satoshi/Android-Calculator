package com.example.calculator.presentation.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.calculator.presentation.ui.components.CalculatorButton
import com.example.calculator.presentation.ui.components.DisplayArea
import com.example.calculator.presentation.viewmodel.CalculatorViewModel

@Composable
fun CalculatorScreen(
    viewModel: CalculatorViewModel
) {
    val state = viewModel.uiState.collectAsState().value

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(bottom = WindowInsets.navigationBars.asPaddingValues().calculateBottomPadding())
    ) {
        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .padding(24.dp),
            contentAlignment = Alignment.BottomEnd
        ) {
            DisplayArea(
                expression = state.expression,
                result = state.result
            )
        }

        data class Btn(val label: String, val bgColor: Color, val onClick: ()->Unit)

        val darkGray = Color(0xFF303030)
        val lightGray = Color(0xFF505050)
        val orange   = Color(0xFFFF9500)

        val rows = listOf(
            listOf(
                Btn("⌫",   lightGray, { viewModel.onDelete() }),
                Btn("AC",  lightGray, { viewModel.onClear() }),
                Btn("%",   lightGray, { viewModel.onInput("%")   }),
                Btn("÷",   orange,    { viewModel.onInput("÷")   }),
            ),
            listOf(
                Btn("7",   darkGray,  { viewModel.onInput("7")   }),
                Btn("8",   darkGray,  { viewModel.onInput("8")   }),
                Btn("9",   darkGray,  { viewModel.onInput("9")   }),
                Btn("×",   orange,    { viewModel.onInput("×")   }),
            ),
            listOf(
                Btn("4",   darkGray,  { viewModel.onInput("4")   }),
                Btn("5",   darkGray,  { viewModel.onInput("5")   }),
                Btn("6",   darkGray,  { viewModel.onInput("6")   }),
                Btn("−",   orange,    { viewModel.onInput("−")   }),
            ),
            listOf(
                Btn("1",   darkGray,  { viewModel.onInput("1")   }),
                Btn("2",   darkGray,  { viewModel.onInput("2")   }),
                Btn("3",   darkGray,  { viewModel.onInput("3")   }),
                Btn("+",   orange,    { viewModel.onInput("+")   }),
            ),
            listOf(
                Btn("±",   darkGray,  { viewModel.onPlusMinus() }),
                Btn("0",   darkGray,  { viewModel.onInput("0")   }),
                Btn(".",   darkGray,  { viewModel.onInput(".")   }),
                Btn("=",   orange,    { viewModel.onEvaluate()   }),
            ),
        )

        rows.forEach { row ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                row.forEach { btn ->
                    CalculatorButton(
                        label = btn.label,
                        backgroundColor = btn.bgColor,
                        onClick = btn.onClick,
                        modifier = Modifier
                            .weight(1f)
                            .aspectRatio(1f)
                    )
                }
            }
            Spacer(modifier = Modifier.height(8.dp))
        }
    }
}


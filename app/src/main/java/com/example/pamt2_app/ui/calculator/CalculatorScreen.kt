@file:OptIn(ExperimentalMaterial3Api::class)

package com.example.pamt2_app.ui.calculator

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun CalculatorScreen(viewModel: CalculatorViewModel) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF1C1C1E))
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        // display area
        DisplayArea(
            text = viewModel.displayText,
            modifier = Modifier.weight(1f)
        )

        // button grid
        CalculatorButtons(
            onNumberClick = { viewModel.onNumberClick(it) },
            onOperationClick = { viewModel.onOperationClick(it) },
            onEqualsClick = { viewModel.onEqualsClick() },
            onClearClick = { viewModel.onClearClick() },
            onDecimalClick = { viewModel.onDecimalClick() }
        )
    }
}

@Composable
fun DisplayArea(
    text: String,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(Color(0xFF2C2C2E))
            .padding(24.dp),
        contentAlignment = Alignment.CenterEnd
    ) {
        Text(
            text = text,
            fontSize = 48.sp,
            fontWeight = FontWeight.Light,
            color = Color.White,
            textAlign = TextAlign.End,
            maxLines = 1
        )
    }
}

@Composable
fun CalculatorButtons(
    onNumberClick: (String) -> Unit,
    onOperationClick: (String) -> Unit,
    onEqualsClick: () -> Unit,
    onClearClick: () -> Unit,
    onDecimalClick: () -> Unit
) {
    val buttonSpacing = 12.dp

    Column(
        verticalArrangement = Arrangement.spacedBy(buttonSpacing)
    ) {

        // row 1
        Row(horizontalArrangement = Arrangement.spacedBy(buttonSpacing)) {
            CalculatorButton("C", onClearClick, Color(0xFFA6A6A6), Color.Black, Modifier.weight(1f))
            CalculatorButton("±", { /* TODO */ }, Color(0xFFA6A6A6), Color.Black, Modifier.weight(1f))
            CalculatorButton("%", { /* TODO */ }, Color(0xFFA6A6A6), Color.Black, Modifier.weight(1f))
            CalculatorButton("÷", { onOperationClick("/") }, Color(0xFFFF9500), Color.White, Modifier.weight(1f))
        }

        // row 2
        Row(horizontalArrangement = Arrangement.spacedBy(buttonSpacing)) {
            CalculatorButton("7", { onNumberClick("7") }, modifier = Modifier.weight(1f))
            CalculatorButton("8", { onNumberClick("8") }, modifier = Modifier.weight(1f))
            CalculatorButton("9", { onNumberClick("9") }, modifier = Modifier.weight(1f))
            CalculatorButton("×", { onOperationClick("*") }, Color(0xFFFF9500), Color.White, Modifier.weight(1f))
        }

        // row 3
        Row(horizontalArrangement = Arrangement.spacedBy(buttonSpacing)) {
            CalculatorButton("4", { onNumberClick("4") }, modifier = Modifier.weight(1f))
            CalculatorButton("5", { onNumberClick("5") }, modifier = Modifier.weight(1f))
            CalculatorButton("6", { onNumberClick("6") }, modifier = Modifier.weight(1f))
            CalculatorButton("-", { onOperationClick("-") }, Color(0xFFFF9500), Color.White, Modifier.weight(1f))
        }

        // row 4
        Row(horizontalArrangement = Arrangement.spacedBy(buttonSpacing)) {
            CalculatorButton("1", { onNumberClick("1") }, modifier = Modifier.weight(1f))
            CalculatorButton("2", { onNumberClick("2") }, modifier = Modifier.weight(1f))
            CalculatorButton("3", { onNumberClick("3") }, modifier = Modifier.weight(1f))
            CalculatorButton("+", { onOperationClick("+") }, Color(0xFFFF9500), Color.White, Modifier.weight(1f))
        }

        // row 5
        Row(horizontalArrangement = Arrangement.spacedBy(buttonSpacing)) {
            CalculatorButton("0", { onNumberClick("0") }, modifier = Modifier.weight(2f))
            CalculatorButton(".", onDecimalClick, modifier = Modifier.weight(1f))
            CalculatorButton("=", onEqualsClick, Color(0xFFFF9500), Color.White, Modifier.weight(1f))
        }
    }
}

@Composable
fun CalculatorButton(
    text: String,
    onClick: () -> Unit,
    backgroundColor: Color = Color(0xFF333333),
    textColor: Color = Color.White,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .aspectRatio(if (text == "0") 2.25f else 1f)
            .clip(CircleShape)
            .background(backgroundColor)
            .clickable { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            fontSize = 32.sp,
            fontWeight = FontWeight.Medium,
            color = textColor
        )
    }
}

@Preview(showBackground = true)
@Composable
fun CalculatorPreview() {
    MaterialTheme {
        CalculatorScreen(viewModel = CalculatorViewModel())
    }
}

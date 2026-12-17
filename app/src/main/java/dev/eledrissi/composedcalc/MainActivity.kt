package dev.eledrissi.composedcalc

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import dev.eledrissi.composedcalc.ui.theme.ComposedCalcTheme
import net.objecthunter.exp4j.ExpressionBuilder

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent{
            App()
        }
    }
}

@Composable
@Preview(showBackground = true)
fun App() {
    var display by remember { mutableStateOf("0") }
    var expression by remember { mutableStateOf("0") }

    ComposedCalcTheme {
        Scaffold(
            topBar = {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .statusBarsPadding()
                        .padding(all = 14.dp)) {
                    Text(
                        text = "Calculator",
                        fontWeight = FontWeight.Bold,
                        fontSize = 32.sp,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            },
            modifier = Modifier.fillMaxSize(),
        ) { innerPadding ->
            Column(
                modifier = Modifier
                    .padding(innerPadding)
                    .fillMaxSize()
                    .padding(12.dp),
                verticalArrangement = Arrangement.Bottom,
            ) {
                Column (
                    modifier = Modifier.padding(horizontal = 4.dp, vertical = 12.dp)
                ) {
                    DisplayText(expression)
                    DisplayText(display)
                }

                KeyboardLayout { selected ->
                    when (selected) {
                        "C" -> {
                            if (expression.length == 1)
                                expression = "0"
                            else
                                expression = expression.dropLast(1)
                        }
                        "AC" -> {
                            expression = "0"
                            display = "0"
                        }
                        in "0123456789+-×÷%" -> {
                            display = "0"
                            if ((expression == "0" || expression == "-")&& selected in "+×÷%")
                                return@KeyboardLayout
                            val operators = "+-×÷%"
                            if (selected in operators && expression.last() in operators) {
                                expression = expression.dropLast(1) + selected
                            } else {
                                expression = if (expression == "0") selected  else expression + selected
                            }
                        }
                        "."  -> {
                            val lastNumber = expression.split('+', '-', '×', '÷', '%').last()
                            if(!lastNumber.contains('.'))
                                expression += selected
                        }

                        "=" -> {
                            try {
                                val cleanExpr = expression
                                    .replace("×", "*")
                                    .replace("÷", "/")
                                val result = ExpressionBuilder(cleanExpr).build().evaluate()
                                display = if (result % 1.0 == 0.0 && result in Long.MIN_VALUE.toDouble()..Long.MIN_VALUE.toDouble()) {
                                    result.toLong().toString()
                                } else {
                                    result.toString()
                                }
                            } catch (e: Exception) {
                                display = "Error"
                            }
                        }

                    }
                }
            }
    }
    }
}

@Composable
fun KeyboardLayout(onKeyClick: (String) -> Unit) {

    val buttons = listOf(
        listOf("C", "AC", "%", "÷"),
        listOf("7", "8", "9", "×"),
        listOf("4", "5", "6", "-"),
        listOf("1", "2", "3", "+"),
        listOf("0", ".", "=")
    )
    Column (
        verticalArrangement = Arrangement.spacedBy(8.dp, alignment = Alignment.Bottom),
    ) {
        for (row in buttons)
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                for (n in row)
                    if (n.isEmpty())
                        continue
                else
                    FilledTonalButton(
                        modifier = Modifier
                            .weight(if (n == "=") 2f else 1f)
                            .height(64.dp),
                        onClick = {
                            onKeyClick(n)
                        },
                        shape = CircleShape
                    ) {
                        Text(
                            text = n ,
                            fontSize = 20.sp
                        )
                    }
            }
    }
}


@Composable
fun DisplayText(text: String) {
    val scrollState = rememberScrollState()
    LaunchedEffect(text) {
        scrollState.animateScrollTo(scrollState.maxValue)
    }
    Row(
        modifier = Modifier.fillMaxWidth().horizontalScroll(scrollState),
        horizontalArrangement = Arrangement.End
    ) {
        Text(
            text = text,
            fontSize = 72.sp
        )
    }
}
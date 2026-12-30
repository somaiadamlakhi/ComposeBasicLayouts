package com.blueray.rowsandcolumns

import android.os.Bundle
import android.os.PersistableBundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.testTagsAsResourceId
import androidx.compose.ui.unit.IntOffset
import com.blueray.rowsandcolumns.measurements.custom_layout.LazyMindMap
import com.blueray.rowsandcolumns.measurements.custom_layout.MindMapItem
import com.blueray.rowsandcolumns.performance.ImageLoading
import com.blueray.rowsandcolumns.performance.LazyListPerformance
import com.blueray.rowsandcolumns.performance.MyScreen
import com.blueray.rowsandcolumns.side_effect.DisposableEffectDemo
import com.blueray.rowsandcolumns.side_effect.LaunchedEffectDemo
import com.blueray.rowsandcolumns.side_effect.NoEffectSnackbarList
import com.blueray.rowsandcolumns.ui.theme.RowsAndColumnsTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
//            RowsAndColumnsTheme {
//                val dummyItems = remember { List(100) { "Item #$it" } }
//                NoEffectSnackbarList(items = dummyItems)
//                ImageLoading()
////                MyScreen()
//                LazyListPerformance()
//            }
            RowsAndColumnsTheme {
                Scaffold(
                    modifier = Modifier
                        .fillMaxSize()
                        .semantics {
                            testTagsAsResourceId = true
                        },
                ) { innerPadding ->
                    LazyListPerformance(
                        Modifier
                            .fillMaxSize()
                            .padding(innerPadding)
                    )

                }
            }
//
//                    var toggle by remember {
//                        mutableStateOf(false)
//                    }
//                    if (!toggle)
//                        DisposableEffectDemo(modifier = Modifier.padding(innerPadding))
//
//                    Button(
//                        modifier = Modifier
//                            .padding(innerPadding)
//                            .fillMaxSize()
//                            .wrapContentSize(),
//                        onClick = { toggle = !toggle }
//                    ) { Text("Toggle") }
//                }
//            }
        }
    }
}

//override fun onCreate(savedInstanceState: Bundle?) {
//    super.onCreate(savedInstanceState)
//    enableEdgeToEdge()
//    setContent {
//        RowsAndColumnsTheme {
//            Scaffold(
//                modifier = Modifier.fillMaxSize(),
//            ) { innerPadding ->
//
//                LaunchedEffectDemo(modifier = Modifier.padding(innerPadding))
//            }
//        }
//    }
//}
//    override fun onCreate(savedInstanceState: Bundle?) {
//        super.onCreate(savedInstanceState)
//        enableEdgeToEdge()
//        setContent {
//            RowsAndColumnsTheme() {
//                Scaffold(
//                    modifier = Modifier.fillMaxSize(),
//                ) { innerPadding ->
//                    val mindMapItems = remember {
//                        listOf(
//                            MindMapItem(
//                                title = "Hello world 1",
//                                percentageOffset = Offset(
//                                    x = 0f,
//                                    y = 0f
//                                )
//                            ),
//                            MindMapItem(
//                                title = "Hello world 2",
//                                percentageOffset = Offset(
//                                    x = 1f,
//                                    y = 0f
//                                )
//                            ),
//                            MindMapItem(
//                                title = "Hello world 3",
//                                percentageOffset = Offset(
//                                    x = 0.3f,
//                                    y = -0.5f
//                                )
//                            ),
//                            MindMapItem(
//                                title = "Hello world 4",
//                                percentageOffset = Offset(
//                                    x = -0.2f,
//                                    y = 1.5f
//                                )
//                            ),
//                        )
//                    }
//
//                    var mindMapOffset by remember {
//                        mutableStateOf(IntOffset.Zero)
//                    }
//                    LazyMindMap(
//                        items = mindMapItems,
//                        mindMapOffset = mindMapOffset,
//                        onDrag = { delta ->
//                            mindMapOffset += delta
//                        },
//                        modifier = Modifier
//                            .fillMaxSize()
//                            .padding(innerPadding)
//                    )
//                }
//            }
//        }
//    }
//}


//override fun onCreate(savedInstanceState: Bundle?) {
//    super.onCreate(savedInstanceState)
//    enableEdgeToEdge()
//    setContent {
//        RowsAndColumnsTheme() {
//            Scaffold(
//                modifier = Modifier.fillMaxSize(),
//            ) { innerPadding ->
//                var page by remember {
//                    mutableIntStateOf(0)
//                }
//                Column(
//                    modifier = Modifier
//                        .padding(innerPadding)
//                ) {
//                    SubcomposePagedRow(
//                        page = page,
//                        modifier = Modifier
//                            .background(Color.Red)
//                    ) {
//                        (1..1000).forEach {
//                            Box(
//                                modifier = Modifier
//                                    .height(100.dp)
//                                    .width(Random.nextInt(300).dp)
//                                    .background(Color(Random.nextInt()))
//                            )
//                        }
//                    }
//                    Button(onClick = {
//                        page++
//                    }) {
//                        Text("Go to next page")
//                    }
//                }
//            }
//        }
//    }
//}
//




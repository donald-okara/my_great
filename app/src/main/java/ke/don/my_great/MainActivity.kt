package ke.don.my_great

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import ke.don.my_great.ui.theme.MyGreatTheme
import ke.don.mylibrary.Player
import ke.don.mylibrary.PlayerItem
import ke.don.mylibrary.tdeMafia

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyGreatTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    LineUp(
                        modifier = Modifier.padding(innerPadding),
                    )
                }
            }
        }
    }
}

@Composable
fun LineUp(
    modifier: Modifier = Modifier,
    lineUp: List<Player> = tdeMafia
){
    val state = rememberPagerState { lineUp.size }
    HorizontalPager(
        state = state,
        modifier = modifier.fillMaxSize()
    ) { page ->
        PlayerItem(player = lineUp[page])
    }
}

@Preview
@Composable
fun LineupPreview(){
    Surface { 
        LineUp()
    }
}
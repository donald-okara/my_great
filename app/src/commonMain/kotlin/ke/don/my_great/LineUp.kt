package ke.don.my_great

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import ke.don.mylibrary.Player
import ke.don.mylibrary.PlayerItem
import ke.don.mylibrary.tdeMafia
import org.jetbrains.compose.ui.tooling.preview.Preview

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
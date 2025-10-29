package ke.don.my_great

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import ke.don.my_great.theme.MyGreatTheme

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


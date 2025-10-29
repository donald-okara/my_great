package ke.don.my_great

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "My Great",
    ) {
        LineUp()
    }
}
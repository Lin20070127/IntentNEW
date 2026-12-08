package tw.edu.pu.csim.s1140330.intent

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import tw.edu.pu.csim.s1140330.intent.ui.theme.IntentTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            IntentTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    MainScreen(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun MainScreen(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    Column(modifier = modifier){
        Text(text = "這是第一個 Activity 畫面！")
        Button(
            onClick = {
                val intent = Intent(context, DetailActivity::class.java)
                context.startActivity(intent)
            }) {
            Text("開啟 DetailActivity")
        }
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = {
// 使用 apply 區塊，明確示範 action 與 data 屬性的設定
            val intent = Intent().apply {
// 設定 Action (動作：檢視/開啟)
                action = Intent.ACTION_VIEW
// 設定 Data (資料：網址 URI)
                data = Uri.parse("https://www.pu.edu.tw")
            }
            context.startActivity(intent)
        }) {
            Text("開啟 靜宜大學 首頁")
        }
        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = {

            val intent = Intent().apply {

                action = Settings.ACTION_APPLICATION_DETAILS_SETTINGS

                data = Uri.fromParts(

                    "package",

                    context.packageName,

                    null

                )

            }

            context.startActivity(intent)

        }) {

            Text("開啟本 App 設定頁")

        }
    }
}


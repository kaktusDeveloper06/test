package info.hesammontazeri.myapplication1

//noinspection SuspiciousImport
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import info.hesammontazeri.myapplication1.ui.theme.MyApplication1Theme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MyApplication1Theme {
                Column(
                    Modifier
                        .fillMaxSize()
                        .background(Color(0xFFFCF3EC))
                ) {
                    sampleItem()
                }
            }

        }
    }



    @Composable
    fun sampleItem(){
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp)
                .clip(RoundedCornerShape(10.dp))
                .background(Color.White)
        ) {
            Column(
                Modifier.weight(0.6f)
            ) {
                Text(
                    text = "ست سویشرت و شلوار مردانه مدل خفن جگوار مناسب",
                    fontSize = 14.sp,
                    color = Color.Black,
                    modifier = Modifier.padding(top = 10.dp),
                    style = TextStyle(
                        textDirection = TextDirection.Rtl
                    )
                )

                Spacer(Modifier.height(25.dp))

                Text(
                    text = "1/500/000",
                    fontSize = 14.sp,
                    color = Color.Black,
                    modifier = Modifier.padding(start = 10.dp)

                )

                Box(
                    modifier = Modifier
                        .size(100.dp)
                        .padding(10.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(Color(0xFFEBEBEB)),
                    contentAlignment = Alignment.Center
                ){
                    Image(
                        painter =  painterResource(R.drawable.pic1),
                        contentDescription = "",
                        modifier = Modifier.size(width = 70.dp, height = 100.dp )
                    )
                }


            }
        }
    }
}
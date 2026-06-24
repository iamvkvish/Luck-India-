package com.example

import android.annotation.SuppressLint
import android.os.Bundle
import android.view.ViewGroup
import android.webkit.WebChromeClient
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.DateRange
import /* */ androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import com.example.ui.theme.DividerColor
import com.example.ui.theme.HighlightEnd
import com.example.ui.theme.MyApplicationTheme
import com.example.ui.theme.PrimaryYellow
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.SurfaceDark
import com.example.ui.theme.SurfaceVariantDark
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary

class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()
    setContent {
      MyApplicationTheme {
        MainScreen()
      }
    }
  }
}

@Composable
fun MainScreen() {
  var selectedTab by remember { mutableStateOf(0) }
  val tabs = listOf("TODAY", "MONTHLY", "ARCHIVE")

  Scaffold(
    modifier = Modifier.fillMaxSize(),
    containerColor = MaterialTheme.colorScheme.background,
    bottomBar = { BottomNavigationBar() }
  ) { innerPadding ->
    Column(
      modifier = Modifier
        .fillMaxSize()
        .padding(innerPadding)
    ) {
      Header()
      TabsRow(tabs, selectedTab) { selectedTab = it }
      
      Box(modifier = Modifier.weight(1f)) {
        when (selectedTab) {
          0 -> TodayGrid()
          1 -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { Text("Monthly View", color = TextMuted) }
          2 -> LuckIndiaWebView(modifier = Modifier.fillMaxSize())
        }
      }
    }
  }
}

@Composable
fun Header() {
  Column(
    modifier = Modifier
      .fillMaxWidth()
      .padding(start = 24.dp, end = 24.dp, top = 24.dp, bottom = 16.dp),
    verticalArrangement = Arrangement.spacedBy(8.dp)
  ) {
    Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.SpaceBetween,
      verticalAlignment = Alignment.CenterVertically
    ) {
      Text(
        text = "LUCK ",
        color = TextPrimary,
        fontSize = 24.sp,
        fontWeight = FontWeight.Bold,
        letterSpacing = 1.sp
      )
      Text(
        text = "INDIA",
        color = PrimaryYellow,
        fontSize = 24.sp,
        fontWeight = FontWeight.Bold,
        letterSpacing = 1.sp,
        modifier = Modifier.weight(1f).padding(start = 4.dp)
      )
      
      Box(
        modifier = Modifier
          .size(40.dp)
          .clip(CircleShape)
          .background(SurfaceVariantDark)
          .clickable { },
        contentAlignment = Alignment.Center
      ) {
        Icon(Icons.Default.Search, contentDescription = "Search", tint = TextPrimary)
      }
    }
    Text(
      text = "RESULT CHART • OCT 26, 2023",
      color = TextSecondary,
      fontSize = 12.sp,
      fontWeight = FontWeight.Medium,
      letterSpacing = 2.sp
    )
  }
}

@Composable
fun TabsRow(tabs: List<String>, selectedTab: Int, onTabSelected: (Int) -> Unit) {
  Row(
    modifier = Modifier
      .fillMaxWidth()
      .border(width = 1.dp, color = DividerColor, shape = RoundedCornerShape(0.dp))
  ) {
    tabs.forEachIndexed { index, title ->
      val isSelected = index == selectedTab
      Box(
        modifier = Modifier
          .weight(1f)
          .clickable { onTabSelected(index) }
          .padding(vertical = 12.dp),
        contentAlignment = Alignment.Center
      ) {
        Text(
          text = title,
          color = if (isSelected) PrimaryYellow else TextMuted,
          fontSize = 14.sp,
          fontWeight = FontWeight.SemiBold
        )
      }
    }
  }
}

data class ResultTile(val time: String, val verified: Boolean, val title: String, val number: String, val active: Boolean)

@Composable
fun TodayGrid() {
  val tiles = listOf(
    ResultTile("08:30 AM", true, "DESAWAR", "74", true),
    ResultTile("11:15 AM", false, "FARIDABAD", "02", false),
    ResultTile("02:45 PM", true, "GALI", "89", true),
    ResultTile("05:30 PM", false, "GHAZIABAD", "16", false)
  )

  Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
    LazyVerticalGrid(
      columns = GridCells.Fixed(2),
      horizontalArrangement = Arrangement.spacedBy(12.dp),
      verticalArrangement = Arrangement.spacedBy(12.dp),
      modifier = Modifier.weight(1f)
    ) {
      items(tiles) { tile ->
        TileItem(tile)
      }
      item(span = { androidx.compose.foundation.lazy.grid.GridItemSpan(2) }) {
        GoldenTicket()
      }
    }
  }
}

@Composable
fun TileItem(tile: ResultTile) {
  Column(
    modifier = Modifier
      .clip(RoundedCornerShape(16.dp))
      .background(SurfaceDark)
      .border(1.dp, DividerColor, RoundedCornerShape(16.dp))
      .padding(16.dp)
  ) {
    Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.SpaceBetween,
      verticalAlignment = Alignment.CenterVertically
    ) {
      Text(text = tile.time, color = TextMuted, fontSize = 10.sp, fontWeight = FontWeight.Bold)
      Icon(
        imageVector = if (tile.verified) Icons.Default.CheckCircle else Icons.Default.DateRange,
        contentDescription = null,
        tint = if (tile.verified) SuccessGreen else TextMuted,
        modifier = Modifier.size(14.dp)
      )
    }
    Spacer(modifier = Modifier.height(8.dp))
    Text(text = tile.title, color = TextSecondary, fontSize = 14.sp, fontWeight = FontWeight.Medium)
    Text(text = tile.number, color = TextPrimary, fontSize = 36.sp, fontWeight = FontWeight.Black)
    Spacer(modifier = Modifier.height(8.dp))
    Box(
      modifier = Modifier
        .height(4.dp)
        .width(32.dp)
        .clip(CircleShape)
        .background(if (tile.active) PrimaryYellow else TextMuted)
    )
  }
}

@Composable
fun GoldenTicket() {
  Row(
    modifier = Modifier
      .fillMaxWidth()
      .clip(RoundedCornerShape(16.dp))
      .background(Brush.linearGradient(listOf(SurfaceVariantDark, HighlightEnd)))
      .border(1.dp, DividerColor, RoundedCornerShape(16.dp))
      .padding(20.dp),
    horizontalArrangement = Arrangement.SpaceBetween,
    verticalAlignment = Alignment.CenterVertically
  ) {
    Column {
      Text("GOLDEN TICKET RESULT", color = PrimaryYellow, fontSize = 12.sp, fontWeight = FontWeight.Bold)
      Text("Special Draw #429", color = TextPrimary, fontSize = 18.sp, fontWeight = FontWeight.SemiBold, modifier = Modifier.padding(top = 4.dp))
      Text("Winning Pot: ₹1,50,000", color = TextSecondary, fontSize = 12.sp, modifier = Modifier.padding(top = 4.dp))
    }
    Box(
      modifier = Modifier
        .size(56.dp)
        .clip(CircleShape)
        .background(PrimaryYellow),
      contentAlignment = Alignment.Center
    ) {
      Text("55", color = Color.Black, fontSize = 24.sp, fontWeight = FontWeight.Black)
    }
  }
}

@Composable
fun BottomNavigationBar() {
  Row(
    modifier = Modifier
      .fillMaxWidth()
      .height(80.dp)
      .background(SurfaceDark)
      .border(width = 1.dp, color = DividerColor, shape = RoundedCornerShape(0.dp))
      .padding(horizontal = 16.dp),
    horizontalArrangement = Arrangement.SpaceAround,
    verticalAlignment = Alignment.CenterVertically
  ) {
    BottomNavItem("Home", Icons.Default.Home, false)
    BottomNavItem("Results", Icons.Default.Info, true)
    BottomNavItem("Wallet", Icons.Default.ShoppingCart, false)
    BottomNavItem("Profile", Icons.Default.Person, false)
  }
}

@Composable
fun BottomNavItem(label: String, icon: androidx.compose.ui.graphics.vector.ImageVector, isSelected: Boolean) {
  Column(
    horizontalAlignment = Alignment.CenterHorizontally,
    modifier = Modifier
      .clip(RoundedCornerShape(24.dp))
      .background(if (isSelected) PrimaryYellow.copy(alpha = 0.1f) else Color.Transparent)
      .padding(horizontal = 16.dp, vertical = 8.dp)
  ) {
    Icon(icon, contentDescription = label, tint = if (isSelected) PrimaryYellow else TextMuted)
    Text(text = label, color = if (isSelected) PrimaryYellow else TextMuted, fontSize = 10.sp, fontWeight = FontWeight.Medium, modifier = Modifier.padding(top = 4.dp))
  }
}

@SuppressLint("SetJavaScriptEnabled")
@Composable
fun LuckIndiaWebView(modifier: Modifier = Modifier) {
  var backEnabled by remember { mutableStateOf(false) }
  var webView: WebView? by remember { mutableStateOf(null) }

  BackHandler(enabled = backEnabled) {
    webView?.goBack()
  }

  AndroidView(
    modifier = modifier,
    factory = { context ->
      WebView(context).apply {
        layoutParams = ViewGroup.LayoutParams(
          ViewGroup.LayoutParams.MATCH_PARENT,
          ViewGroup.LayoutParams.MATCH_PARENT
        )
        settings.javaScriptEnabled = true
        settings.domStorageEnabled = true
        settings.useWideViewPort = true
        settings.loadWithOverviewMode = true

        webViewClient = object : WebViewClient() {
          override fun doUpdateVisitedHistory(view: WebView?, url: String?, isReload: Boolean) {
            backEnabled = view?.canGoBack() == true
            super.doUpdateVisitedHistory(view, url, isReload)
          }
        }
        webChromeClient = WebChromeClient()

        loadUrl("https://www.luckindia.in/QuizGame/ResultChart.aspx")
        webView = this
      }
    },
    update = {
      webView = it
    }
  )
}

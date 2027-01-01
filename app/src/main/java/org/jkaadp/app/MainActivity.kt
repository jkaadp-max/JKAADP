package org.jkaadp.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Forest = Color(0xFF174B35)
private val ForestLight = Color(0xFF286448)
private val Cream = Color(0xFFF5F1E7)
private val Gold = Color(0xFFC7A45B)
private val Ink = Color(0xFF243329)

class MainActivity : ComponentActivity() {
 override fun onCreate(savedInstanceState: Bundle?) { super.onCreate(savedInstanceState); setContent { JkaadpApp() } }
}

@Composable fun JkaadpApp() {
 var page by remember { mutableStateOf("Home") }
 val pages = listOf("Home", "About", "Updates", "Organisation", "Contact")
 BackHandler(enabled = page != "Home") { page = "Home" }
 MaterialTheme(colorScheme = lightColorScheme(primary=Forest, secondary=Gold, background=Cream, surface=Color.White, onPrimary=Color.White, onBackground=Ink)) {
  Scaffold(containerColor=Cream, bottomBar={ NavigationBar(containerColor=Color.White) {
   pages.forEach { item -> NavigationBarItem(selected=page==item, onClick={page=item}, icon={Text(when(item){"Home"->"⌂";"About"->"ⓘ";"Updates"->"▤";"Organisation"->"♧";else->"✉"},fontSize=19.sp)}, label={Text(item,fontSize=10.sp)}, colors=NavigationBarItemDefaults.colors(selectedIconColor=Forest,selectedTextColor=Forest,indicatorColor=Cream)) }
  }}) { pad -> when(page) {
   "Home" -> HomeScreen(pad) { page=it }
   "About" -> InfoScreen(pad,"About JKAADP","Jammu Kashmir All Alliance Democratic Party","This section is for verified background, registration details and public contact information. Add approved official text before publishing.")
   "Updates" -> InfoScreen(pad,"News & Updates","Public announcements","No announcements have been added yet. Verified updates can be published here with a date and source.")
   "Organisation" -> InfoScreen(pad,"Organisation","Public directory","Official office-bearer names, roles and office contact details can be listed here once verified and approved for publication.")
   else -> InfoScreen(pad,"Contact","Get in touch","Official contact details have not been supplied yet. Add a verified office address, phone number and email before distributing the app.")
  }}
 }
}

@Composable fun Header() {
 Column(Modifier.fillMaxWidth().background(Forest).padding(horizontal=22.dp,vertical=24.dp)) {
  Text("JKAADP",color=Gold,fontSize=13.sp,fontWeight=FontWeight.Bold,letterSpacing=3.sp)
  Spacer(Modifier.height(6.dp)); Text("Jammu Kashmir All Alliance\\nDemocratic Party",color=Color.White,fontSize=23.sp,fontWeight=FontWeight.Bold,lineHeight=29.sp)
  Spacer(Modifier.height(8.dp)); Text("Official information and public updates",color=Color(0xFFE2E9E2),fontSize=13.sp)
 }
}

@Composable fun HomeScreen(padding: PaddingValues,onNavigate:(String)->Unit) {
 LazyColumn(Modifier.fillMaxSize().padding(padding)) {
  item { Header() }
  item { Column(Modifier.padding(18.dp)) {
   Text("Welcome",color=Forest,fontSize=22.sp,fontWeight=FontWeight.Bold)
   Text("Explore party information, public notices and organisation details.",color=Ink.copy(alpha=.75f),fontSize=14.sp)
   Spacer(Modifier.height(18.dp)); Text("EXPLORE",color=ForestLight,fontSize=11.sp,fontWeight=FontWeight.Bold,letterSpacing=2.sp); Spacer(Modifier.height(10.dp))
   listOf(Triple("About JKAADP","Background and verified party information","About"),Triple("News & Updates","Public announcements and notices","Updates"),Triple("Organisation","Official public directory","Organisation"),Triple("Contact","Official ways to get in touch","Contact")).forEach { (title,sub,target) ->
    Card(Modifier.fillMaxWidth().padding(bottom=11.dp).clickable { onNavigate(target) },colors=CardDefaults.cardColors(containerColor=Color.White),shape=RoundedCornerShape(16.dp),elevation=CardDefaults.cardElevation(1.dp)) {
     Row(Modifier.fillMaxWidth().padding(17.dp),verticalAlignment=Alignment.CenterVertically) {
      Box(Modifier.size(42.dp).background(Cream,RoundedCornerShape(12.dp)),contentAlignment=Alignment.Center){Text(when(target){"About"->"ⓘ";"Updates"->"▤";"Organisation"->"♧";else->"✉"},color=Forest,fontSize=21.sp)}
      Spacer(Modifier.width(14.dp)); Column(Modifier.weight(1f)){Text(title,color=Forest,fontWeight=FontWeight.Bold,fontSize=16.sp);Text(sub,color=Ink.copy(alpha=.65f),fontSize=12.sp)}; Text("›",color=Gold,fontSize=28.sp)
     }
    }
   }
   Card(colors=CardDefaults.cardColors(containerColor=Forest),shape=RoundedCornerShape(16.dp)){Column(Modifier.padding(18.dp)){Text("PUBLIC INFORMATION",color=Gold,fontSize=10.sp,fontWeight=FontWeight.Bold,letterSpacing=2.sp);Spacer(Modifier.height(6.dp));Text("Information in this app should be checked against official party sources.",color=Color.White,fontSize=14.sp)}}
   Spacer(Modifier.height(20.dp)); Text("© JKAADP",color=ForestLight,fontSize=11.sp)
  }}
 }
}

@Composable fun InfoScreen(padding:PaddingValues,title:String,heading:String,body:String) {
 LazyColumn(Modifier.fillMaxSize().padding(padding)){item{Header()};item{Column(Modifier.padding(20.dp)){Text(title.uppercase(),color=ForestLight,fontSize=11.sp,fontWeight=FontWeight.Bold,letterSpacing=2.sp);Spacer(Modifier.height(12.dp));Text(heading,color=Forest,fontSize=24.sp,fontWeight=FontWeight.Bold);Spacer(Modifier.height(12.dp));Card(colors=CardDefaults.cardColors(containerColor=Color.White),shape=RoundedCornerShape(16.dp)){Text(body,Modifier.padding(18.dp),color=Ink,fontSize=15.sp,lineHeight=23.sp)};Spacer(Modifier.height(16.dp));Text("Content awaiting verified official details.",color=ForestLight,fontSize=12.sp)}}}
}

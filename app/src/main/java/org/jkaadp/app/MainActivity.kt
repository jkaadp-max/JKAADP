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
 val pages = listOf("Home", "About", "Updates", "Organisation", "Registration", "Contact")
 BackHandler(enabled = page != "Home") { page = "Home" }
 MaterialTheme(colorScheme = lightColorScheme(primary=Forest, secondary=Gold, background=Cream, surface=Color.White, onPrimary=Color.White, onBackground=Ink)) {
  Scaffold(containerColor=Cream, bottomBar={ NavigationBar(containerColor=Color.White) {
   pages.forEach { item -> NavigationBarItem(selected=page==item, onClick={page=item}, icon={Text(when(item){"Home"->"⌂";"About"->"ⓘ";"Updates"->"▤";"Organisation"->"♧";"Registration"->"▣";else->"✉"},fontSize=19.sp)}, label={Text(item,fontSize=10.sp)}, colors=NavigationBarItemDefaults.colors(selectedIconColor=Forest,selectedTextColor=Forest,indicatorColor=Cream)) }
  }}) { pad -> when(page) {
   "Home" -> HomeScreen(pad) { page=it }
   "About" -> InfoScreen(pad,"About JKAADP","Jammu Kashmir All Alliance Democratic Party","This section is for verified background, registration details and public contact information. Add approved official text before publishing.")
   "Updates" -> InfoScreen(pad,"News & Updates","Public announcements","No announcements have been added yet. Verified updates can be published here with a date and source.")
   "Organisation" -> InfoScreen(pad,"Organisation","Public directory","Official office-bearer names, roles and office contact details can be listed here once verified and approved for publication.")
   "Registration" -> RegistrationScreen(pad)
   else -> ContactForm(pad)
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
   listOf(Triple("About JKAADP","Background and verified party information","About"),Triple("News & Updates","Public announcements and notices","Updates"),Triple("Organisation","Official public directory","Organisation"),Triple("Party Registration","Certificate and official registration details","Registration"),Triple("Contact","Official ways to get in touch","Contact")).forEach { (title,sub,target) ->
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



@Composable fun RegistrationScreen(padding: PaddingValues) {
 LazyColumn(Modifier.fillMaxSize().padding(padding)) {
  item { Header() }
  item { Column(Modifier.padding(20.dp)) {
   Text("OFFICIAL RECORDS",color=ForestLight,fontSize=11.sp,fontWeight=FontWeight.Bold,letterSpacing=2.sp)
   Spacer(Modifier.height(8.dp))
   Text("Party Registration",color=Forest,fontSize=25.sp,fontWeight=FontWeight.Bold)
   Spacer(Modifier.height(8.dp))
   Text("Official registration information and certificate for public reference.",color=Ink,fontSize=14.sp,lineHeight=21.sp)
   Spacer(Modifier.height(16.dp))
   Card(colors=CardDefaults.cardColors(containerColor=Color.White),shape=RoundedCornerShape(16.dp)) {
    Column(Modifier.padding(18.dp)) {
     Text("REGISTRATION DETAILS",color=Forest,fontSize=13.sp,fontWeight=FontWeight.Bold)
     Spacer(Modifier.height(12.dp))
     RegistrationRow("Organisation name","Jammu Kashmir All Alliance Democratic Party")
     RegistrationRow("Registration authority","To be added from official certificate")
     RegistrationRow("Registration number","Not yet provided")
     RegistrationRow("Registration date","Not yet provided")
     RegistrationRow("Current status","Awaiting verified official details")
    }
   }
   Spacer(Modifier.height(14.dp))
   Card(colors=CardDefaults.cardColors(containerColor=Forest),shape=RoundedCornerShape(16.dp)) {
    Column(Modifier.padding(18.dp)) {
     Text("REGISTRATION CERTIFICATE",color=Gold,fontSize=11.sp,fontWeight=FontWeight.Bold,letterSpacing=1.sp)
     Spacer(Modifier.height(8.dp))
     Text("No certificate has been added yet.",color=Color.White,fontSize=15.sp,fontWeight=FontWeight.SemiBold)
     Spacer(Modifier.height(6.dp))
     Text("The official certificate image or PDF can be displayed here after it is verified and approved for public display.",color=Color.White.copy(alpha=.85f),fontSize=13.sp,lineHeight=19.sp)
    }
   }
   Spacer(Modifier.height(12.dp))
   Text("This page does not claim that the party is registered. Confirm all details against official records before publication.",color=ForestLight,fontSize=12.sp,lineHeight=18.sp)
  }}
 }
}
@Composable fun RegistrationRow(label:String,value:String) {
 Column(Modifier.fillMaxWidth().padding(vertical=7.dp)) {
  Text(label,color=ForestLight,fontSize=11.sp,fontWeight=FontWeight.Bold)
  Spacer(Modifier.height(3.dp))
  Text(value,color=Ink,fontSize=14.sp)
 }
 Divider(color=Cream)
}

@Composable fun ContactForm(padding: PaddingValues) {
 var name by remember { mutableStateOf("") }
 var email by remember { mutableStateOf("") }
 var message by remember { mutableStateOf("") }
 var consent by remember { mutableStateOf(false) }
 var reviewed by remember { mutableStateOf(false) }
 LazyColumn(Modifier.fillMaxSize().padding(padding)) {
  item { Header() }
  item {
   Column(Modifier.padding(20.dp)) {
    Text("CONTACT THE OFFICE", color=ForestLight, fontSize=11.sp, fontWeight=FontWeight.Bold, letterSpacing=2.sp)
    Spacer(Modifier.height(8.dp))
    Text("Send an enquiry", color=Forest, fontSize=25.sp, fontWeight=FontWeight.Bold)
    Spacer(Modifier.height(8.dp))
    Text("Use this form to prepare a general information request for the organisation. It is not a party membership application.", color=Ink, fontSize=14.sp, lineHeight=21.sp)
    Spacer(Modifier.height(16.dp))
    OutlinedTextField(value=name,onValueChange={name=it;reviewed=false},label={Text("Your name")},modifier=Modifier.fillMaxWidth(),singleLine=true)
    Spacer(Modifier.height(10.dp))
    OutlinedTextField(value=email,onValueChange={email=it;reviewed=false},label={Text("Email address (optional)")},modifier=Modifier.fillMaxWidth(),singleLine=true)
    Spacer(Modifier.height(10.dp))
    OutlinedTextField(value=message,onValueChange={message=it;reviewed=false},label={Text("Your enquiry")},modifier=Modifier.fillMaxWidth(),minLines=3)
    Spacer(Modifier.height(8.dp))
    Row(verticalAlignment=Alignment.CenterVertically) {
     Checkbox(checked=consent,onCheckedChange={consent=it;reviewed=false})
     Text("I agree to use these details only to prepare this enquiry.",fontSize=12.sp,color=Ink)
    }
    Spacer(Modifier.height(8.dp))
    Button(onClick={reviewed=true},enabled=name.isNotBlank() && message.isNotBlank() && consent,modifier=Modifier.fillMaxWidth(),colors=ButtonDefaults.buttonColors(containerColor=Forest)) {
     Text("Review enquiry")
    }
    if (reviewed) {
     Spacer(Modifier.height(12.dp))
     Card(colors=CardDefaults.cardColors(containerColor=Color.White),shape=RoundedCornerShape(14.dp)) {
      Column(Modifier.padding(16.dp)) {
       Text("Enquiry preview",color=Forest,fontWeight=FontWeight.Bold)
       Spacer(Modifier.height(6.dp))
       Text("Name: $name",color=Ink,fontSize=13.sp)
       if(email.isNotBlank()) Text("Email: $email",color=Ink,fontSize=13.sp)
       Text("Message: $message",color=Ink,fontSize=13.sp)
       Spacer(Modifier.height(8.dp))
       Text("This is only a local preview. Nothing has been sent or saved. A secure, approved server and privacy notice are required before online submission can be enabled.",color=ForestLight,fontSize=12.sp,lineHeight=18.sp)
      }
     }
    }
    Spacer(Modifier.height(18.dp))
    Text("Please do not enter sensitive personal information. The app currently does not transmit or store this form.",color=ForestLight,fontSize=12.sp,lineHeight=18.sp)
   }
  }
 }
}

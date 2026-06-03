**MODULE 3 HTML5**





**Exercise 1: Create the HTML5 Base Template**



<!DOCTYPE html>

<html lang="en">



<head>

&#x20;   <meta charset="UTF-8">

&#x20;   <meta name="viewport" content="width=device-width, initial-scale=1.0">

&#x20;   <title>Local Community Event Portal</title>

</head>



<body>



&#x20;   <!-- Navigation -->



&#x20;   <nav>

&#x20;       Navigation Bar

&#x20;   </nav>



&#x20;   <!-- Main -->



&#x20;   <main>

&#x20;       Main Content

&#x20;   </main>



&#x20;   <!-- Footer -->



&#x20;   <footer>

&#x20;       Footer Content

&#x20;   </footer>



</body>

</html>

Verification

1\. Save file as index.html

2\. Open in Chrome

3\. Press F12

4\. Inspect Elements tab

Exercise 2: Navigation and Linking

<nav>

&#x20;   <a href="#home">Home</a>

&#x20;   <a href="#events">Events</a>

&#x20;   <a href="#contact">Contact</a>



&#x20;   <a href="help.html" target="\\\_blank">

&#x20;       Help

&#x20;   </a>

</nav>



<section id="home">

&#x20;   <h2>Home</h2>

</section>



<section id="events">

&#x20;   <h2>Events</h2>

</section>



<section id="contact">

&#x20;   <h2>Contact</h2>

</section>





**Exercise 3: Welcome Message with Styling and ID/Class**

<!DOCTYPE html>

<html>

<head>



<style>



\\#welcomeBanner{

\&#x20;   background-color:blue;

\&#x20;   color:white;

\&#x20;   padding:20px;

}



.highlight{

\&#x20;   background-color:yellow;

\&#x20;   font-weight:bold;

}






</head>



<body>



<div id="welcomeBanner">



&#x20;   Welcome Resident!



&#x20;   <span style="color:red;font-weight:bold;">

&#x20;       Special Offer: Free Registration Today!

&#x20;   </span>



</div>



<p class="highlight">

&#x20;   Upcoming Community Event

</p>



</body>

</html>



**Exercise 4: Image Gallery for Community Events**

<table border="1">



<tr>



<td>

<img src="event1.jpg"

alt="Music Event"

title="Music Festival"

class="gallery">

<br>

Music Festival

</td>



<td>

<img src="event2.jpg"

alt="Sports Event"

title="Sports Day"

class="gallery">

<br>

Sports Day

</td>



<td>

<img src="event3.jpg"

alt="Food Event"

title="Food Fair"

class="gallery">

<br>

Food Fair

</td>



</tr>



<tr>



<td>

<img src="event4.jpg"

alt="Dance Event"

title="Dance Show"

class="gallery">

<br>

Dance Show

</td>



<td>

<img src="event5.jpg"

alt="Art Event"

title="Art Exhibition"

class="gallery">

<br>

Art Exhibition

</td>



<td>

<img src="event6.jpg"

alt="Book Event"

title="Book Fair"

class="gallery">

<br>

Book Fair

</td>



</tr>



</table>

CSS

.gallery{

&#x20;   width:200px;

&#x20;   height:150px;

&#x20;   border:3px solid black;

}



**Exercise 5: Event Registration Form**

<!DOCTYPE html>

<html>

<head>



<style>



form{

\&#x20;   width:400px;

\&#x20;   margin:auto;

\&#x20;   padding:20px;

\&#x20;   border:1px solid gray;

}



input,select,textarea{

\&#x20;   width:100%;

\&#x20;   margin-bottom:10px;

\&#x20;   padding:8px;

}






<script>



function registerEvent(){

\&#x20;   document.getElementById("msg").value =

\&#x20;   "Registration Successful!";

}






</head>



<body>



<form>



<input type="text"

placeholder="Enter Name"

required

autofocus>



<input type="email"

placeholder="Enter Email"

required>



<input type="date"

required>



<select required>



<option>Music Festival</option>

<option>Sports Day</option>

<option>Food Fair</option>



</select>



<textarea

placeholder="Message">




<button type="button"

onclick="registerEvent()">

Register

</button>



<output id="msg"></output>



</form>



</body>

</html>



**Exercise 6: Event Feedback with Event Handling**

<!DOCTYPE html>

<html>



<head>



<script>



function validatePhone(){



\&#x20;   let phone =

\&#x20;   document.getElementById("phone").value;



\&#x20;   if(phone.length != 10){

\&#x20;       alert("Enter valid phone number");

\&#x20;   }

}



function showFee(){



\&#x20;   let event =

\&#x20;   document.getElementById("event");



\&#x20;   let fee =

\&#x20;   event.value;



\&#x20;   document.getElementById("fee")

\&#x20;   .innerHTML = "Fee: ₹" + fee;

}



function submitFeedback(){

\&#x20;   alert("Feedback Submitted");

}



function enlargeImage(img){

\&#x20;   img.style.width="400px";

}



function countChars(){



\&#x20;   let text =

\&#x20;   document.getElementById("feedback")

\&#x20;   .value;



\&#x20;   document.getElementById("count")

\&#x20;   .innerHTML = text.length;

}






</head>



<body>



Phone:



<input type="text"

id="phone"

onblur="validatePhone()">



<br><br>



<select id="event"

onchange="showFee()">



<option value="100">

Music Festival

</option>



<option value="200">

Sports Day

</option>



</select>



<p id="fee"></p>



<img src="event.jpg"

width="200"

ondblclick="enlargeImage(this)">



<br><br>



<textarea

id="feedback"

onkeyup="countChars()">




<p>

Characters:

<span id="count">0</span>

</p>



<button onclick="submitFeedback()">

Submit

</button>



</body>

</html>





**Exercise 7: Video Invite with Media Events**

<!DOCTYPE html>

<html>



<head>



<script>



function videoReady(){

\&#x20;   document.getElementById("status")

\&#x20;   .innerHTML =

\&#x20;   "Video Ready To Play";

}



window.onbeforeunload =

function(){



\&#x20;   return "Form not submitted. Leave page?";

};






</head>



<body>



<video width="500"

controls

oncanplay="videoReady()">



<source src="promo.mp4"

type="video/mp4">



</video>



<p id="status"></p>



</body>

</html>





Exercise 8: Saving User Preferences

<!DOCTYPE html>

<html>



<head>



<script>



function savePreference(){



\&#x20;   let event =

\&#x20;   document.getElementById("event");



\&#x20;   localStorage.setItem(

\&#x20;   "preferredEvent",

\&#x20;   event.value

\&#x20;   );

}



function loadPreference(){



\&#x20;   let saved =

\&#x20;   localStorage.getItem(

\&#x20;   "preferredEvent"

\&#x20;   );



\&#x20;   if(saved){

\&#x20;       document.getElementById("event")

\&#x20;       .value = saved;

\&#x20;   }

}



function clearData(){



\&#x20;   localStorage.clear();

\&#x20;   sessionStorage.clear();



\&#x20;   alert("Preferences Cleared");

}






</head>



<body onload="loadPreference()">



<select id="event"

onchange="savePreference()">



<option>Music Festival</option>

<option>Sports Day</option>

<option>Food Fair</option>



</select>



<br><br>



<button onclick="clearData()">

Clear Preferences

</button>



</body>

</html>



**Exercise 9: Geolocation for Event Mapping**

<!DOCTYPE html>

<html>



<head>



<script>



function findLocation(){



\&#x20;   navigator.geolocation

\&#x20;   .getCurrentPosition(



\&#x20;   success,

\&#x20;   error,



\&#x20;   {

\&#x20;       enableHighAccuracy:true,

\&#x20;       timeout:10000

\&#x20;   });

}



function success(position){



\&#x20;   document.getElementById("location")

\&#x20;   .innerHTML =



\&#x20;   "Latitude: " +

\&#x20;   position.coords.latitude +



\&#x20;   "<br>Longitude: " +

\&#x20;   position.coords.longitude;

}



function error(err){



\&#x20;   document.getElementById("location")

\&#x20;   .innerHTML =



\&#x20;   "Error: " +

\&#x20;   err.message;

}






</head>



<body>



<button onclick="findLocation()">



Find Nearby Events



</button>



<p id="location"></p>



</body>

</html>

Exercise 10: Debugging with Chrome DevTools

Sample JavaScript

<script>



let eventName =

"Music Festival";



console.log(

"Selected Event:",

eventName

);




DevTools Steps

Inspect Element

1\. Right Click Element

2\. Click Inspect

3\. Modify CSS Live

Console Tab

F12

→ Console



View console.log() messages

Check errors and warnings

Debugging

1\. Open Sources Tab

2\. Locate JavaScript File

3\. Click Line Number

4\. Breakpoint Added

5\. Refresh Page

6\. Watch Variable Values

Recommended Folder Structure

LocalCommunityEventPortal/



│

├── index.html

├── help.html

├── style.css

│

├── images/

│   ├── event1.jpg

│   ├── event2.jpg

│   ├── event3.jpg

│   ├── event4.jpg

│   ├── event5.jpg

│   ├── event6.jpg

│

└── videos/

&#x20;   └── promo.mp4


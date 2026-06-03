MODULE 4 JavaScript



1\. JavaScript Basics \& Setup

**index.html**

**<!DOCTYPE html>**

**<html>**

**<head>**

&#x20;   **<title>Community Portal</title>**

**</head>**

**<body>**



&#x20;   **<h1>Local Community Event Portal</h1>**



&#x20;   **<script src="main.js"></script>**

**</body>**

**</html>**

**main.js**

**console.log("Welcome to the Community Portal");**



**window.onload = function () {**

&#x20;   **alert("Page Fully Loaded");**

**};**



**2. Syntax, Data Types and Operators**

**const eventName = "Music Festival";**

**const eventDate = "2026-07-10";**



**let seats = 50;**



**console.log(**

**`Event: ${eventName}**

**Date: ${eventDate}**

**Seats Available: ${seats}`**

**);**



**seats--;**



**console.log("Remaining Seats:", seats);**



**seats++;**



**console.log("Updated Seats:", seats);**





**3. Conditionals, Loops and Error Handling**

**const events = \[**

&#x20;   **{ name: "Music Fest", seats: 10 },**

&#x20;   **{ name: "Sports Day", seats: 0 },**

&#x20;   **{ name: "Food Fair", seats: 25 }**

**];**



**events.forEach(event => {**



&#x20;   **if(event.seats > 0){**

&#x20;       **console.log(event.name);**

&#x20;   **}**

&#x20;   **else{**

&#x20;       **console.log(event.name + " Full");**

&#x20;   **}**



**});**



**function register(seats){**



&#x20;   **try{**



&#x20;       **if(seats <= 0){**

&#x20;           **throw new Error("No Seats Available");**

&#x20;       **}**



&#x20;       **console.log("Registration Successful");**



&#x20;   **}**

&#x20;   **catch(error){**

&#x20;       **console.log(error.message);**

&#x20;   **}**

**}**



**register(0);**





**4. Functions, Scope, Closures, Higher Order Functions**

**function addEvent(eventList, event){**



&#x20;   **eventList.push(event);**



**}**



**function registerUser(user){**



&#x20;   **console.log(user + " Registered");**

**}**



**function filterEventsByCategory(events, category){**



&#x20;   **return events.filter(**

&#x20;       **e => e.category === category**

&#x20;   **);**

**}**



**/\* Closure \*/**



**function registrationTracker(){**



&#x20;   **let count = 0;**



&#x20;   **return function(){**



&#x20;       **count++;**



&#x20;       **return count;**

&#x20;   **};**

**}**



**const trackMusic =**

**registrationTracker();**



**console.log(trackMusic());**

**console.log(trackMusic());**



**/\* Callback \*/**



**function searchEvents(events, callback){**



&#x20;   **return callback(events);**

**}**





**5. Objects and Prototypes**

**Constructor Function**

**function Event(name, seats){**



&#x20;   **this.name = name;**

&#x20;   **this.seats = seats;**

**}**



**Event.prototype.checkAvailability =**

**function(){**



&#x20;   **return this.seats > 0;**

**};**



**const event1 =**

**new Event("Music Fest",20);**



**console.log(**

**event1.checkAvailability()**

**);**

**Object Entries**

**Object.entries(event1)**

**.forEach((\[key,value]) => {**



&#x20;   **console.log(key,value);**



**});**





**6. Arrays and Methods**

**let events = \[];**



**events.push({**

&#x20;   **name:"Music Festival",**

&#x20;   **category:"Music"**

**});**



**events.push({**

&#x20;   **name:"Baking Workshop",**

&#x20;   **category:"Workshop"**

**});**



**/\* Filter \*/**



**const musicEvents =**

**events.filter(**

**event => event.category === "Music"**

**);**



**console.log(musicEvents);**



**/\* Map \*/**



**const displayCards =**

**events.map(**

**event => `Workshop on ${event.name}`**

**);**



**console.log(displayCards);**





7\. **DOM Manipulation**

**HTML**

**<div id="eventContainer"></div>**

**JavaScript**

**const container =**

**document.querySelector(**

**"#eventContainer"**

**);**



**const card =**

**document.createElement("div");**



**card.textContent =**

**"Music Festival";**



**container.appendChild(card);**



**function updateRegistration(){**



&#x20;   **card.textContent =**

&#x20;   **"Registered Successfully";**

**}**



**function cancelRegistration(){**



&#x20;   **card.textContent =**

&#x20;   **"Registration Cancelled";**

**}**





**8. Event Handling**

**HTML**

**<button onclick="registerEvent()">**

**Register**

**</button>**



**<select onchange="filterCategory(this.value)">**

&#x20;   **<option>Music</option>**

&#x20;   **<option>Workshop</option>**

**</select>**



**<input**

**type="text"**

**onkeydown="searchEvent()"**

**placeholder="Search">**

**JavaScript**

**function registerEvent(){**



&#x20;   **alert("Registered");**

**}**



**function filterCategory(category){**



&#x20;   **console.log(category);**

**}**



**function searchEvent(){**



&#x20;   **console.log("Searching...");**

**}**

**9. Async JavaScript, Promises, Async/Await**

**Using then() and catch()**

**fetch(**

**"https://jsonplaceholder.typicode.com/posts"**

**)**



**.then(response => response.json())**



**.then(data => {**



&#x20;   **console.log(data);**



**})**



**.catch(error => {**



&#x20;   **console.log(error);**



**});**

**Using Async/Await**

**async function getEvents(){**



&#x20;   **try{**



&#x20;       **document.getElementById(**

&#x20;       **"loader"**

&#x20;       **).style.display="block";**



&#x20;       **const response =**

&#x20;       **await fetch(**

&#x20;       **"https://jsonplaceholder.typicode.com/posts"**

&#x20;       **);**



&#x20;       **const data =**

&#x20;       **await response.json();**



&#x20;       **console.log(data);**



&#x20;   **}**



&#x20;   **catch(error){**



&#x20;       **console.log(error);**

&#x20;   **}**

**}**



**getEvents();**

**Loading Spinner**

**<div id="loader">**

**Loading...**

**</div>**

**10. Modern JavaScript Features**

**const events = \[**

**{**

**name:"Music Fest",**

**date:"10 July"**

**}**

**];**



**/\* Destructuring \*/**



**const {name,date} =**

**events\[0];**



**console.log(name,date);**



**/\* Spread Operator \*/**



**const copiedEvents =**

**\[...events];**



**/\* Default Parameter \*/**



**function greet(**

**user="Guest"**

**){**



&#x20;   **console.log(**

&#x20;   **`Welcome ${user}`**

&#x20;   **);**

**}**

**11. Working with Forms**

**HTML**

**<form id="regForm">**



**<input name="name">**



**<input name="email">**



**<select name="event">**



**<option>Music Fest</option>**



**</select>**



**<button>**

**Submit**

**</button>**



**</form>**



**<p id="error"></p>**

**JavaScript**

**document**

**.getElementById("regForm")**



**.addEventListener(**

**"submit",**



**function(event){**



**event.preventDefault();**



**const form =**

**event.target;**



**const name =**

**form.elements\["name"].value;**



**const email =**

**form.elements\["email"].value;**



**if(name === "" ||**

**email === ""){**



**document**

**.getElementById("error")**

**.innerHTML =**

**"All fields required";**



**return;**

**}**



**alert("Registered");**



**});**

**12. AJAX and Fetch API**

**function submitRegistration(){**



**const user = {**



**name:"John",**



**email:"john@gmail.com"**



**};**



**setTimeout(() => {**



**fetch(**

**"https://jsonplaceholder.typicode.com/posts",**



**{**

**method:"POST",**



**headers:{**

**"Content-Type":**

**"application/json"**

**},**



**body:**

**JSON.stringify(user)**

**}**

**)**



**.then(response => response.json())**



**.then(data => {**



**console.log(data);**



**alert("Registration Successful");**



**})**



**.catch(() => {**



**alert("Registration Failed");**



**});**



**},2000);**



**}**



**13. Debugging and Testing**

**JavaScript**

**function submitForm(){**



**console.log("Step 1");**



**const user = {**

**name:"John"**

**};**



**console.log("Payload",user);**



**console.log("Step 2");**



**}**



**Debugging Steps:**

**1. Press F12**



**2. Open Console Tab**



**3. Check Logs**



**4. Open Network Tab**



**5. Verify Fetch Requests**



**6. Open Sources Tab**



**7. Add Breakpoints**



**8. Reload Page**



**9. Inspect Variables**





**14. jQuery and JS Frameworks**



**<script src=**

**"https://code.jquery.com/jquery-3.7.1.min.js">**

**</script>**



**<button id="registerBtn">**

**Register**

**</button>**



**<div class="card">**

**Event Card**

**</div>**

**jQuery**

**$(document).ready(function(){**



**$("#registerBtn").click(function(){**



**alert("Registered");**



**});**



**$(".card").fadeIn();**



**$(".card").fadeOut();**



**});**

**Benefit of React/Vue**

**React and Vue provide:**



**1. Component-based architecture**



**2. Faster UI updates using Virtual DOM**



**3. Better state management**



**4. Reusable code**



**5. Easier maintenance for large applications**



**LocalCommunityEventPortal/**



**│**

**├── index.html**

**├── style.css**

**├── main.js**

**│**

**├── images/**

**│   ├── event1.jpg**

**│   ├── event2.jpg**

**│**

**└── videos/**

&#x20;   **└── promo.mp4**


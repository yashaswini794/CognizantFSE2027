MODULE 2 CSS3



**Exercise 1: Why CSS? Inline vs Internal vs External**

index.html

<!DOCTYPE html>

<html>

<head>

&#x20;   <title>Local Community Event Portal</title>



&#x20;   <!-- Internal CSS -->

&#x20;   <style>

&#x20;       body{

&#x20;           background-color:#f5f5f5;

&#x20;       }

&#x20;   </style>



&#x20;   <!-- External CSS -->

&#x20;   <link rel="stylesheet" href="styles.css">

</head>

<body>



&#x20;   <!-- Inline CSS -->

&#x20;   <h1 style="color:red;">Community Event Portal</h1>



&#x20;   <h2 class="header">Upcoming Events</h2>



</body>

</html>

styles.css

/\* Header Styles \*/

.header{

&#x20;   color: navy;

&#x20;   text-align: center;

}



**Exercise 2: CSS Syntax and Comments**

styles.css

/\* Style for Main CTA Button \*/



.cta-button{

&#x20;   background-color:#007BFF;

&#x20;   color:white;

&#x20;   padding:10px 20px;

&#x20;   border:none;

&#x20;   border-radius:5px;

}



/\* Event Card Styles \*/



.eventCard{

&#x20;   background-color:white;

&#x20;   padding:15px;

}



**Exercise 3: Selectors Playground**

HTML

<h1 id="mainHeader">Community Events</h1>



<div class="eventCard">

&#x20;   <h3>Music Festival</h3>

&#x20;   <p>Enjoy live performances.</p>

</div>

CSS

/\* Universal Selector \*/



\*{

&#x20;   margin:0;

&#x20;   padding:0;

&#x20;   box-sizing:border-box;

}



/\* Element Selector \*/



h2{

&#x20;   color:green;

}



/\* ID Selector \*/



\#mainHeader{

&#x20;   background-color:orange;

&#x20;   color:white;

&#x20;   padding:15px;

}



/\* Class Selector \*/



.eventCard{

&#x20;   border:1px solid gray;

&#x20;   padding:20px;

}



/\* Grouping Selector \*/



h3,p{

&#x20;   font-family:Arial;

}





**Exercise 4: Color \& Background Styling**

body{

&#x20;   background-color:#f0f0f0;

&#x20;   background-image:url("city.jpg");

&#x20;   background-size:cover;

}



/\* HEX Color \*/



h1{

&#x20;   color:#003366;

}



/\* RGBA Color \*/



.eventCard{

&#x20;   background-color:rgba(255,255,255,0.8);

}



/\* Gradient \*/



.section-header{

&#x20;   background:linear-gradient(to right,

&#x20;   blue,

&#x20;   purple);

&#x20;   color:white;

&#x20;   padding:10px;

}





**Exercise 5: Typography**

Google Font

<link href="https://fonts.googleapis.com/css2?family=Poppins\&display=swap" rel="stylesheet">

CSS

body{

&#x20;   font-family:'Poppins',sans-serif;

}



h1{

&#x20;   font-size:36px;

&#x20;   font-weight:bold;

}



.event-description{

&#x20;   font-style:italic;

&#x20;   text-align:justify;

&#x20;   text-transform:capitalize;

&#x20;   letter-spacing:2px;

&#x20;   line-height:1.8;

}





**Exercise 6: Link and List Styling**

CSS

/\* Link States \*/



a:link{

&#x20;   color:blue;

}



a:hover{

&#x20;   color:red;

}



a:active{

&#x20;   color:green;

}



a:visited{

&#x20;   color:purple;

}



/\* Navigation Menu \*/



nav ul{

&#x20;   list-style:none;

}



nav li{

&#x20;   display:inline-block;

&#x20;   margin:10px;

&#x20;   padding:5px;

}



/\* Ordered List \*/



ol{

&#x20;   list-style-type:upper-roman;

&#x20;   list-style-position:inside;

}





**Exercise 7: Table Styling**

HTML

<table>

&#x20;   <tr>

&#x20;       <th>Event</th>

&#x20;       <th>Date</th>

&#x20;   </tr>



&#x20;   <tr>

&#x20;       <td>Music Fest</td>

&#x20;       <td>10 July</td>

&#x20;   </tr>



&#x20;   <tr>

&#x20;       <td>Sports Day</td>

&#x20;       <td>15 July</td>

&#x20;   </tr>

</table>

CSS

table{

&#x20;   width:100%;

&#x20;   border-collapse:collapse;

}



th,td{

&#x20;   border:1px solid black;

&#x20;   padding:10px;

&#x20;   text-align:center;

}



th{

&#x20;   background-color:#007BFF;

&#x20;   color:white;

}



tr:nth-child(even){

&#x20;   background-color:#f2f2f2;

}





**Exercise 8: Box Model \& Layout Control**

**CSS**

.eventCard{

&#x20;   border:2px solid black;

&#x20;   padding:20px;

&#x20;   margin:15px;

}



/\* Form Field Highlight \*/



input:focus{

&#x20;   outline:3px solid blue;

}

HTML

<input type="text" placeholder="Enter Name">

Visibility Hidden Example

<p style="visibility:hidden;">

Hidden but space remains

</p>

Display None Example

<p style="display:none;">

Completely removed

</p>





**Exercise 9: Multiple Columns in Text**

HTML

<div class="news">

Lorem ipsum dolor sit amet consectetur adipisicing elit.

Lorem ipsum dolor sit amet consectetur adipisicing elit.

Lorem ipsum dolor sit amet consectetur adipisicing elit.

Lorem ipsum dolor sit amet consectetur adipisicing elit.

</div>

CSS

.news{

&#x20;   column-count:2;

&#x20;   column-gap:30px;

&#x20;   column-rule:1px solid gray;

}



**Exercise 10: Responsive Web Design**

HTML

<nav>

&#x20;   <ul class="menu">

&#x20;       <li>Home</li>

&#x20;       <li>Events</li>

&#x20;       <li>Contact</li>

&#x20;   </ul>

</nav>



<img src="event.jpg" class="event-image">

CSS

.menu{

&#x20;   display:flex;

&#x20;   gap:20px;

}



.event-image{

&#x20;   width:50%;

}



/\* Mobile Devices \*/



@media screen and (max-width:768px){



&#x20;   .menu{

&#x20;       flex-direction:column;

&#x20;   }



&#x20;   body{

&#x20;       font-size:14px;

&#x20;   }



&#x20;   .event-image{

&#x20;       width:100%;

&#x20;   }

}

Using vw, vh and %

.banner{

&#x20;   width:90%;

&#x20;   height:50vh;

}



h1{

&#x20;   font-size:5vw;

}

Bonus Flexbox Layout

.container{

&#x20;   display:flex;

&#x20;   flex-wrap:wrap;

&#x20;   gap:20px;

}



.eventCard{

&#x20;   flex:1 1 300px;

}





**Exercise 11: Debug and Test with DevTools**

Steps

1\. Open Chrome DevTools

F12

OR

Right Click → Inspect

2\. Device Toolbar

Click Toggle Device Toolbar

(Ctrl + Shift + M)



Choose:



iPhone

Galaxy S23

iPad

Responsive Mode

3\. Inspect Styles

Select an element

View applied CSS

Modify values live

Observe changes instantly

4\. Check CSS Loading

DevTools → Network Tab



Refresh Page



Filter → CSS



Verify styles.css loads successfully

(Status 200 OK)

Complete Folder Structure

LocalCommunityPortal/



│

├── index.html

│

├── styles.css

│

├── images/

│   ├── city.jpg

│   └── event.jpg

│

└── assets/


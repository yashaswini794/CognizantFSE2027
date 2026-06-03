MODULE 1-Bootstrap5



**Exercise 1.1: Bootstrap via CDN**

<!DOCTYPE html>

<html>

<head>

&#x20;   <title>Bootstrap CDN</title>



&#x20;   <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">

</head>

<body>



&#x20;   <div class="container mt-5">

&#x20;       <h1 class="text-primary">Bootstrap 5 CDN Setup</h1>

&#x20;   </div>



&#x20;   <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>



</body>

</html>







**Exercise 1.2: Bootstrap Using Downloaded Files**

<link rel="stylesheet" href="bootstrap/css/bootstrap.min.css">



<script src="bootstrap/js/bootstrap.bundle.min.js"></script>



**Exercise 2.1**

**Bootstrap Folder Structure**

bootstrap/

│

├── css/

│   ├── bootstrap.css

│   └── bootstrap.min.css

│

├── js/

│   ├── bootstrap.bundle.js

│   └── bootstrap.bundle.min.js

│

└── icons/
Purpose

Folder	Purpose

CSS	Styling classes

JS	Interactive components

Icons	Bootstrap icon library

Exercise 2.2

<script src="bootstrap/js/bootstrap.bundle.min.js"></script>

**3. Responsive Grid Layout**

**Exercise 3.1**

<div class="container">

&#x20;   <div class="row">

&#x20;       <div class="col-12 col-md-6 col-lg-4 bg-primary text-white">Column 1</div>

&#x20;       <div class="col-12 col-md-6 col-lg-4 bg-success text-white">Column 2</div>

&#x20;       <div class="col-12 col-md-12 col-lg-4 bg-danger text-white">Column 3</div>

&#x20;   </div>

</div>



**Exercise 3.2**

<div class="container">

&#x20;   <div class="row">

&#x20;       <div class="col-md-4">Column 1</div>

&#x20;       <div class="col-md-4">Column 2</div>

&#x20;       <div class="col-md-4">Column 3</div>

&#x20;   </div>

</div>

**4. Column Layouts**

Exercise 4.1

<div class="container">

&#x20;   <div class="row">

&#x20;       <div class="col-md-3 bg-light">

&#x20;           Sidebar

&#x20;       </div>



&#x20;       <div class="col-md-9">

&#x20;           Main Content

&#x20;       </div>

&#x20;   </div>

</div>

Exercise 4.2

<div class="row">

&#x20;   <div class="col-sm-3">1</div>

&#x20;   <div class="col-sm-3">2</div>

&#x20;   <div class="col-sm-3">3</div>

&#x20;   <div class="col-sm-3">4</div>

</div>





**5. Alignment and Reordering**

**Exercise 5.1**

<div class="row justify-content-center align-items-center vh-100">

&#x20;   <div class="col-4 bg-primary text-white text-center">

&#x20;       Centered Content

&#x20;   </div>

</div>

Exercise 5.2

<div class="row">

&#x20;   <div class="col-md-6 order-md-2 bg-info">

&#x20;       First Column

&#x20;   </div>



&#x20;   <div class="col-md-6 order-md-1 bg-warning">

&#x20;       Second Column

&#x20;   </div>

</div>



**6. Responsive Flexbox Utilities**

**Exercise 6.1**

<nav class="d-flex flex-column flex-md-row bg-dark p-3">

&#x20;   <a href="#" class="text-white me-3">Home</a>

&#x20;   <a href="#" class="text-white me-3">About</a>

&#x20;   <a href="#" class="text-white">Contact</a>

</nav>

Exercise 6.2

<div class="card p-3">

&#x20;   <div class="d-flex justify-content-between align-items-center">

&#x20;       <h5>Product</h5>

&#x20;       <button class="btn btn-primary">Buy</button>

&#x20;   </div>

</div>



**7. Typography**

**Exercise 7.1**

<h1 class="display-1">Display Heading</h1>



<p class="lead">Lead paragraph text.</p>



<p class="text-muted">Muted text.</p>



<p class="fw-bold">Bold text.</p>

Exercise 7.2

<p class="text-uppercase">uppercase</p>



<p class="text-lowercase">LOWERCASE</p>



<p class="text-capitalize">bootstrap learning</p>





**8. Forms**

**Exercise 8.1 Registration Form**

<form>



&#x20;   <input type="text" class="form-control mb-3" placeholder="Name">



&#x20;   <div class="input-group mb-3">

&#x20;       <span class="input-group-text">@</span>

&#x20;       <input type="email" class="form-control" placeholder="Email">

&#x20;   </div>



&#x20;   <div class="form-check">

&#x20;       <input class="form-check-input" type="checkbox">

&#x20;       <label class="form-check-label">

&#x20;           Accept Terms

&#x20;       </label>

&#x20;   </div>



</form>

Exercise 8.2 Login Form

<div class="form-floating mb-3">

&#x20;   <input type="email" class="form-control" id="email">

&#x20;   <label>Email</label>

</div>



<div class="form-floating">

&#x20;   <input type="password" class="form-control" id="pass">

&#x20;   <label>Password</label>

</div>





**9. Buttons**

**Exercise 9.1**

<button class="btn btn-primary">Primary</button>

<button class="btn btn-secondary">Secondary</button>

<button class="btn btn-success">Success</button>

<button class="btn btn-danger">Danger</button>



<button class="btn btn-outline-primary">Outline</button>

<button class="btn btn-outline-success">Outline</button>



**Exercise 9.2**

<div class="btn-group">

&#x20;   <button class="btn btn-primary">Left</button>

&#x20;   <button class="btn btn-primary">Middle</button>

&#x20;   <button class="btn btn-primary">Right</button>

</div>



<input type="checkbox" class="btn-check" id="btn1">

<label class="btn btn-outline-success" for="btn1">

&#x20;   Toggle

</label>



**10. Navigation**

**Exercise 10.1 Navbar**

<nav class="navbar navbar-expand-lg navbar-dark bg-dark">



<div class="container">



<a class="navbar-brand" href="#">Logo</a>



<button class="navbar-toggler" data-bs-toggle="collapse"

data-bs-target="#menu">

<span class="navbar-toggler-icon"></span>

</button>



<div class="collapse navbar-collapse" id="menu">



<ul class="navbar-nav me-auto">

<li class="nav-item"><a class="nav-link">Home</a></li>

<li class="nav-item"><a class="nav-link">About</a></li>

</ul>



<form class="d-flex">

<input class="form-control me-2">

<button class="btn btn-success">Search</button>

</form>



</div>

</div>



</nav>



**Exercise 10.2**

<ul class="nav nav-tabs">

&#x20;   <li class="nav-item">

&#x20;       <a class="nav-link active">Home</a>

&#x20;   </li>

</ul>



<ul class="nav nav-pills mt-3">

&#x20;   <li class="nav-item">

&#x20;       <a class="nav-link active">Profile</a>

&#x20;   </li>

</ul>



**11. Cards and Media Objects**

**Exercise 11.1**



<div class="card" style="width:18rem">



<img src="profile.jpg" class="card-img-top">



<div class="card-body">



<h5 class="card-title">John Doe</h5>



<p class="card-text">Web Developer</p>



</div>



</div>



**Exercise 11.2**

<div class="d-flex">



<img src="user.jpg" width="100" class="me-3">



<div>

<h5>User Name</h5>

<p>Media object content.</p>

</div>



</div>



**12. Spacing Utilities**

**Exercise 12.1**

<div class="m-3 p-2 bg-light">

&#x20;   Section 1

</div>



<div class="mt-4 py-5 bg-info">

&#x20;   Section 2

</div>





**Exercise 12.2**

<div class="container py-5">



<div class="row g-4">



<div class="col-md-4">

<div class="card p-4">

<h3>Basic</h3>

<p>$10/month</p>

</div>

</div>



</div>



</div>





**13. Colors and Backgrounds**

**Exercise 13.1**

<div class="bg-primary text-white p-3">

Dashboard

</div>



<div class="bg-warning text-dark p-3 mt-3">

Alert

</div>





**Exercise 13.2**

<div class="bg-dark bg-gradient text-white p-5">

Gradient Section

</div>



14\. Display and Visibility

**Exercise 14.1**

<div class="d-none d-md-block">

Visible on Medium+

</div>



<div class="d-none d-lg-flex">

Visible on Large+

</div>



**Exercise 14.2**

<div class="d-none d-md-block bg-secondary text-white p-3">

Sidebar

</div>



**15. Borders, Shadows and Rounded Corners**

**Exercise 15.1**

<img src="profile.jpg"

class="border border-primary border-3 rounded-circle">

Exercise 15.2

<div class="card shadow-lg rounded-pill p-4">

&#x20;   Bootstrap Card

</div>





**16. Positioning Utilities**

**Exercise 16.1 Fixed Footer**

<footer class="position-fixed bottom-0 w-100 bg-dark text-white text-center">

&#x20;   Footer Content

</footer>

Exercise 16.2 Badge Overlay

<div class="position-relative">



<img src="product.jpg">



<span class="badge bg-danger position-absolute top-0 start-100 translate-middle">

New

</span>



</div>



1**7. Bootstrap Icons**

**Exercise 17.1**

CDN

<link rel="stylesheet"

href="https://cdn.jsdelivr.net/npm/bootstrap-icons/font/bootstrap-icons.css">

Footer Icons

<i class="bi bi-facebook"></i>

<i class="bi bi-instagram"></i>

<i class="bi bi-twitter"></i>

Exercise 17.2

<button class="btn btn-primary">

&#x20;   <i class="bi bi-search"></i>

</button>



<button class="btn btn-success">

&#x20;   <i class="bi bi-download"></i>

</button>



**18. Bootstrap JavaScript Plugins**

**Exercise 18.1 Modal**

<button class="btn btn-primary"

data-bs-toggle="modal"

data-bs-target="#myModal">

Open Modal

</button>



<div class="modal fade" id="myModal">



<div class="modal-dialog">



<div class="modal-content">



<div class="modal-header">

<h5>Modal Title</h5>

</div>



<div class="modal-body">

Hello Bootstrap Modal

</div>



</div>



</div>



</div>





**Exercise 18.2 Accordion**

<div class="accordion" id="acc">



<div class="accordion-item">



<h2 class="accordion-header">



<button class="accordion-button"

data-bs-toggle="collapse"

data-bs-target="#item1">



Question 1



</button>



</h2>



<div id="item1" class="accordion-collapse collapse show">

<div class="accordion-body">

Answer 1

</div>

</div>



</div>



</div>



**19. Customization with Sass**

**Exercise 19.1 Setup Sass**

Install

npm init -y



npm install bootstrap sass

style.scss

@import "../node\_modules/bootstrap/scss/bootstrap";

Compile

sass style.scss style.css



**Exercise 19.2 Customize Bootstrap**

\_variables.scss

$primary: #ff5722;



$border-radius: 1rem;

style.scss

@import "variables";



@import "../node\_modules/bootstrap/scss/bootstrap";

Recompile

sass style.scss custom.css



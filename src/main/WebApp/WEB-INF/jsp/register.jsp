<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Title</title>
    <link rel="stylesheet"  href="css/style.css" />
</head>
<body class="body_bg">
<h4> Register Here </h4>

<c:if test="${not empty successMessage}">
<h4 style="color : green">${successMessage}</h4>
</c:if>

<c:if test="${not empty errorMessage}">
<h4 style="color : red">${errorMessage}</h4>
</c:if>


<form action="regForm" method="post">
Name : <input type="text" name="name"/><br/><br/>
Email : <input type="text" name="email"/><br/><br/>
Password : <input type="password" name="password"/><br/><br/>
Phone No. : <input type="text" name="phoneno"/><br/><br/>
<input type="submit" value="Register" />
</form>

If already Registered.....<a href="loginPage"><b>Click Here</b></a>
</body>
</html>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Title</title>
    <link rel="stylesheet"  href="css/style.css" />
</head>
<body class="body_bg">
<h4> Login Here </h4>



<c:if test="${not empty errorMessage}">
<h4 style="color : red">${errorMessage}</h4>
</c:if>


<form action="loginPage" method="post">
Email : <input type="text" name="email"/><br/><br/>
Password : <input type="password" name="password"/><br/><br/>

<input type="submit" value="Login" />
</form>
<br/>
If you are not Registered.....<a href="regPage"><b>Register Here</b></a>
</body>
</html>
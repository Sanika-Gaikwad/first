<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
      <h1 style="color: red">${errormsg}</h1>
      <form action="login">
         <input type="text" name="username" placeholder="Enter username here">
         <input type="text" name="password" placeholder="Enter password here">
         <input type="submit" value="login">
      </form>   
</body>
</html>
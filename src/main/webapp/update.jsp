<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
  <form action="update">
  <input type="number" name="id" value="<%=request.getParameter("id")%>" hidden="">
   <input type="text" name="name" value="<%=request.getParameter("name")%>" /> <br>
   <input type="password" name="password" value="<%=request.getParameter("password")%>"> <br>
   <input type="email" name="email" value="<%=request.getParameter("email")%>"/> <br>
   <button>edit</button>
  </form>
</body>
</html>
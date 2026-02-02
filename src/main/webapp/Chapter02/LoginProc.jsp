<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title></title>
</head>
<body>
	<center>
		<h2>로그인</h2>
		<form action="LoginProc.jsp" method="post">
			<table align="center" width="300" border="1">
				<tr height="40">
					<td width="120" align="center">아이디</td>
					<td width="180" align="center"><input type="text"
						name="userid" size="10" placeholder="id"></td>
				</tr>
				<tr height="40">
					<td width="120" align="center">패스워드</td>
					<td width="180" align="center"><input type="password"
						name="password" size="10" placeholder="password"></td>
				</tr>
				<tr>
					<td align="center" colspan="2"><input type="submit"
						value="로그인"></td>
				</tr>
			</table>
		</form>
	</center>
	<style>
body {
	font-family: Arial, sans-serif;
	background-color: #f5f5dc;
	margin: 0;
	padding: 0;
	display: flex;
	justify-content: center;
	align-items: center;
	height: 100vh;
}

.container {
	background-color: #fff;
	padding: 20px;
	border-radius: 8px;
	box-shadow: 0 0 10px rgba(0, 0, 0, 0.1);
	text-align: center;
	width: 400px;
}

h2 {
	margin-bottom: 20px;
}

hr {
	margin: 20px 0;
}

.message {
	font-size: 18px;
	margin-bottom: 20px;
}
</style>


	<!--
 class : LoginDAO id = login  scope = page -> requst -->
	<jsp:useBean class="model.LoginDAO" id="login" scope="page">
		<jsp:setProperty name="login" property="*" />
		</jsp:useBean>
		
		<div align="center">
  <h2>로그인</h2>
   <hr />
   <%
   if (login.checkUser()) {
   	out.println("로그인 성공");
   } else {
   	out.println("로그인 실패");
   }
   %>   
   <hr />
   고객의 아이디 : <jsp:getProperty name="login" property="userid" />
   고객의 비밀번호 : <jsp:getProperty name="login" property="password" />
   </div>
</body>
</html>
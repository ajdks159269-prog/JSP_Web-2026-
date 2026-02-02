<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta charset="UTF-8">
<title>Page_Control</title>
<link rel="stylesheet" type = "text/css" href = "../css/page_control.css">
</head>
<body>
	<h2>forward_SendRedirect</h2>
	<hr />
	<form action="forward_action.jsp" method="post"> forward_action
	: <input type="text" name="username" /> <input type="submit"
		value="Requst " /> 
	</form>
	<p>
	<hr />
	<p>
		<form action="response_sendRedircet.jsp" method="post">
		Response_sendRedirect : <input type="text" name="username" /> <input
			type="submit" value="Response" /> 
</form>
</body>
</html>
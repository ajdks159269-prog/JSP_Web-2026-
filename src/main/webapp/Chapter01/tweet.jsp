<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@page import="java.util.ArrayList"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>Teweet</title>
</head>
<body>
	<%
	request.setCharacterEncoding("utf-8");

	// 로그인 정보 가져오기(session)
	String id = (String) session.getAttribute("id");

	// 트윗 메세지 가져오기(requset)
	String msg = request.getParameter("msg");

	// 메세지 ArrayList에서 메세지 msgs에
	ArrayList<String> msgs = (ArrayList<String>) session.getAttribute("msgs");

	// 세션에서 상품 리스트가져오기(처음엔 에러남)
	ArrayList<String> list = (ArrayList<String>) application.getAttribute("list");

	// msgs == null 일때 msgs만들어서 application 영역에 저장
	if (msgs == null) {
		msgs = new ArrayList<String>();
		application.setAttribute("msgs", msgs);
	}
	// 신규 메세지 추가
	msgs.add(id + " : " + msg);

	// tweet_list 페이지로 이동
	response.sendRedirect("twitter_list.jsp");
	%>
</body>
</html>
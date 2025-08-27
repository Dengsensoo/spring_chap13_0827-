<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>회원 가입</title>
</head>
<body>
	<h1>GET 방식 전달</h1>
	<hr>
	<form action="joinOk" method="get">
		아이디 : <input type="text" name="mid">
		비밀번호 : <input type="password" name="mpw">
		이름 : <input type="text" name="mname">
		나이 : <input type="text" name="mage">
		<input type="submit" value="회원가입">
	</form>
	<h1>POST 방식 전달</h1>
	<hr>
	<form action="joinOk" method="post">
		아이디 : <input type="text" name="mid">
		비밀번호 : <input type="password" name="mpw">
		이름 : <input type="text" name="mname">
		나이 : <input type="text" name="mage">
		<input type="submit" value="회원가입">
	</form>
</body>
</html>
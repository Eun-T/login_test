<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <title>JSP - Hello World</title>
</head>
<body>
<h1><%= "로그인 페이지" %>
</h1>
<br/>
<a href="/">홈</a><br>
<c:if test="${empty sessionScope.id}">
    <a href="/home/login">로그인</a><br>
    <a href="/home/register">회원가입</a>
</c:if>
<c:if test="${not empty sessionScope.id}">
    ${sessionScope.name}님 환영합니다.<br>
    <a href="/home/mypage">마이페이지</a>
    <a href="/home/update">정보수정</a>
    <a href="/home/logout">로그아웃</a>
</c:if>
<br>
<a href=""></a>
</body>
</html>
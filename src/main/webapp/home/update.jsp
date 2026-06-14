<%--
  Created by IntelliJ IDEA.
  User: 김은태
  Date: 26. 6. 14.
  Time: 오후 10:49
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
<form action="/home/update" method="post">
    <fieldset>
        이름
        <input type="text" name="name" value="${sessionScope.name}">
        이메일
        <input type="text" name="email" value="${sessionScope.email}">
        비밀번호
        <input type="text" name="password" placeholder="(변경할 비밀번호 입력)">
        <button type="submit">정보 수정</button>
    </fieldset>
</form>
</body>
</html>

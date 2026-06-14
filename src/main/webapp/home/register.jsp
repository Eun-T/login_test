<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%--
  Created by IntelliJ IDEA.
  User: 김은태
  Date: 26. 6. 14.
  Time: 오후 6:07
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
  <h2>로그인</h2>
  <form action="/home/register" method="post">
      <fieldset>
          <input type="text" name="id" placeholder="아이디"><br>
          <c:if test="${not empty requestScope.error}">
              ${error} <br>
          </c:if>
          <input type="text"  name="password" placeholder="비밀번호"><br>
          <input type="text" name="name" placeholder="이름"><br>
          <input type="text" name="email" placeholder="이메일"><br>
          <button type="submit">회원가입</button>
      </fieldset>
  </form>
</body>
</html>

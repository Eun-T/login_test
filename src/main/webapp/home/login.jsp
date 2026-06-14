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
  <form action="" method="post">
      <input type="text" name="id" placeholder="아이디"><br>
      <c:if test="${not empty loginError}">
          ${requestScope.loginError}
      </c:if>
      <input type="text" name="password" placeholder="비밀번호"><br>
      <button type="submit">로그인</button>
  </form>
</body>
</html>

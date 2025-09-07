<!doctype html>
<html>
<head>
    <meta charset="utf-8">
    <title>Murach's Java Servlets and JSP</title>
    <link rel="stylesheet" href="styles/main.css" type="text/css"/>
</head>

<body>
    <%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
    <h1>Thanks for joining our email list</h1>

    <p>Here is the information that you entered:</p>

    <label>Email: </label>
    <span>${user.email}</span><br>
    <label>First Name: </label>
    <span>${user.firstName}</span><br>
    <label>Last Name: </label>
    <span>${user.lastName}</span><br>
    
    <h3>Registered Users:</h3>
    <c:if test="${not empty userList}">
        <c:forEach var="user" items="${userList}">
            Email: ${user.email}<br>
            First Name: ${user.firstName}<br>
            Last Name: ${user.lastName}<br><br>
        </c:forEach>
    </c:if>
    <c:if test="${empty userList}">
        <p>No users registered yet.</p>
    </c:if>

    <p>To enter another email address, click on the Back button in your browser or the Return button shown below.</p>
    <form action="" method="post">
        <input type="hidden" name="action" value="join">
        <input type="submit" value="Return">
    </form>
<c:import url="include/footer.jsp" />

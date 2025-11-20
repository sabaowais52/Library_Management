<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<body>
<h2>Add Book</h2>

<form:form modelAttribute="book" method="post" action="/books">
    Title: <form:input path="title"/><br/>
    ISBN: <form:input path="isbn"/><br/>
    Year: <form:input type="number" path="publicationYear"/><br/>

    Author:
    <form:select path="author.id">
        <c:forEach var="a" items="${authors}">
            <form:option value="${a.id}">${a.name}</form:option>
        </c:forEach>
    </form:select>

    <br/><br/>
    <button type="submit">Save</button>
</form:form>

<br/><a href="/books">Back</a>
</body>
</html>




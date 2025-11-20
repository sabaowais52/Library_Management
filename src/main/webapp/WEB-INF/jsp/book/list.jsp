<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<body>
<h2>Book List</h2>

<a href="/books/new">Add New Book</a>

<table border="1" cellpadding="5">
    <tr><th>ID</th><th>Title</th><th>Author</th><th>ISBN</th><th>Year</th><th>Action</th></tr>

    <c:forEach var="b" items="${books}">
        <tr>
            <td>${b.id}</td>
            <td>${b.title}</td>
            <td>${b.authorName}</td>
            <td>${b.isbn}</td>
            <td>${b.publicationYear}</td>
            <td><a href="/books/edit/${b.id}">Edit</a></td>
        </tr>
    </c:forEach>
</table>

<br/><a href="/">Home</a>
</body>
</html>


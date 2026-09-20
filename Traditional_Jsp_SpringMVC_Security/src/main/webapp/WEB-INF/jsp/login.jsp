<%@ page contentType="text/html;charset=UTF-8" %>

<!DOCTYPE html>
<html>
    <head>
        <title>Login Page</title>
    </head>

    <body>
        <h2>Custom Login</h2>

        <form  method="post"  action="${pageContext.request.contextPath}/login">
        <input type="hidden"
               name="${_csrf.parameterName}"
               value="${_csrf.token}">
            <div>
                <label>UserName</label>
                <input type="text" name="username">
            </div>

            <div>
                <label>Password</label>
                <input type="password" name="password">
            </div>

            <br>
            <button type="submit">Login</button>
        </form>

        <%
            if (request.getParameter("error") != null) {
        %>

            <p style="color:red">
                Invalid username or password
            </p>

        <%
            }
        %>
    </body>
</html>
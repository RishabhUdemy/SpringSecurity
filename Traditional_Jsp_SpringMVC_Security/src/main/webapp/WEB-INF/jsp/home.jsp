<!DOCTYPE html>
<html>
    <head>
        <title>Home Page</title>
    </head>

    <body>
        <h2>Welcome to the Home Page</h2>

        <form method="post" action="${pageContext.request.contextPath}/logout">

        <input type="hidden"
                   name="${_csrf.parameterName}"
                   value="${_csrf.token}">
            <button >Logout</button>
        </form>

    </body>

</html>
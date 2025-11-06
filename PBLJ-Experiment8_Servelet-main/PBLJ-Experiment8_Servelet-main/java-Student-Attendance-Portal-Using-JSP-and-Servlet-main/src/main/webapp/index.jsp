<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Attendance Portal</title>
</head>
<body>

    <h2>Mark Student Attendance</h2>

    <%
        String message = request.getParameter("message");
        if (message != null) {
            if ("success".equals(message)) {
                out.println("<h3 style='color:green;'>Attendance Marked Successfully!</h3>");
            } else {
                out.println("<h3 style='color:red;'>" + message + "</h3>");
            }
        }
    %>

    <form action="attendance" method="POST">
        <table cellpadding="5">
            <tr>
                <td>Student ID:</td>
                <td><input type="text" name="studentId" required /></td>
            </tr>
            <tr>
                <td>Date:</td>
                <td><input type="date" name="attDate" required /></td>
            </tr>
            <tr>
                <td>Status:</td>
                <td>
                    <select name="status">
                        <option value="Present">Present</option>
                        <option value="Absent">Absent</option>
                        <option value="Late">Late</option>
                    </select>
                </td>
            </tr>
            <tr>
                <td colspan="2"><input type="submit" value="Mark Attendance" /></td>
            </tr>
        </table>
    </form>

</body>
</html>
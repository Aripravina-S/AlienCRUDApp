<%@ page import="com.ari.edu.model.Alien" %>
<%
   Alien a = (Alien) request.getAttribute("alien");
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Update Alien</title>
</head>
<body>
    <h2 style="text-align:center;">Update Alien</h2>

    <form action="ServletCRUD?action=update" method="post">
        <table align="center" cellpadding="8">
            <tr>
                <td>Alien ID :</td>
                <!-- Hidden field ensures ID is passed -->
                <td>
                    <input type="hidden" name="aid" value="<%=a.getAid()%>">
                    <%=a.getAid()%>
                </td>
            </tr>
            <tr>
                <td>Alien Name :</td>
                <td><input type="text" name="aname" value="<%=a.getAname()%>"></td>
            </tr>
            <tr>
                <td>Alien Tech :</td>
                <td><input type="text" name="tech" value="<%=a.getTech()%>"></td>
            </tr>
            <tr>
                <td colspan="2" style="text-align:center;">
                    <input type="submit" value="Update">
                </td>
            </tr>
        </table>
    </form>
</body>
</html>

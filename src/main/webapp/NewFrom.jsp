<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Add New Alien</title>
</head>
<body>
    <h2 style="text-align:center;">Add New Alien</h2>
    
    <form action="ServletCRUD?action=insert" method="post">
        <table align="center" cellpadding="8">
           
            <tr>
                <td>Enter Alien Name :</td>
                <td><input type="text" name="aname" required></td>
            </tr>
            <tr>
                <td>Enter Alien Tech :</td>
                <td><input type="text" name="tech" required></td>
            </tr>
            <tr>
                <td colspan="2" style="text-align:center;">
                    <input type="submit" value="Add">
                </td>
            </tr>
        </table>
    </form>
</body>
</html>

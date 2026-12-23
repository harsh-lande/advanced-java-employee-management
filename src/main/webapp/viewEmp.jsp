
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="java.util.ArrayList" %>
<%@ page import="java.util.Iterator" %>
<%@ page import="com.emp.bean.EmpBean" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Employee Details</title>

<style>
    body {
        margin: 0;
        padding: 40px;
        font-family: Arial, sans-serif;
        background: #080d16;
        color: white;
    }

    .container {
        width: 90%;
        margin: auto;
        padding: 25px;
        background: #111c2c;
        border: 1px solid #00d9ff;
        border-radius: 15px;
        box-shadow: 0 0 20px rgba(0,217,255,0.15);
    }

    h1 {
        text-align: center;
        color: #00d9ff;
        margin-bottom: 30px;
    }

    table {
        width: 100%;
        border-collapse: collapse;
        text-align: center;
    }

    th {
        background: #00bcd4;
        color: #06111b;
        padding: 15px;
    }

    td {
        padding: 14px;
        border-bottom: 1px solid #26394d;
        color: #e5f7ff;
    }

    tr:hover {
        background: #193247;
    }

    .empty {
        text-align: center;
        color: #ff7070;
        padding: 20px;
    }
</style>

</head>
<body>

<div class="container">

    <h1>Employee Details</h1>

    <%
        ArrayList<EmpBean> al =
            (ArrayList<EmpBean>) request.getAttribute("al");

        if (al == null || al.size() == 0) {
    %>

        <h3 class="empty">Employee Data NOT Found!!!</h3>

    <%
        }
        else {
    %>

    <table>

        <tr>
            <th>Employee ID</th>
            <th>First Name</th>
            <th>Last Name</th>
            <th>Salary</th>
            <th>Address</th>
        </tr>

        <%
            Iterator<EmpBean> i = al.iterator();

            while(i.hasNext()) {
                EmpBean eb = i.next();
        %>

        <tr>
            <td><%= eb.getEmpid() %></td>
            <td><%= eb.getEmpFName() %></td>
            <td><%= eb.getEmpLName() %></td>
            <td><%= eb.getEmpSal() %></td>
            <td><%= eb.getEmpAddr() %></td>
        </tr>

        <%
            }
        %>

    </table>

    <%
        }
    %>

</div>
<jsp:include page="index.html"></jsp:include>
</body>
</html>

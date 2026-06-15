<%@ page import="com.appointment.model.Appointment" %>
<!DOCTYPE html>
<html>
<head>
    <title>Update Appointment</title>
</head>
<body>

<%
Appointment a = (Appointment) request.getAttribute("appointment");
%>

<h2>Update Appointment</h2>

<form action="<%=request.getContextPath()%>/updateAppointment" method="post">

    <input type="hidden" name="id" value="<%=a.getAppointmentid()%>">

    Name:
    <input type="text" name="clientName"
           value="<%=a.getClientname()%>" required>
    <br><br>

    Service:
    <input type="text" name="service"
           value="<%=a.getService()%>" required>
    <br><br>

    Date:
    <input type="date" name="date"
           value="<%=a.getDate()%>" required>
    <br><br>

    Time:
    <input type="time" name="time"
           value="<%=a.getTime()%>" required>
    <br><br>

    <input type="submit" value="Update">

</form>

</body>
</html>
+
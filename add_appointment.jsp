<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Add Appointment</title>
    <link rel="stylesheet" href="../css/styles.css">
</head>
<body>

<h2>Add New Appointment</h2>

<form action="../addAppointment" method="post">

    <label>Client Name</label><br>
    <input type="text" name="clientname" required><br>

    <label>Service</label><br>
    <input type="text" name="service" required><br>

    <label>Date</label><br>
    <input type="date" name="date" required><br>

    <label>Time</label><br>
    <input type="time" name="time" required><br>

    <input type="submit" value="Add Appointment">

</form>

<br>
<a href="../index.jsp">Back to Home</a>

</body>
</html>
    
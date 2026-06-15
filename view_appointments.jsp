<%@ page import="java.util.*,com.appointment.model.Appointment" %>
<!DOCTYPE html>
<html>
<head>
    <title>View Appointments</title>
    <link rel="stylesheet" href="../css/styles.css">
</head>
<body>

<h2>All Appointments</h2>

<table border="1">
<tr>
    <th>ID</th>
    <th>Client Name</th>
    <th>Service</th>
    <th>Date</th>
    <th>Time</th>
    <th>Action</th>
</tr>

<%
List<Appointment> list = (List<Appointment>) request.getAttribute("appointments");

if(list != null && !list.isEmpty()) {
    for(Appointment a : list){
%>

<tr>
    <td><%=a.getAppointmentid()%></td>
    <td><%=a.getClientname()%></td>
    <td><%=a.getService()%></td>
    <td><%=a.getDate()%></td>
    <td><%=a.getTime()%></td>
    
    <td>
        <a href="updateAppointment?id=<%=a.getAppointmentid()%>">Update</a> |
<a href="deleteAppointment?id=<%=a.getAppointmentid()%>"
   onclick="return confirm('Are you sure?')">Delete</a>
        
    </td>
</tr>

<%
    }
} else {
%>

<tr>
    <td colspan="6">No Appointments Found</td>
</tr>

<%
}
%>

</table>

<br>
<a href="<%=request.getContextPath()%>/view/add_appointment.jsp">
    Add New Appointment
</a> |

<a href="<%=request.getContextPath()%>/index.jsp">
    Home
</a>


</body>
</html>

package com.appointment.servlet;

import java.io.IOException;
import java.sql.Date;
import java.sql.Time;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import com.appointment.dao.*;
import com.appointment.model.*;

@WebServlet("/addAppointment")
public class AddAppointmentServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String clientname = request.getParameter("clientname");
        String service = request.getParameter("service");
        Date date = Date.valueOf(request.getParameter("date"));
        Time time = Time.valueOf(request.getParameter("time")+":00");

        Appointment a = new Appointment(clientname, service, date, time);
        AppointmentDAO dao = new AppointmentDAOImpl();
        dao.addAppointment(a);

        response.sendRedirect("viewAppointment");
    }
}

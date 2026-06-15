package com.appointment.servlet;

import java.io.IOException;
import java.sql.Date;
import java.sql.Time;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import com.appointment.dao.*;
import com.appointment.model.*;

@WebServlet("/updateAppointment")
public class UpdateAppointmentServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));

        AppointmentDAO dao = new AppointmentDAOImpl();
        Appointment appointment = null;

        for (Appointment a : dao.getAllAppointments()) {
            if (a.getAppointmentid() == id) {
                appointment = a;
                break;
            }
        }

        request.setAttribute("appointment", appointment);
        request.getRequestDispatcher("view/update_appointment.jsp")
               .forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("appointmentid"));
        String clientname = request.getParameter("clientname");
        String service = request.getParameter("service");
        Date date = Date.valueOf(request.getParameter("date"));
        Time time = Time.valueOf(request.getParameter("time") + ":00");

        Appointment a = new Appointment(clientname, service, date, time);
        a.setAppointmentid(id);

        AppointmentDAO dao = new AppointmentDAOImpl();
        dao.updateAppointment(a);

        response.sendRedirect("viewAppointment");
    }
}
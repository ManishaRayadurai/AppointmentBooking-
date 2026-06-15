package com.appointment.dao;

import java.util.List;
import com.appointment.model.Appointment;

public interface AppointmentDAO {

    boolean addAppointment(Appointment a);
    List<Appointment> getAllAppointments();
    boolean updateAppointment(Appointment a);
    boolean deleteAppointment(int id);
}
 

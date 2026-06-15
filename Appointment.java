package com.appointment.model;

import java.sql.Date;
import java.sql.Time;

public class Appointment {

    private int appointmentid;
    private String clientname;
    private String service;
    private Date date;
    private Time time;

    public Appointment() {}

    public Appointment(String clientname, String service, Date date, Time time) {
        this.clientname = clientname;
        this.service = service;
        this.date = date;
        this.time = time;
    }

    public int getAppointmentid() { return appointmentid; }
    public void setAppointmentid(int appointmentid) { this.appointmentid = appointmentid; }

    public String getClientname() { return clientname; }
    public void setClientname(String clientname) { this.clientname = clientname; }

    public String getService() { return service; }
    public void setService(String service) { this.service = service; }

    public Date getDate() { return date; }
    public void setDate(Date date) { this.date = date; }

    public Time getTime() { return time; }
    public void setTime(Time time) { this.time = time; }
}

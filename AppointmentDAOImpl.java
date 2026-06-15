package com.appointment.dao;

import java.sql.*;
import java.util.*;
import com.appointment.model.Appointment;
import com.appointment.util.DBConnection;

public class AppointmentDAOImpl implements AppointmentDAO {

    private Connection conn = DBConnection.getConnection();

    @Override
    public boolean addAppointment(Appointment a) {
        try {
            String sql = "INSERT INTO appointment (clientname, service, date, time) VALUES (?, ?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, a.getClientname());
            ps.setString(2, a.getService());
            ps.setDate(3, a.getDate());
            ps.setTime(4, a.getTime());
            ps.executeUpdate();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public List<Appointment> getAllAppointments() {
        List<Appointment> list = new ArrayList<>();
        try {
            String sql = "SELECT * FROM appointment";
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Appointment a = new Appointment();
                a.setAppointmentid(rs.getInt("appointmentid"));
                a.setClientname(rs.getString("clientname"));
                a.setService(rs.getString("service"));
                a.setDate(rs.getDate("date"));
                a.setTime(rs.getTime("time"));
                list.add(a);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public boolean updateAppointment(Appointment a) {
        try {
            String sql = "UPDATE appointment SET clientname=?, service=?, date=?, time=? WHERE appointmentid=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, a.getClientname());
            ps.setString(2, a.getService());
            ps.setDate(3, a.getDate());
            ps.setTime(4, a.getTime());
            ps.setInt(5, a.getAppointmentid());
            ps.executeUpdate();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean deleteAppointment(int id) {
        try {
            String sql = "DELETE FROM appointment WHERE appointmentid=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
}

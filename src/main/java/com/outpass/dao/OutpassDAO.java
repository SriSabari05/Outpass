package com.outpass.dao;

import com.outpass.config.DatabaseConnection;
import com.outpass.models.OutpassRequest;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class OutpassDAO {

    public boolean createRequest(int studentId, String reason, LocalDate outDate, LocalDate returnDate) {
        String query = "INSERT INTO outpass_requests (student_id, reason, out_date, return_date, status) VALUES (?, ?, ?, ?, 'PENDING')";
        try {
            Connection conn = DatabaseConnection.getConnection();
            if (conn == null) return false;

            PreparedStatement stmt = conn.prepareStatement(query);
            stmt.setInt(1, studentId);
            stmt.setString(2, reason);
            stmt.setDate(3, Date.valueOf(outDate));
            stmt.setDate(4, Date.valueOf(returnDate));

            int rows = stmt.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
            System.err.println("Database error creating outpass request: " + e.getMessage());
        }
        return false;
    }

    public List<OutpassRequest> getRequestsByStudent(int studentId) {
        List<OutpassRequest> requests = new ArrayList<>();
        String query = "SELECT * FROM outpass_requests WHERE student_id = ?";
        try {
            Connection conn = DatabaseConnection.getConnection();
            if (conn == null) return requests;

            PreparedStatement stmt = conn.prepareStatement(query);
            stmt.setInt(1, studentId);

            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                requests.add(new OutpassRequest(
                        rs.getInt("id"),
                        rs.getInt("student_id"),
                        rs.getString("reason"),
                        rs.getDate("out_date").toLocalDate(),
                        rs.getDate("return_date").toLocalDate(),
                        rs.getString("status")
                ));
            }
        } catch (SQLException e) {
            System.err.println("Database error fetching outpass requests: " + e.getMessage());
        }
        return requests;
    }

    public List<OutpassRequest> getAllPendingRequests() {
        List<OutpassRequest> requests = new ArrayList<>();
        String query = "SELECT * FROM outpass_requests WHERE status = 'PENDING'";
        try {
            Connection conn = DatabaseConnection.getConnection();
            if (conn == null) return requests;

            PreparedStatement stmt = conn.prepareStatement(query);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                requests.add(new OutpassRequest(
                        rs.getInt("id"),
                        rs.getInt("student_id"),
                        rs.getString("reason"),
                        rs.getDate("out_date").toLocalDate(),
                        rs.getDate("return_date").toLocalDate(),
                        rs.getString("status")
                ));
            }
        } catch (SQLException e) {
            System.err.println("Database error fetching pending requests: " + e.getMessage());
        }
        return requests;
    }

    public boolean updateRequestStatus(int requestId, String newStatus) {
        String query = "UPDATE outpass_requests SET status = ? WHERE id = ?";
        try {
            Connection conn = DatabaseConnection.getConnection();
            if (conn == null) return false;

            PreparedStatement stmt = conn.prepareStatement(query);
            stmt.setString(1, newStatus);
            stmt.setInt(2, requestId);

            int rows = stmt.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
            System.err.println("Database error updating outpass status: " + e.getMessage());
        }
        return false;
    }
}

package com.outpass.services;

import com.outpass.dao.OutpassDAO;
import com.outpass.models.OutpassRequest;

import java.time.LocalDate;
import java.util.List;

public class OutpassService {
    private final OutpassDAO outpassDAO;

    public OutpassService() {
        this.outpassDAO = new OutpassDAO();
    }

    public boolean submitRequest(int studentId, String reason, String outDateStr, String returnDateStr) {
        try {
            LocalDate outDate = LocalDate.parse(outDateStr);
            LocalDate returnDate = LocalDate.parse(returnDateStr);
            
            if (returnDate.isBefore(outDate)) {
                System.out.println("Error: Return date cannot be before out date.");
                return false;
            }

            return outpassDAO.createRequest(studentId, reason, outDate, returnDate);
        } catch (Exception e) {
            System.out.println("Invalid date format. Please use YYYY-MM-DD.");
            return false;
        }
    }

    public List<OutpassRequest> getStudentRequests(int studentId) {
        return outpassDAO.getRequestsByStudent(studentId);
    }

    public List<OutpassRequest> getPendingRequests() {
        return outpassDAO.getAllPendingRequests();
    }

    public boolean approveRequest(int requestId) {
        return outpassDAO.updateRequestStatus(requestId, "APPROVED");
    }

    public boolean rejectRequest(int requestId) {
        return outpassDAO.updateRequestStatus(requestId, "REJECTED");
    }
}

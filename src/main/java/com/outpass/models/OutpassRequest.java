package com.outpass.models;

import java.time.LocalDate;

public class OutpassRequest {
    private int id;
    private int studentId;
    private String reason;
    private LocalDate outDate;
    private LocalDate returnDate;
    private String status; // 'PENDING', 'APPROVED', 'REJECTED'

    public OutpassRequest(int id, int studentId, String reason, LocalDate outDate, LocalDate returnDate, String status) {
        this.id = id;
        this.studentId = studentId;
        this.reason = reason;
        this.outDate = outDate;
        this.returnDate = returnDate;
        this.status = status;
    }

    public int getId() { return id; }
    public int getStudentId() { return studentId; }
    public String getReason() { return reason; }
    public LocalDate getOutDate() { return outDate; }
    public LocalDate getReturnDate() { return returnDate; }
    public String getStatus() { return status; }

    public void setId(int id) { this.id = id; }
    public void setStudentId(int studentId) { this.studentId = studentId; }
    public void setReason(String reason) { this.reason = reason; }
    public void setOutDate(LocalDate outDate) { this.outDate = outDate; }
    public void setReturnDate(LocalDate returnDate) { this.returnDate = returnDate; }
    public void setStatus(String status) { this.status = status; }

    @Override
    public String toString() {
        return String.format("ID: %d | Student ID: %d | Reason: %s | Out: %s | Return: %s | Status: %s",
                id, studentId, reason, outDate, returnDate, status);
    }
}

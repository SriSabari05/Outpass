package com.outpass;

import com.outpass.config.DatabaseConnection;
import com.outpass.models.OutpassRequest;
import com.outpass.models.User;
import com.outpass.services.AuthService;
import com.outpass.services.OutpassService;

import java.util.List;
import java.util.Scanner;

public class Main {
    private static final AuthService authService = new AuthService();
    private static final OutpassService outpassService = new OutpassService();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=== Hostel Outpass Management System ===");
        
        // Initial DB Check
        if(DatabaseConnection.getConnection() == null) {
            System.out.println("Failed to connect to the database. Please check your config and ensure MySQL is running.");
            return;
        }

        while (true) {
            if (!authService.isLoggedIn()) {
                showLoginMenu();
            } else {
                User currentUser = authService.getCurrentUser();
                System.out.println("\nWelcome, " + currentUser.getUsername() + " (" + currentUser.getRole() + ")");
                
                if (currentUser.getRole().equals("STUDENT")) {
                    showStudentMenu();
                } else if (currentUser.getRole().equals("WARDEN")) {
                    showWardenMenu();
                }
            }
        }
    }

    private static void showLoginMenu() {
        System.out.println("\n--- Login ---");
        System.out.print("Username: ");
        String username = scanner.nextLine();
        System.out.print("Password: ");
        String password = scanner.nextLine();

        if (username.equalsIgnoreCase("exit")) {
            System.out.println("Exiting application.");
            System.exit(0);
        }

        if (!authService.login(username, password)) {
            System.out.println("Invalid username or password. Please try again.");
        }
    }

    private static void showStudentMenu() {
        System.out.println("\n--- Student Menu ---");
        System.out.println("1. Request Outpass");
        System.out.println("2. View My Outpass Status");
        System.out.println("3. Logout");
        System.out.print("Select an option: ");
        
        String option = scanner.nextLine();
        switch (option) {
            case "1":
                System.out.print("Reason for outpass: ");
                String reason = scanner.nextLine();
                System.out.print("Out Date (YYYY-MM-DD): ");
                String outDate = scanner.nextLine();
                System.out.print("Return Date (YYYY-MM-DD): ");
                String returnDate = scanner.nextLine();
                
                if (outpassService.submitRequest(authService.getCurrentUser().getId(), reason, outDate, returnDate)) {
                    System.out.println("Outpass request submitted successfully.");
                } else {
                    System.out.println("Failed to submit outpass request.");
                }
                break;
            case "2":
                List<OutpassRequest> requests = outpassService.getStudentRequests(authService.getCurrentUser().getId());
                if (requests.isEmpty()) {
                    System.out.println("No outpass requests found.");
                } else {
                    System.out.println("\n--- My Requests ---");
                    for (OutpassRequest req : requests) {
                        System.out.println(req);
                    }
                }
                break;
            case "3":
                authService.logout();
                System.out.println("Logged out.");
                break;
            default:
                System.out.println("Invalid option.");
        }
    }

    private static void showWardenMenu() {
        System.out.println("\n--- Warden Menu ---");
        System.out.println("1. View Pending Outpass Requests");
        System.out.println("2. Approve/Reject Request");
        System.out.println("3. Logout");
        System.out.print("Select an option: ");
        
        String option = scanner.nextLine();
        switch (option) {
            case "1":
                List<OutpassRequest> requests = outpassService.getPendingRequests();
                if (requests.isEmpty()) {
                    System.out.println("No pending requests.");
                } else {
                    System.out.println("\n--- Pending Requests ---");
                    for (OutpassRequest req : requests) {
                        System.out.println(req);
                    }
                }
                break;
            case "2":
                System.out.print("Enter Request ID to process: ");
                try {
                    int requestId = Integer.parseInt(scanner.nextLine());
                    System.out.print("Approve (A) or Reject (R)? ");
                    String decision = scanner.nextLine().toUpperCase();
                    
                    if (decision.equals("A")) {
                        if(outpassService.approveRequest(requestId)) {
                            System.out.println("Request Approved.");
                        } else {
                            System.out.println("Failed to approve request. Ensure ID is correct.");
                        }
                    } else if (decision.equals("R")) {
                        if(outpassService.rejectRequest(requestId)) {
                            System.out.println("Request Rejected.");
                        } else {
                            System.out.println("Failed to reject request. Ensure ID is correct.");
                        }
                    } else {
                        System.out.println("Invalid input.");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Invalid ID format.");
                }
                break;
            case "3":
                authService.logout();
                System.out.println("Logged out.");
                break;
            default:
                System.out.println("Invalid option.");
        }
    }
}

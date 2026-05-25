package com.attraction.session08_bai02.demo;

public class TestClient {
    public static void main(String[] args) {
        System.out.println("Flight Booking System Test Client");
        System.out.println("==================================");
        System.out.println("");
        System.out.println("1. Start the Spring Boot application");
        System.out.println("   ./gradlew bootRun");
        System.out.println("");
        System.out.println("2. The database will be auto-created with sample flights");
        System.out.println("");
        System.out.println("3. Use curl or Postman to test the API:");
        System.out.println("");
        System.out.println("   Book Ticket (with name sanitization):");
        System.out.println("   POST /api/tickets/book");
        System.out.println("   {\"flightNumber\":\"VN123\",\"passengerName\":\" john doe \"}");
        System.out.println("");
        System.out.println("   Cancel Ticket (with 24h business rule check):");
        System.out.println("   POST /api/tickets/cancel/1");
        System.out.println("");
        System.out.println("4. Check error logs in MySQL database:");
        System.out.println("   SELECT * FROM error_logs;");
    }
}


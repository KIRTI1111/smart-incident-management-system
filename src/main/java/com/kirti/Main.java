package com.kirti;

import com.kirti.enums.Priority;
import com.kirti.model.Incident;

public class Main {

    public static void main(String[] args) {

        Incident incident1 = new Incident(
                "Payment API Failure",
                "Customers unable to complete payments",
                "Payment Service",
                "ERR-500",
                Priority.P1);

        Incident incident2 = new Incident(
                "Login Failure",
                "Users unable to login",
                "Authentication Service",
                "ERR-401",
                Priority.P2);

        try {
            Incident incident3 = new Incident(
                    "   ",
                    "Transaction failed",
                    "Payment Service",
                    "ERR-503",
                    Priority.P1);
            System.out.println(incident3);
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid incident: " + e.getMessage());
        }

        System.out.println(incident1);
        System.out.println(incident2);

        System.out.println("Application continues running...");

    }
}
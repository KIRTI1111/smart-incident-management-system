package com.kirti;

import java.util.List;

import com.kirti.enums.Priority;
import com.kirti.model.Incident;
import com.kirti.repository.IncidentRepository;
import com.kirti.repository.InMemoryIncidentRepository;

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

        IncidentRepository repository = new InMemoryIncidentRepository();

        repository.save(incident1);
        repository.save(incident2);

        System.out.println("Incidents saved successfully");

        Incident result = repository.findById("INC-101");
        System.out.println("Retrieved incident: " + result);

        List<Incident> allIncidents = repository.findAll();
        System.out.println("Total incidents: " + allIncidents.size());
        for (Incident incident : allIncidents) {
            System.out.println(incident);
        }

        try {
            repository.save(incident1);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

    }
}
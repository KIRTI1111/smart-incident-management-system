package com.kirti.exception;

public class IncidentNotFoundException extends RuntimeException {
    public IncidentNotFoundException(int id) {
        super("Incident not found with ID: " + id);
    }
}

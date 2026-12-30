package com.kirti.validator;

import com.kirti.enums.Priority;

public final class IncidentValidator {

    private IncidentValidator() {

    }

    public static void validate(String title, String description, String serviceName, Priority priority) {

        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Title cannot be null or blank");
        }
        if (description == null || description.isBlank()) {
            throw new IllegalArgumentException("Description cannot be null or blank");
        }
        if (serviceName == null || serviceName.isBlank()) {
            throw new IllegalArgumentException("Service name cannot be null or blank");
        }
        if (priority == null) {
            throw new IllegalArgumentException("Priority cannot be null");
        }
    }

}

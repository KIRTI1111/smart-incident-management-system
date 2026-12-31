package com.kirti.model;

import java.time.LocalDateTime;

import com.kirti.enums.IncidentStatus;
import com.kirti.enums.Priority;
import com.kirti.validator.IncidentValidator;

public class Incident {

    private final String incidentId;
    private final String title;
    private final String description;
    private final String serviceName;
    private final String errorCode;
    private Priority priority;
    private IncidentStatus status;
    private final LocalDateTime createdAt;
    private LocalDateTime resolvedAt;
    private String assignedTo;

    private static int counter = 100;

    public Incident(String title, String description, String serviceName, String errorCode, Priority priority) {

        IncidentValidator.validate(title, description, serviceName, priority);

        this.title = title;
        this.description = description;
        this.serviceName = serviceName;
        this.errorCode = errorCode;
        this.priority = priority;

        this.status = IncidentStatus.OPEN;
        this.createdAt = LocalDateTime.now();

        this.incidentId = "INC-" + (++counter);
    }

    @Override
    public String toString() {
        return "Incident [incidentId=" + incidentId + ", title=" + title + ", description=" + description
                + ", serviceName=" + serviceName + ", errorCode=" + errorCode + ", priority=" + priority + ", status="
                + status + ", createdAt=" + createdAt + ", resolvedAt=" + resolvedAt + ", assignedTo=" + assignedTo
                + "]";
    }

    public String getIncidentId() {
        return incidentId;
    }

}

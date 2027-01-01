package com.kirti.exception;

import com.kirti.enums.IncidentStatus;

public class InvalidStatusTransitionException extends RuntimeException {
    public InvalidStatusTransitionException(IncidentStatus currentStatus, IncidentStatus newStatus) {
        super("Invalid status transition from " + currentStatus + " to " + newStatus);
    }
}

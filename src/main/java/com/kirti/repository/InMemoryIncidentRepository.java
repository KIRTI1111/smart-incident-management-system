package com.kirti.repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.kirti.model.Incident;

public class InMemoryIncidentRepository implements IncidentRepository {

    private final Map<String, Incident> incidents = new HashMap<>();

    @Override
    public void save(Incident incident) {

        if (incident == null) {
            throw new IllegalArgumentException("Incident cannot be null");
        }

        Incident existingIncident = incidents.putIfAbsent(incident.getIncidentId(), incident);

        if (existingIncident != null) {
            throw new IllegalArgumentException(
                    "Incident already exists: " + incident.getIncidentId());
        }

    }

    @Override
    public Incident findById(String incidentId) {

        return incidents.get(incidentId);

    }

    @Override
    public List<Incident> findAll() {

        return new ArrayList<>(incidents.values());

    }

}

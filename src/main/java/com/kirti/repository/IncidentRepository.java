package com.kirti.repository;

import java.util.List;

import com.kirti.model.Incident;

public interface IncidentRepository {

    void save(Incident incident);
    Incident findById(String incidentId);
    List<Incident> findAll();

}

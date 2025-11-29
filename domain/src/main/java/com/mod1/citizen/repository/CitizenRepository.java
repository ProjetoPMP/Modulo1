package com.mod1.citizen.repository;

import com.mod1.citizen.model.Citizen;

import java.util.List;
import java.util.Optional;

public interface CitizenRepository {

    Citizen save(Citizen citizen);

    Optional<Citizen> findById(Long id);

    List<Citizen> findActive(int page, int size);

    void softDelete(Long id);
}

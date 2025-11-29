package com.mod1.citizenapp.application.service;

import com.mod1.citizen.model.Citizen;
import com.mod1.citizen.repository.CitizenRepository;
import com.mod1.citizenapp.api.dto.CitizenRequest;
import com.mod1.citizenapp.api.dto.CitizenResponse;
import com.mod1.citizenapp.infrastructure.mapper.CitizenAssembler;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CitizenService {

    private static final Logger LOGGER = LoggerFactory.getLogger(CitizenService.class);
    private static final int PAGE_SIZE = 10;

    private final CitizenRepository citizenRepository;
    private final CitizenAssembler citizenAssembler;

    @Transactional
    public CitizenResponse create(CitizenRequest request) {
        Citizen saved = citizenRepository.save(citizenAssembler.toDomain(request));
        LOGGER.info("Created citizen id={} name={}", saved.getId(), saved.getName());
        return citizenAssembler.toResponse(saved);
    }

    @Transactional(readOnly = true)
    public CitizenResponse findById(Long id) {
        Citizen citizen = citizenRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Citizen not found: " + id));
        return citizenAssembler.toResponse(citizen);
    }

    @Transactional(readOnly = true)
    public List<CitizenResponse> listActive(int page) {
        return citizenRepository.findActive(page, PAGE_SIZE)
                .stream()
                .map(citizenAssembler::toResponse)
                .collect(Collectors.toList());
    }

    @Transactional
    public CitizenResponse update(Long id, CitizenRequest request) {
        Citizen citizen = citizenRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Citizen not found: " + id));

        citizenAssembler.updateDomain(citizen, request);
        Citizen updated = citizenRepository.save(citizen);
        LOGGER.info("Updated citizen id={}", updated.getId());
        return citizenAssembler.toResponse(updated);
    }

    @Transactional
    public void delete(Long id) {
        citizenRepository.softDelete(id);
        LOGGER.info("Soft deleted citizen id={}", id);
    }
}

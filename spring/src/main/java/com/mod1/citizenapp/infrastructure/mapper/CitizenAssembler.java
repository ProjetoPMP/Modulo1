package com.mod1.citizenapp.infrastructure.mapper;

import com.mod1.citizen.model.Citizen;
import com.mod1.citizenapp.api.dto.CitizenRequest;
import com.mod1.citizenapp.api.dto.CitizenResponse;
import org.springframework.stereotype.Component;

@Component
public class CitizenAssembler {

    public Citizen toDomain(CitizenRequest request) {
        return Citizen.builder()
                .name(request.getName())
                .birthDate(request.getBirthDate())
                .active(true)
                .build();
    }

    public void updateDomain(Citizen target, CitizenRequest request) {
        target.setName(request.getName());
        target.setBirthDate(request.getBirthDate());
    }

    public CitizenResponse toResponse(Citizen citizen) {
        return new CitizenResponse()
                .setId(citizen.getId())
                .setName(citizen.getName())
                .setBirthDate(citizen.getBirthDate())
                .setActive(citizen.isActive());
    }
}

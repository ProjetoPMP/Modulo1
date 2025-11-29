package com.mod1.citizenapp.infrastructure.persistence;

import com.mod1.citizen.model.Citizen;
import com.mod1.citizen.repository.CitizenRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class CitizenJpaRepository implements CitizenRepository {

    private final SpringDataCitizenRepository jpaRepository;

    @Override
    @Transactional
    public Citizen save(Citizen citizen) {
        CitizenEntity entity = toEntity(citizen);
        CitizenEntity saved = jpaRepository.save(entity);
        return toDomain(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Citizen> findById(Long id) {
        return jpaRepository.findById(id).map(this::toDomain);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Citizen> findActive(int page, int size) {
        PageRequest pageable = PageRequest.of(page, size);
        Page<CitizenEntity> result = jpaRepository.findByActiveTrue(pageable);
        return result.map(this::toDomain).toList();
    }

    @Override
    @Transactional
    public void softDelete(Long id) {
        jpaRepository.findById(id).ifPresent(entity -> {
            entity.setActive(false);
            jpaRepository.save(entity);
        });
    }

    private CitizenEntity toEntity(Citizen citizen) {
        CitizenEntity entity = new CitizenEntity();
        entity.setId(citizen.getId());
        entity.setName(citizen.getName());
        entity.setBirthDate(citizen.getBirthDate());
        entity.setActive(citizen.isActive());
        return entity;
    }

    private Citizen toDomain(CitizenEntity entity) {
        return Citizen.builder()
                .id(entity.getId())
                .name(entity.getName())
                .birthDate(entity.getBirthDate())
                .active(entity.isActive())
                .build();
    }
}

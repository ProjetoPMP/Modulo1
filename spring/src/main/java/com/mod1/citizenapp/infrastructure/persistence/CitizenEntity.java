package com.mod1.citizenapp.infrastructure.persistence;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "citizen")
public class CitizenEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_citizen")
    private Long id;

    @Column(name = "nm_citizen", nullable = false, length = 120)
    private String name;

    @Column(name = "dt_birth", nullable = false)
    private LocalDate birthDate;

    @Column(name = "fl_active", nullable = false)
    private boolean active;

    public Long getId() {
        return id;
    }

    public CitizenEntity setId(Long id) {
        this.id = id;
        return this;
    }

    public String getName() {
        return name;
    }

    public CitizenEntity setName(String name) {
        this.name = name;
        return this;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public CitizenEntity setBirthDate(LocalDate birthDate) {
        this.birthDate = birthDate;
        return this;
    }

    public boolean isActive() {
        return active;
    }

    public CitizenEntity setActive(boolean active) {
        this.active = active;
        return this;
    }
}

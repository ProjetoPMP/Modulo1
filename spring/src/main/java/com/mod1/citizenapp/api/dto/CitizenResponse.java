package com.mod1.citizenapp.api.dto;

import java.time.LocalDate;

public class CitizenResponse {

    private Long id;
    private String name;
    private LocalDate birthDate;
    private boolean active;

    public CitizenResponse() {
    }

    public CitizenResponse(Long id, String name, LocalDate birthDate, boolean active) {
        this.id = id;
        this.name = name;
        this.birthDate = birthDate;
        this.active = active;
    }

    public Long getId() {
        return id;
    }

    public CitizenResponse setId(Long id) {
        this.id = id;
        return this;
    }

    public String getName() {
        return name;
    }

    public CitizenResponse setName(String name) {
        this.name = name;
        return this;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public CitizenResponse setBirthDate(LocalDate birthDate) {
        this.birthDate = birthDate;
        return this;
    }

    public boolean isActive() {
        return active;
    }

    public CitizenResponse setActive(boolean active) {
        this.active = active;
        return this;
    }
}

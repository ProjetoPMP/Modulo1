package com.mod1.citizen.model;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@Builder
public class Citizen {
    private Long id;
    private String name;
    private LocalDate birthDate;
    private boolean active;
}

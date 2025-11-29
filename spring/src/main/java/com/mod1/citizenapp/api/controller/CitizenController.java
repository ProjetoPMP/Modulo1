package com.mod1.citizenapp.api.controller;

import com.mod1.citizenapp.api.dto.CitizenRequest;
import com.mod1.citizenapp.api.dto.CitizenResponse;
import com.mod1.citizenapp.application.service.CitizenService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/v1/citizens")
@RequiredArgsConstructor
public class CitizenController {

    private final CitizenService citizenService;

    @PostMapping
    public ResponseEntity<CitizenResponse> create(@Valid @RequestBody CitizenRequest request) {
        CitizenResponse response = citizenService.create(request);
        return ResponseEntity
                .created(URI.create("/api/v1/citizens/" + response.getId()))
                .body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CitizenResponse> findById(@PathVariable(name = "id") Long id) {
        return ResponseEntity.ok(citizenService.findById(id));
    }

    @GetMapping
    public ResponseEntity<List<CitizenResponse>> listActive(
            @RequestParam(name = "page", defaultValue = "0") int page) {
        return ResponseEntity.ok(citizenService.listActive(page));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CitizenResponse> update(
            @PathVariable(name = "id") Long id,
            @Valid @RequestBody CitizenRequest request) {
        return ResponseEntity.ok(citizenService.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable(name = "id") Long id) {
        citizenService.delete(id);
        return ResponseEntity.noContent().build();
    }
}

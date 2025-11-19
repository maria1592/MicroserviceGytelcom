/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/SpringFramework/RestController.java to edit this template
 */
package com.gytelcom.installations.controller;

import com.gytelcom.installations.repository.InstallationTypeRepository;
import com.gytelcom.installations.entities.InstallationType;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import java.net.URI;
/**
 *
 * @author hp
 */
@RestController
@RequestMapping("/installationType")
public class InstallationTypeController {

    @Autowired
    private InstallationTypeRepository installationTypeRepository;

    @GetMapping()
    public List<InstallationType> list() {
        return (List<InstallationType>) installationTypeRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity get(@PathVariable Long id) {
        Optional<InstallationType> optional = installationTypeRepository.findById(id);

        if (optional.isPresent()) {
            return ResponseEntity.ok(optional.get());
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("No existe InstallationType con id: " + id);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> put(@PathVariable Long id, @RequestBody InstallationType input) {
        Optional<InstallationType> optional = installationTypeRepository.findById(id);

        if (optional.isPresent()) {
            InstallationType existing = optional.get();

            existing.setDescripcion(input.getDescripcion());
            existing.setCode(input.getCode());
            existing.setCost(input.getCost());

            InstallationType updated = installationTypeRepository.save(existing);
            return ResponseEntity.ok(updated);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("No existe InstallationType con id: " + id);
        }
    }

    @PostMapping
    public ResponseEntity<?> post(@RequestBody InstallationType input) {
        input.setId(null); // forzar creación de nueva fila
        InstallationType saved = installationTypeRepository.save(input);
        return ResponseEntity
                .created(URI.create("/installationType/" + saved.getId()))
                .body(saved);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Optional<InstallationType> optional = installationTypeRepository.findById(id);

        if (optional.isPresent()) {
            installationTypeRepository.deleteById(id);
            return ResponseEntity.ok("InstallationType eliminado con éxito.");
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("No existe InstallationType con id: " + id);
        }
    }

}

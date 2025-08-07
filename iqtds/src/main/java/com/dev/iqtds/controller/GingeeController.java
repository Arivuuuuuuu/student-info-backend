package com.dev.iqtds.controller;


import com.dev.iqtds.models.GingeeModel;
import com.dev.iqtds.services.GingeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/gingee")
@CrossOrigin(origins = "http://localhost:3000")
public class GingeeController {

    @Autowired
    private GingeeService service;

    @PostMapping
    public ResponseEntity<GingeeModel> create(@RequestBody GingeeModel model) {
        return ResponseEntity.ok(service.save(model));
    }

    @GetMapping
    public ResponseEntity<List<GingeeModel>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<GingeeModel> getById(@PathVariable Long id) {
        Optional<GingeeModel> result = service.getById(id);
        return result.map(ResponseEntity::ok)
                     .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<GingeeModel> update(@PathVariable Long id, @RequestBody GingeeModel updatedModel) {
        return service.getById(id).map(existing -> {
            existing.setPlaces(updatedModel.getPlaces());
            existing.setRating(updatedModel.getRating());
            existing.setResult(updatedModel.getResult());
            return ResponseEntity.ok(service.save(existing));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (service.getById(id).isPresent()) {
            service.deleteById(id);
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}


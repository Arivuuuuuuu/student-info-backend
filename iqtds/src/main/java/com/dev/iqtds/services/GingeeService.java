package com.dev.iqtds.services;


import com.dev.iqtds.models.GingeeModel;
import com.dev.iqtds.repositories.GingeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class GingeeService {

    @Autowired
    private GingeeRepository repository;

    // Create or Update
    public GingeeModel save(GingeeModel model) {
        return repository.save(model);
    }

    // Get all
    public List<GingeeModel> getAll() {
        return repository.findAll();
    }

    // Get by ID
    public Optional<GingeeModel> getById(Long id) {
        return repository.findById(id);
    }

    // Delete
    public void deleteById(Long id) {
        repository.deleteById(id);
    }
}

package org.example.dgnl_part2.service;

import org.example.dgnl_part2.model.ComponentCategory;
import org.example.dgnl_part2.repository.IComponentCategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ComponentCategoryService {

    @Autowired
    private IComponentCategoryRepository repository;

    public Page<ComponentCategory> getAll(Pageable pageable) {
        return repository.findAll(pageable);
    }

    public List<ComponentCategory> findAll() {
        return repository.findAll();
    }

    public Page<ComponentCategory> search(String keyword, Pageable pageable) {
        return repository.findByNameContainingIgnoreCase(keyword, pageable);
    }

    public ComponentCategory save(ComponentCategory category) {
        return repository.save(category);
    }

    public ComponentCategory findById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
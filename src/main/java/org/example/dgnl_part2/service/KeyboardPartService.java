package org.example.dgnl_part2.service;

import org.example.dgnl_part2.model.KeyboardPart;
import org.example.dgnl_part2.repository.IKeyboardPartRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class KeyboardPartService {
    @Autowired
    private IKeyboardPartRepository repository;

    public Page<KeyboardPart> getAll(Pageable pageable) {
        return repository.findAll(pageable);
    }

    public Page<KeyboardPart> search(String keyword,Pageable pageable) {
        return repository.findByPartNameContainingIgnoreCase(keyword,pageable);
    }
    public KeyboardPart save(KeyboardPart artifact) {
        return repository.save(artifact);
    }
    public KeyboardPart findById(Long id) {
        return repository.findById(id).orElse(null);
    }
    public void delete(Long id) {
        repository.deleteById(id);
    }
}
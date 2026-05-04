package org.example.dgnl_part2.repository;

import org.example.dgnl_part2.model.KeyboardPart;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IKeyboardPartRepository extends JpaRepository<KeyboardPart,Long> {
    Page<KeyboardPart> findByPartNameContainingIgnoreCase(String partName, Pageable pageable);
}

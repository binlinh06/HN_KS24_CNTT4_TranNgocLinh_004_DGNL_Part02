package org.example.dgnl_part2.repository;

import org.example.dgnl_part2.model.ComponentCategory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IComponentCategoryRepository extends JpaRepository<ComponentCategory,Long> {
    Page<ComponentCategory> findByNameContainingIgnoreCase(String name, Pageable pageable);
}

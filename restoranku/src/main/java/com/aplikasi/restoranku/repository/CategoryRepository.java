package com.aplikasi.restoranku.repository;

import com.aplikasi.restoranku.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Integer> {
    List<Category> findByCatNameContainingIgnoreCase(String catName);
    List<Category> findByDeletedAtIsNull();
}

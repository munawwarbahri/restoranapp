package com.aplikasi.restoranku.repository;

import com.aplikasi.restoranku.model.Item;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ItemRepository extends JpaRepository<Item, Integer> {
    List<Item> findByCategoryId(Integer categoryId);
    List<Item> findByIsActiveTrue();
    List<Item> findByItemNameContainingIgnoreCase(String itemName);
    List<Item> findByDeletedAtIsNull();
}

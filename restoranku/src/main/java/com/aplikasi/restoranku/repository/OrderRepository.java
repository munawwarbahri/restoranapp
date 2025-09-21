package com.aplikasi.restoranku.repository;

import com.aplikasi.restoranku.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;



@Repository
public interface OrderRepository extends JpaRepository<Order, Integer> {

}

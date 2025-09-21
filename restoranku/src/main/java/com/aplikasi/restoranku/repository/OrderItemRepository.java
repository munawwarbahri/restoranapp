package com.aplikasi.restoranku.repository;

import com.aplikasi.restoranku.model.Item;
import com.aplikasi.restoranku.model.Order;
import com.aplikasi.restoranku.model.OrderItem;
import com.aplikasi.restoranku.model.OrderStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderItemRepository extends JpaRepository<OrderItem, Integer> {
    List<OrderItem> findByOrder(Order order);
    List<OrderItem> findByMenuItemId(Integer menuItemId);
}

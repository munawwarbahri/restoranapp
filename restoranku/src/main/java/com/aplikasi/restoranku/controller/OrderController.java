package com.aplikasi.restoranku.controller;

import com.aplikasi.restoranku.dto.request.OrderRequestDTO;
import com.aplikasi.restoranku.dto.response.ApiResponseDTO;
import com.aplikasi.restoranku.dto.response.OrderResponseDTO;
import com.aplikasi.restoranku.service.OrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponseDTO<OrderResponseDTO>> getOrderById(@PathVariable Integer id) {

        OrderResponseDTO responseDTO = orderService.getOrderById(id);
        return ResponseEntity.ok(ApiResponseDTO.success(responseDTO));
    }

    @PostMapping
    public ResponseEntity<ApiResponseDTO<OrderResponseDTO>> createOrder(@RequestBody OrderRequestDTO orderRequest) {

        OrderResponseDTO createdOrder = orderService.createOrder(orderRequest);
        return ResponseEntity.ok(ApiResponseDTO.success(createdOrder));
    }

    @GetMapping
    public ResponseEntity<ApiResponseDTO<List<OrderResponseDTO>>> getAllOrders() {
        List<OrderResponseDTO> orders = orderService.getAllOrders();
        return ResponseEntity.ok(ApiResponseDTO.success(orders));
    }
}

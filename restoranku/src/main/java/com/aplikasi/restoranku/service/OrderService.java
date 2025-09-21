package com.aplikasi.restoranku.service;

import com.aplikasi.restoranku.dto.request.OrderItemRequestDTO;
import com.aplikasi.restoranku.dto.request.OrderRequestDTO;
import com.aplikasi.restoranku.dto.response.OrderResponseDTO;
import com.aplikasi.restoranku.dto.response.OrderItemResponseDTO;
import com.aplikasi.restoranku.model.Order;
import com.aplikasi.restoranku.model.OrderItem;
import com.aplikasi.restoranku.model.OrderStatus;
import com.aplikasi.restoranku.repository.OrderRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class OrderService {

    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public List<OrderResponseDTO> getAllOrders() {
        return orderRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public OrderResponseDTO getOrderById(Integer id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Order dengan ID " + id + " tidak ditemukan"));
        return mapToResponse(order);
    }

    private OrderResponseDTO mapToResponse(Order order) {
        return OrderResponseDTO.builder()
                .id(order.getId())
                .tableNumber(order.getTableNumber())
                .customerName(order.getCustomerName())
                .paymentMethod(order.getPaymentMethod())
                .status(order.getStatus())
                .notes(order.getNotes())
                .subtotal(order.getSubtotal())
                .tax(order.getTax())
                .grandTotal(order.getGrandTotal())
                .createdAt(order.getCreatedAt())
                .updatedAt(order.getUpdatedAt())
                .orderItems(mapToOrderItemsResponseDTO(order.getOrderItems()))
                .build();
    }

    public OrderResponseDTO createOrder(OrderRequestDTO orderRequest) {
        Order order = Order.builder()
                .tableNumber(orderRequest.getTableNumber())
                .customerName(orderRequest.getCustomerName())
                .paymentMethod(orderRequest.getPaymentMethod())
                .status(orderRequest.getStatus() != null ? orderRequest.getStatus() : OrderStatus.PENDING)
                .notes(orderRequest.getNotes())
                .tax(BigDecimal.ZERO)
                .orderItems(new ArrayList<>())
                .build();

        List<OrderItem> orderItems = convertToOrderItems(orderRequest.getOrderItems(), order);
        order.setOrderItems(orderItems);

        calculateOrderTotal(order);
        Order savedOrder = orderRepository.save(order);
        return mapToResponse(savedOrder);
    }

    private List<OrderItem> convertToOrderItems(List<OrderItemRequestDTO> orderItemDTOs, Order order) {
        if (orderItemDTOs == null || orderItemDTOs.isEmpty()) {
            return new ArrayList<>();

        }

        return orderItemDTOs.stream()
                .map(dto -> {
                    OrderItem item = new OrderItem();
                    item.setOrder(order);
                    item.setMenuItemId(dto.getMenuItemId());
                    item.setMenuItemName(dto.getMenuItemName());
                    item.setQuantity(dto.getQuantity());
                    item.setPrice(dto.getPrice());
                    item.setTax(dto.getTax());
                    item.setNotes(dto.getNotes());
                    return item;
                })
                .collect(Collectors.toList());
    }


    private void calculateOrderTotal(Order order) {
        if (order.getOrderItems() == null || order.getOrderItems().isEmpty()) {
            order.setSubtotal(BigDecimal.ZERO);
            order.setTax(BigDecimal.ZERO);
            order.setGrandTotal(BigDecimal.ZERO);
            return;
        }

        BigDecimal subtotal = order.getOrderItems().stream()
                .map(item -> item.getPrice().multiply(BigDecimal.valueOf(item.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal tax = order.getOrderItems().stream()
                .map(item -> item.getPrice()
                        .multiply(BigDecimal.valueOf(item.getQuantity()))
                        .multiply(item.getTax().divide(BigDecimal.valueOf(100), 2, BigDecimal.ROUND_HALF_UP)))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        order.setSubtotal(subtotal);
        order.setTax(tax);
        order.setGrandTotal(subtotal.add(tax));

    }

    private List<OrderItemResponseDTO> mapToOrderItemsResponseDTO(List<OrderItem> orderItems) {
        if (orderItems == null) {
            return new ArrayList<>();
        }

        return orderItems.stream()
                .map(item -> com.aplikasi.restoranku.dto.response.OrderItemResponseDTO.builder()
                        .id(item.getId())
                        .menuItemId(item.getMenuItemId())
                        .menuItemName(item.getMenuItemName())
                        .quantity(item.getQuantity())
                        .price(item.getPrice())
                        .tax(item.getTax())
                        .notes(item.getNotes())
                        .build())
                .collect(Collectors.toList());
    }
}
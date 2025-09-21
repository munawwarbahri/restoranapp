package com.aplikasi.restoranku.dto.request;

import com.aplikasi.restoranku.model.OrderStatus;
import com.aplikasi.restoranku.model.PaymentMethod;
import lombok.Data;

import java.util.List;
@Data
public class OrderRequestDTO {
    private Integer tableNumber;
    private String customerName;
    private PaymentMethod paymentMethod;
    private OrderStatus status;
    private String notes;
    private List<OrderItemRequestDTO> orderItems;
}

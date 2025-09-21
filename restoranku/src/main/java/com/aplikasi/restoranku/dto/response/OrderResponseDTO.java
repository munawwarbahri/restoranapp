package com.aplikasi.restoranku.dto.response;

import com.aplikasi.restoranku.model.OrderStatus;
import com.aplikasi.restoranku.model.PaymentMethod;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder

public class OrderResponseDTO {
    private Integer id;
    private Integer tableNumber;
    private String customerName;
    private PaymentMethod paymentMethod;
    private OrderStatus status;
    private String notes;
    private List<OrderItemResponseDTO> orderItems;
    private BigDecimal subtotal;
    private BigDecimal tax;
    private BigDecimal grandTotal;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}

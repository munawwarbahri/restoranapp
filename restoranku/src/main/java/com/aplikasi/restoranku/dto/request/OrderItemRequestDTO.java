package com.aplikasi.restoranku.dto.request;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class OrderItemRequestDTO {
    private Integer menuItemId;
    private String menuItemName;
    private Integer quantity;
    private BigDecimal price;
    private BigDecimal tax;
    private String notes;
}

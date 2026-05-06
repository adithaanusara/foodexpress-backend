package com.foodexpress.backend.dto;

import com.foodexpress.backend.enums.OrderStatus;
import lombok.Data;

@Data
public class UpdateOrderStatusRequest {
    private OrderStatus status;
}

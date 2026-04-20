package com.example.ordersmicroservice.dtos;

import com.example.ordersmicroservice.model.Order;

public class OrderDtos {

    public record OrderResponse(
        Long Id,
        String Customer_Name,
        List<OrderLineResponse> lines
    )

        {
            public static OrderResponse fromEntity (Order o){
                return new OrderResponse(o.getId(),
                        o.getCustomer_Name(),
                        o.getLines());
            }
        }
}

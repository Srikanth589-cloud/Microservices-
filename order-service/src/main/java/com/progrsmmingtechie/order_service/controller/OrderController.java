package com.progrsmmingtechie.order_service.controller;

import com.progrsmmingtechie.order_service.OrderServiceApplication;
import com.progrsmmingtechie.order_service.dto.OrderRequest;
import com.progrsmmingtechie.order_service.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/order")
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public String placeOrder(@RequestBody OrderRequest orderRequest) {
        orderService.placeOrder(orderRequest);
        return "order placed successfully";
    }
}

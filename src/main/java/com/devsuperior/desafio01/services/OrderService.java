package com.devsuperior.desafio01.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.devsuperior.desafio01.entities.Order;
import com.devsuperior.desafio01.services.ShippingService;

@Service
public class OrderService {

    private ShippingService shippingService;
    private Order order;

    public OrderService(Order order, ShippingService shippingService) {
        this.shippingService = shippingService;
        this.order = order;
    }

    public double total(Order order) {
        return shippingService.shipment(order) - (order.getDiscount() / 100 * order.getBasic());
    }
}

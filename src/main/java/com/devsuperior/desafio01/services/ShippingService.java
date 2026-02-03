package com.devsuperior.desafio01.services;

import org.springframework.stereotype.Service;
import com.devsuperior.desafio01.entities.Order;

@Service
public class ShippingService {
    public double shipment(Order order) {
        if (order.getBasic() < 100.0) {
            return order.getBasic() + 20;
        } else if (order.getBasic() > 100 && order.getBasic() < 200){
            return order.getBasic() + 12;
        } else {
            return order.getBasic();
        }
    }
}

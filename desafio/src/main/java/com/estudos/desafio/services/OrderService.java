package com.estudos.desafio.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.estudos.desafio.entities.Order;

@Service
public class OrderService {

	@Autowired
	Order order;
	
	@Autowired
	ShippingService shippingService;
	
	public double total(Order order) {
		return order.getBasic() - (order.getBasic() * order.getDiscount() / 100) + shippingService.shipment(order);
	}
}

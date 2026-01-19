package com.estudos.desafio.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.estudos.desafio.entities.Order;

@Service
public class ShippingService {

	@Autowired
	Order order;

	public double shipment(Order order) {
		if (order.getBasic() - (order.getBasic() * order.getDiscount() / 100) < 100) {
			return 20.00;
		}
		else if (order.getBasic() - (order.getBasic() * order.getDiscount() / 100) >= 100
				&& order.getBasic() - (order.getBasic() * order.getDiscount() / 100) < 200) {
			return 12.00;
		} 
		else {
			return 0;
		}
	}
}

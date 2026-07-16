package service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import entities.Orders;
import repository.OrderRepository;

@Service
public class OrderService {

	@Autowired
	 OrderRepository orderRepository;
	
	public void storeOrder(Orders orders) {
		
	orderRepository.save(orders);	
	}
}

package com.example.jms.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.jms.model.Order;
import com.example.jms.producer.OrderMessageProducer;

@RequestMapping("/orders")
@RestController
public class OrderController {
	private final OrderMessageProducer producer;
	private final List<Order> orderStore = new ArrayList<>();
	public OrderController(OrderMessageProducer producer) {
		this.producer = producer;
	}
	
	@GetMapping()
	public List<Order> getAllOrders(){
		return orderStore;
	}
	
	@GetMapping("/place/{orderId}")
	public Order placeOrder(@PathVariable String orderId) {
		producer.setOrder(orderId);
		Order order = new Order(orderId, "SapleProduct", 1);
		orderStore.add(order);
		return order;
	}
	
	@PostMapping
	public Order placeOrder1(@RequestBody Order order) {
		orderStore.add(order);
		producer.setOrder(order.getOrderId());
		return order;
	}
}

package com.example.jms.producer;

import org.springframework.jms.core.JmsTemplate;
import org.springframework.stereotype.Service;

@Service
public class OrderMessageProducer {
	private final JmsTemplate jmsTemplate;
	
	public OrderMessageProducer(JmsTemplate jmsTemplate) {
		this.jmsTemplate = jmsTemplate;
	}

	public void setOrder(String orderId) {
		jmsTemplate.convertAndSend("order-queue","Orderplaced successfully. OrderId = "+orderId);
		System.out.println("Message sent to order-queue");
	}
}

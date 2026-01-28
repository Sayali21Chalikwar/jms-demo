package com.example.jms.consumer;

import org.springframework.jms.annotation.JmsListener;
import org.springframework.stereotype.Component;

@Component
public class OrderMessageConsumer {
	@JmsListener(destination = "order-queue")
	public void receiveMessage(String msg) {
		System.out.println("Notifiction service received messag.");
		System.out.println(msg);
		
		System.out.println("Email / SMS sent to customer.");
	}
	

}

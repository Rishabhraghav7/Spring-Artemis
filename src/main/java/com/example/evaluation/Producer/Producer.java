package com.example.evaluation.Producer;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.stereotype.Component;

import com.example.evaluation.Model.OrdersDTO;

@Component
public class Producer {

	private JmsTemplate jmsTemplate;
public Producer(JmsTemplate jmsTemplate) {
	this.jmsTemplate=jmsTemplate;
}
	@Value("${queue.name}")
	String queueName;
	public void send(OrdersDTO orders) {
		jmsTemplate.convertAndSend(queueName, orders);
	}
}

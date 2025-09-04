package com.lgastaldi3.PortfolioManagerLG;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class PortfolioManagerLgApplication {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(PortfolioManagerLgApplication.class, args);
		var orderService = context.getBean(OrderService.class);
		orderService.placeOrder();
	}

}

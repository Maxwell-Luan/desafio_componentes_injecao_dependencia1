package com.estudos.desafio;

import java.util.Locale;
import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.estudos.desafio.entities.Order;
import com.estudos.desafio.services.OrderService;

@SpringBootApplication
public class DesafioApplication implements CommandLineRunner{

	@Autowired
	OrderService orderService;
	
	public static void main(String[] args) {
		SpringApplication.run(DesafioApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		int code = sc.nextInt();
		double basic = sc.nextDouble();
		double discount = sc.nextDouble();
		
		Order order = new Order(code, basic, discount);
		
		double total = orderService.total(order);
		
		System.out.printf("Pedido código %d%nValor total: R$%.2f", order.getCode(), total);
	}

}

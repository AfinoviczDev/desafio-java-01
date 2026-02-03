package com.devsuperior.desafio01;

import com.devsuperior.desafio01.entities.Order;
import com.devsuperior.desafio01.services.ShippingService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cglib.core.Local;
import org.springframework.context.annotation.ComponentScan;
import com.devsuperior.desafio01.services.OrderService;

import java.util.Locale;
import java.util.Scanner;

@SpringBootApplication
@ComponentScan({"com.devsuperior"})
public class Desafio01Application implements CommandLineRunner {

    public static void main(String[] args) {
		SpringApplication.run(Desafio01Application.class, args);
	}

    @Override
    public void run(String... args) throws Exception {

        Locale.setDefault(Locale.US);

        ShippingService shippingService = new ShippingService();
        Order order = new Order();
        OrderService orderService = new OrderService(order, shippingService);


        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o número do pedido: ");
        order.setCode(sc.nextInt());
        System.out.println("Digite o valor básico do pedido: ");
        order.setBasic(sc.nextDouble());
        System.out.println("Digite o valor de desconto do pedido: ");
        order.setDiscount(sc.nextDouble());

        System.out.println("Pedido código: " +order.getCode());
        System.out.println("Valor toal: R$" +orderService.total(order));

        sc.close();
    }
}

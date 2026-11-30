package org.example.commandservice;

import org.example.commandservice.entity.Commande;
import org.example.commandservice.entity.ProductItem;
import org.example.commandservice.repository.CommandeRepository;
import org.example.commandservice.repository.ProductItemRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
@EnableFeignClients
public class CommandServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(CommandServiceApplication.class, args);
    }

    @Bean
    CommandLineRunner start(CommandeRepository commandeRepository, ProductItemRepository productItemRepository) {
        return args -> {
            Commande commande = Commande.builder()
                    .date(new java.util.Date())
                    .idClient(1L)
                    .build();
            Commande savedCommande = commandeRepository.save(commande);

            ProductItem item1 = ProductItem.builder()
                    .productId(1L)
                    .quantity(2)
                    .price(850.0)
                    .commande(savedCommande)
                    .build();

            ProductItem item2 = ProductItem.builder()
                    .productId(2L)
                    .quantity(1)
                    .price(1200.0)
                    .commande(savedCommande)
                    .build();

            productItemRepository.save(item1);
            productItemRepository.save(item2);
            System.out.println("Data initialized successfully.");
        };
    }

}

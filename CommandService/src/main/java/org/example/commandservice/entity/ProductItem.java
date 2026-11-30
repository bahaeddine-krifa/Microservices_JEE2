package org.example.commandservice.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;
import org.example.commandservice.model.Product;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ProductItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @JsonIgnore
    private long productId;
    private int quantity;
    private double price;
    @Transient
    private Product product;
    @ManyToOne
    @JsonIgnore
    private Commande commande;
}

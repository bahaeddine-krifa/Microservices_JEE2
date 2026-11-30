package org.example.commandservice.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;
import org.example.commandservice.model.Client;

import java.util.Date;
import java.util.List;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Commande {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Date date;
    @JsonIgnore
    private Long idClient;
    @Transient
    private Client client;
    @OneToMany(mappedBy = "commande")
    private List<ProductItem> productItems;
}

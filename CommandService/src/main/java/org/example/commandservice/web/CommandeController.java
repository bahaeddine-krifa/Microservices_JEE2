package org.example.commandservice.web;

import lombok.AllArgsConstructor;
import org.example.commandservice.entity.Commande;
import org.example.commandservice.feign.ClientRestClient;
import org.example.commandservice.feign.ProduitRestClient;
import org.example.commandservice.model.Client;
import org.example.commandservice.model.Product;
import org.example.commandservice.repository.CommandeRepository;
import org.example.commandservice.repository.ProductItemRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
public class CommandeController {
    private final CommandeRepository commandeRepository;
    private final ProduitRestClient produitRestClient;
    private final ClientRestClient clientRestClient;

    @GetMapping("/commandes/{id}")
    public ResponseEntity<Commande> getCommandeDetails(@PathVariable Long id) {
        Commande commande = commandeRepository.findById(id).orElse(null);

        if (commande == null) {
            return ResponseEntity.notFound().build();
        }

        // Fetch the client details using Feign client
        Client client = clientRestClient.findClientById(commande.getIdClient());
        commande.setClient(client);

        commande.getProductItems().forEach(item -> {
            // Fetch the product details using Feign client
            Product product = produitRestClient.findProduitById(item.getProductId());

            item.setProduct(product);

        });

        return ResponseEntity.ok(commande);
    }

}

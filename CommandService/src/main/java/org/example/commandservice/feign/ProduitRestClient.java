package org.example.commandservice.feign;

import org.example.commandservice.model.Product;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "ProductService")
public interface ProduitRestClient {

    @GetMapping("/products/{idProduit}")
    Product findProduitById(@PathVariable Long idProduit);
}

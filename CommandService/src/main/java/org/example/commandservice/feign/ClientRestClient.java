package org.example.commandservice.feign;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.example.commandservice.model.Client;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "ClientService")
public interface ClientRestClient {

    @GetMapping("/clients/{idClient}")
    @CircuitBreaker(name = "clientService", fallbackMethod = "getDefaultClient")
    Client findClientById(@PathVariable Long idClient);

    default Client getDefaultClient(Long id, Exception exception){
        Client defaultClient = new Client();
        defaultClient.setId(id);
        defaultClient.setName("Default Client");
        defaultClient.setEmail("not disponible");
        return defaultClient;
    }
}

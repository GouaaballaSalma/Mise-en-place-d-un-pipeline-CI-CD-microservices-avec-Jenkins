package com.example.client;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/clients")
public class ClientController {

    private List<Map<String, Object>> clients = new ArrayList<>();
    private Long idCounter = 1L;

    public ClientController() {
        // Données initiales
        Map<String, Object> client1 = new HashMap<>();
        client1.put("id", idCounter++);
        client1.put("name", "Jean Dupont");
        client1.put("email", "jean.dupont@example.com");
        clients.add(client1);

        Map<String, Object> client2 = new HashMap<>();
        client2.put("id", idCounter++);
        client2.put("name", "Marie Martin");
        client2.put("email", "marie.martin@example.com");
        clients.add(client2);
    }

    @GetMapping
    public List<Map<String, Object>> getAllClients() {
        return clients;
    }

    @GetMapping("/{id}")
    public Map<String, Object> getClientById(@PathVariable Long id) {
        return clients.stream()
                .filter(client -> client.get("id").equals(id))
                .findFirst()
                .orElse(null);
    }

    @PostMapping
    public Map<String, Object> createClient(@RequestBody Map<String, Object> client) {
        client.put("id", idCounter++);
        clients.add(client);
        return client;
    }

    @DeleteMapping("/{id}")
    public void deleteClient(@PathVariable Long id) {
        clients.removeIf(client -> client.get("id").equals(id));
    }
}

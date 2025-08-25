package com.jetbrains.test.demospringjpaaot.client;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@RestController
@RequestMapping("/api/client")
class ClientController {

    private final ClientService clientService;

    ClientController(ClientService clientService) {
        this.clientService = clientService;
    }

    @GetMapping("all")
    public ResponseEntity<List<Client>> findAll() {
        return ResponseEntity.ok(clientService.findAll());
    }

    @GetMapping("findByEmail")
    public ResponseEntity<Client> getClientByEmail(@RequestParam("email") String email) {
        Client byEmail = clientService.findByEmail(email);
        return byEmail == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(byEmail);
    }

}

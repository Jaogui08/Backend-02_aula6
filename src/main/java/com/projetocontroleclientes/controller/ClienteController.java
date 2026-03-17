package com.projetocontroleclientes.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.projetocontroleclientes.entity.Cliente;
import com.projetocontroleclientes.service.ClienteService;

@RestController
@RequestMapping("/client")
public class ClienteController {
    private final ClienteService clienteService;

	public ClienteController(ClienteService clienteService) {
		this.clienteService = clienteService;
	}
	
	@GetMapping("/")
	public ResponseEntity<List<Cliente>> findAllClients() {
		List<Cliente> clients = clienteService.findAllClients();
		return ResponseEntity.ok(clients);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Cliente> findClientById(@PathVariable Long id) {
		Cliente client = clienteService.findClientById(id);
		if (client != null) {
			return ResponseEntity.ok(client);
		} else {
			return ResponseEntity.notFound().build();
		}
	}
	
	@PostMapping("/")
	public ResponseEntity<Cliente> saveClient(@RequestBody Cliente cliente) {
		Cliente saveClient = clienteService.saveClient(cliente);
		return ResponseEntity.status(HttpStatus.CREATED).body(saveClient);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<Cliente> updateClient(@RequestBody Cliente cliente, @PathVariable Long id) {
		Cliente updClient = clienteService.updateClient(id, cliente);
		if (updClient != null) {
			return ResponseEntity.ok(updClient);
		} else {
			return ResponseEntity.notFound().build();
		}
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Cliente> deleteClient(@PathVariable Long id) {
		boolean delClient = clienteService.deleteClient(id);
		if (delClient) {
			return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
		} else {
			return ResponseEntity.notFound().build();
		}
	}
}

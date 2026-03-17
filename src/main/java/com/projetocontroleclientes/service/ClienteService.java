package com.projetocontroleclientes.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import com.projetocontroleclientes.entity.Cliente;
import com.projetocontroleclientes.repository.ClienteRepository;

@Service
public class ClienteService {
	private final ClienteRepository clienteRepository;

	public ClienteService(ClienteRepository clienteRepository) {
		this.clienteRepository = clienteRepository;
	}
	
	public List<Cliente> findAllClients() {
		return clienteRepository.findAll();
	}
	
	public Cliente findClientById(Long id) {
		Optional<Cliente> existClient = clienteRepository.findById(id);
		return existClient.orElse(null);
	}
	
	public Cliente saveClient(Cliente cliente) {
		return clienteRepository.save(cliente);
	}
	
	public Cliente updateClient(Long id, Cliente cliente) {
		Optional<Cliente> existClient = clienteRepository.findById(id);
		if (existClient.isPresent()) {
			Cliente updClient = existClient.get();
			BeanUtils.copyProperties(cliente, updClient, "id");
			return clienteRepository.save(updClient);
		}
		return null;
	}
	
	public boolean deleteClient(Long id) {
		Optional<Cliente> existClient = clienteRepository.findById(id);
		if (existClient.isPresent()) {
			clienteRepository.deleteById(id);
			return true;
		}
		return false;
	}
}

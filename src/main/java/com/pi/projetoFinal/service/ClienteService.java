package com.pi.projetoFinal.service;

import java.util.List;

import com.pi.projetoFinal.dto.ClienteRequest;
import com.pi.projetoFinal.dto.ClienteResponse;
import com.pi.projetoFinal.model.Cliente;
import com.pi.projetoFinal.repository.ClienteRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
public class ClienteService {

    private final ClienteRepository repository;

    public ClienteService(ClienteRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public ClienteResponse criar(ClienteRequest req) {
        if (repository.existsByEmail(req.email())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "E-mail já cadastrado");
        }
        if (repository.existsByCpf(req.cpf())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "CPF já cadastrado");
        }
        Cliente cliente = new Cliente();
        copiar(req, cliente);
        return toResponse(repository.save(cliente));
    }

    @Transactional(readOnly = true)
    public List<ClienteResponse> listar() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public ClienteResponse buscar(Long id) {
        return toResponse(obter(id));
    }

    @Transactional
    public ClienteResponse atualizar(Long id, ClienteRequest req) {
        Cliente cliente = obter(id);
        if (repository.existsByEmailAndIdNot(req.email(), id)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "E-mail já cadastrado");
        }
        if (repository.existsByCpfAndIdNot(req.cpf(), id)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "CPF já cadastrado");
        }
        copiar(req, cliente);
        return toResponse(repository.save(cliente));
    }

    @Transactional
    public void excluir(Long id) {
        repository.delete(obter(id));
    }

    private Cliente obter(Long id) {
        return repository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Cliente não encontrado"));
    }

    private void copiar(ClienteRequest req, Cliente cliente) {
        cliente.setNome(req.nome());
        cliente.setEmail(req.email());
        cliente.setCpf(req.cpf());
        cliente.setTelefone(req.telefone());
    }

    private ClienteResponse toResponse(Cliente c) {
        return new ClienteResponse(c.getId(), c.getNome(), c.getEmail(), c.getCpf(), c.getTelefone());
    }
}

package com.pi.projetoFinal.service;

import java.util.List;
import java.util.Optional;

import com.pi.projetoFinal.model.Fornecedor;
import com.pi.projetoFinal.repository.FornecedorRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class FornecedorService {

    private final FornecedorRepository repository;

    public FornecedorService(FornecedorRepository repository) {
        this.repository = repository;
    }

    public List<Fornecedor> listarTodos() {
        return repository.findAll();
    }

    public Optional<Fornecedor> buscarPorId(Long id) {
        return repository.findById(id);
    }

    public List<Fornecedor> buscarPorNome(String nome) {
        return repository.findByNomeContainingIgnoreCase(nome);
    }

    @Transactional
    public Fornecedor criar(Fornecedor fornecedor) {
        fornecedor.setId(null);
        return repository.save(fornecedor);
    }

    @Transactional
    public Optional<Fornecedor> atualizar(Long id, Fornecedor dadosAtualizados) {
        return repository.findById(id).map(existente -> {
            existente.setNome(dadosAtualizados.getNome());
            existente.setEmail(dadosAtualizados.getEmail());
            existente.setTelefone(dadosAtualizados.getTelefone());
            return repository.save(existente);
        });
    }

    @Transactional
    public boolean deletar(Long id) {
        if (!repository.existsById(id)) {
            return false;
        }
        repository.deleteById(id);
        return true;
    }
}

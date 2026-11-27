package com.pi.projetoFinal.service;

import java.util.List;
import java.util.Optional;

import com.pi.projetoFinal.model.Material;
import com.pi.projetoFinal.repository.MaterialRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class MaterialService {

    private final MaterialRepository repository;

    public MaterialService(MaterialRepository repository) {
        this.repository = repository;
    }

    public List<Material> listarTodos() {
        return repository.findAll();
    }

    public Optional<Material> buscarPorId(Long id) {
        return repository.findById(id);
    }

    public List<Material> buscarPorNome(String nome) {
        return repository.findByNomeContainingIgnoreCase(nome);
    }

    @Transactional
    public Material criar(Material material) {
        material.setId(null);
        return repository.save(material);
    }

    @Transactional
    public Optional<Material> atualizar(Long id, Material dadosAtualizados) {
        return repository.findById(id).map(existente -> {
            existente.setNome(dadosAtualizados.getNome());
            existente.setUnidadeMedida(dadosAtualizados.getUnidadeMedida());
            existente.setQuantidade(dadosAtualizados.getQuantidade());
            existente.setPrecoUnitario(dadosAtualizados.getPrecoUnitario());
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

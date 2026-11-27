package com.pi.projetoFinal.service;

import java.util.List;
import java.util.Optional;

import com.pi.projetoFinal.model.Produto;
import com.pi.projetoFinal.repository.ProdutoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ProdutoService {

    private final ProdutoRepository repository;

    public ProdutoService(ProdutoRepository repository) {
        this.repository = repository;
    }

    public List<Produto> listarTodos() {
        return repository.findAll();
    }

    public Optional<Produto> buscarPorId(Long id) {
        return repository.findById(id);
    }

    public List<Produto> buscarPorNome(String nome) {
        return repository.findByNomeContainingIgnoreCase(nome);
    }

    @Transactional
    public Produto criar(Produto produto) {
        produto.setId(null);
        return repository.save(produto);
    }

    @Transactional
    public Optional<Produto> atualizar(Long id, Produto dadosAtualizados) {
        return repository.findById(id).map(existente -> {
            existente.setNome(dadosAtualizados.getNome());
            existente.setDescricao(dadosAtualizados.getDescricao());
            existente.setPreco(dadosAtualizados.getPreco());
            existente.setQuantidadeEstoque(dadosAtualizados.getQuantidadeEstoque());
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

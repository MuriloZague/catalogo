package br.com.fatec.catalogo.services;

import br.com.fatec.catalogo.models.ProdutoModel;
import br.com.fatec.catalogo.repositories.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ProdutoService {

    @Autowired
    private ProdutoRepository repository;

    public List<ProdutoModel> listarTodos() {
        return repository.findAll();
    }

    public List<ProdutoModel> listarHistoricoPorAtualizacao() {
        return repository.findAllByOrderByDataAtualizacaoDesc();
    }

    // Resolve o Desafio 1
    public List<ProdutoModel> listarPorNome(String nome) {
        return repository.findByNomeContainingIgnoreCase(nome);
    }

    public ProdutoModel buscarPorId(long id) {
        return repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Produto não encontrado: " + id));
    }

    public List<ProdutoModel> listarPorCategoria(Long idCategoria) {
        return repository.findByCategoriaIdCategoria(idCategoria);
    }

    // Resolve o Desafio 2
    @Transactional
    public ProdutoModel salvar(ProdutoModel produto) {
        if (produto.getQuantidade() == null) {
            throw new IllegalArgumentException("A quantidade em estoque é obrigatória.");
        }
        if (produto.getQuantidade() < 0) {
            throw new IllegalArgumentException("A quantidade não pode ser negativa.");
        }

        if (produto.getIdProduto() == 0 && repository.existsByNome(produto.getNome())) {
            throw new RuntimeException("Já existe um produto com este nome.");
        }

        return repository.save(produto);
    }

    @Transactional
    public void excluir(long id) {
        repository.deleteById(id);
    }
}
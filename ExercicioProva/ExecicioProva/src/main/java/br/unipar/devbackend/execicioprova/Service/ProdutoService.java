package br.unipar.devbackend.execicioprova.Service;

import br.unipar.devbackend.execicioprova.Model.Produto;
import br.unipar.devbackend.execicioprova.Repository.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProdutoService {
    @Autowired
    private ProdutoRepository repository;

    public List<Produto> listarTodos() {
        return repository.findAll();
    }

    public Optional<Produto> buscarPorId(Long id) {
        return repository.findById(Math.toIntExact(id));
    }

    public Produto salvar(Produto produto) {
        return repository.save(produto);
    }

    public Produto atualizar(Long id, Produto produto) {
        if (repository.existsById(Math.toIntExact(id))) {
            produto.setId(id);
            return repository.save(produto);
        }
        return null;
    }

    public void deletar(Long id) {
        repository.deleteById(Math.toIntExact(id));
    }
}

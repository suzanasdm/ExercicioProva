package br.unipar.devbackend.execicioprova.Repository;

import br.unipar.devbackend.execicioprova.Model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProdutoRepository  extends JpaRepository<Produto, Integer> {
}

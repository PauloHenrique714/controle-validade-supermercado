package br.com.controlevalidade.repository;

import br.com.controlevalidade.entity.Produto;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {

    boolean existsByCodigoIgnoreCase(String codigo);

    List<Produto> findAllByOrderByDataValidadeAsc();
}

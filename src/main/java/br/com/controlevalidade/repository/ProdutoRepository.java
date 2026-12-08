
package br.com.controlevalidade.repository;

import br.com.controlevalidade.entity.Produto;
import java.time.LocalDate;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {

    boolean existsByCodigoIgnoreCase(String codigo);

    List<Produto> findAllByOrderByDataValidadeAsc();

    List<Produto> findAllByDataValidadeBeforeOrderByDataValidadeAsc(
            LocalDate data);

    List<Produto> findAllByDataValidadeBetweenOrderByDataValidadeAsc(
            LocalDate inicio, LocalDate fim);

    List<Produto> findAllByDataValidadeAfterOrderByDataValidadeAsc(
            LocalDate data);

    long countByDataValidadeBefore(LocalDate data);

    long countByDataValidadeBetween(LocalDate inicio, LocalDate fim);

    long countByDataValidadeAfter(LocalDate data);
}

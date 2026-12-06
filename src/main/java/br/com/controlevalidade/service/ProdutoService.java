package br.com.controlevalidade.service;

import br.com.controlevalidade.entity.Situacao;
import br.com.controlevalidade.entity.Produto;
import br.com.controlevalidade.repository.ProdutoRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class ProdutoService {

    private final ProdutoRepository repository;

    public ProdutoService(ProdutoRepository repository) {
        this.repository = repository;
    }

    public void salvar(Produto produto) {
        repository.save(produto);
    }

    public boolean codigoJaExiste(String codigo) {
        return repository.existsByCodigoIgnoreCase(codigo);
    }

    public long total() {
        return repository.count();
    }

    /** Todos os produtos, dos que vencem primeiro para os que vencem depois. */
    public List<Produto> listar() {
        return repository.findAllByOrderByDataValidadeAsc();
    }

    public boolean excluir(Long id) {
        if (!repository.existsById(id)) {
            return false;
        }
        repository.deleteById(id);
        return true;
    }

    /** Lista filtrando por situação; sem filtro (null), devolve todos. */
    public List<Produto> listar(Situacao situacao) {
        if (situacao == null) {
            return listar();
        }
        return listar().stream().filter(p -> p.getSituacao() == situacao).toList();
    }

    public long contar(Situacao situacao) {
        return listar().stream().filter(p -> p.getSituacao() == situacao).count();
    }
}

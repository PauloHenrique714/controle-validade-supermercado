package br.com.controlevalidade.service;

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
}

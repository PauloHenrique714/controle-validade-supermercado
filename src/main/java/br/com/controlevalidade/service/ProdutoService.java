package br.com.controlevalidade.service;

import br.com.controlevalidade.entity.Produto;
import br.com.controlevalidade.repository.ProdutoRepository;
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
}

package br.com.controlevalidade.controller;

import br.com.controlevalidade.entity.Produto;
import br.com.controlevalidade.entity.Situacao;
import br.com.controlevalidade.service.ProdutoService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/produtos")
public class ProdutoController {

    private final ProdutoService service;

    public ProdutoController(ProdutoService service) {
        this.service = service;
    }

    /** Impede que o formulário envie um "id" e altere um registro existente. */
    @InitBinder
    public void protegerId(WebDataBinder binder) {
        binder.setDisallowedFields("id");
    }

    @GetMapping
    public String pagina(@RequestParam(required = false) Situacao situacao, Model model) {
        if (!model.containsAttribute("produto")) {
            model.addAttribute("produto", new Produto());
        }
        carregarTabela(model, situacao);
        return "produtos";
    }

    @PostMapping
    public String salvar(@Valid @ModelAttribute("produto") Produto produto, BindingResult result,
                         Model model, RedirectAttributes redirect) {
        if (!result.hasFieldErrors("codigo") && service.codigoJaExiste(produto.getCodigo())) {
            result.rejectValue("codigo", "duplicado", "Já existe um produto cadastrado com este código.");
        }
        if (result.hasErrors()) {
            model.addAttribute("erro", "Não foi possível cadastrar o produto. Corrija os campos destacados.");
            carregarTabela(model, null);
            return "produtos";
        }
        service.salvar(produto);
        redirect.addFlashAttribute("sucesso", "Produto cadastrado com sucesso.");
        return "redirect:/produtos";
    }

    @PostMapping("/{id}/excluir")
    public String excluir(@PathVariable Long id, RedirectAttributes redirect) {
        if (service.excluir(id)) {
            redirect.addFlashAttribute("sucesso", "Produto excluído com sucesso.");
        } else {
            redirect.addFlashAttribute("erro", "Produto não encontrado. Ele pode já ter sido excluído.");
        }
        return "redirect:/produtos";
    }

    private void carregarTabela(Model model, Situacao filtro) {
        model.addAttribute("produtos", service.listar(filtro));
        model.addAttribute("filtro", filtro);
        model.addAttribute("situacoes", Situacao.values());
    }
}

package br.com.controlevalidade.controller;

import br.com.controlevalidade.entity.Situacao;
import br.com.controlevalidade.service.ProdutoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PainelController {

    private final ProdutoService service;

    public PainelController(ProdutoService service) {
        this.service = service;
    }

    @GetMapping("/")
    public String painel(Model model) {
        model.addAttribute("total", service.total());
        model.addAttribute("proximos", service.contar(Situacao.PROXIMO));
        model.addAttribute("vencidos", service.contar(Situacao.VENCIDO));
        return "index";
    }
}

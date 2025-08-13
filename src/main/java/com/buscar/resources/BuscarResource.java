package com.buscar.resources;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class BuscarResource {

    // Exibe a página de busca
    @GetMapping("/")
    public String mostrarPaginaDeBusca() {
        return "buscar"; // nome do arquivo buscar.html
    }

    // Recebe o termo e exibe na mesma página
    @PostMapping("/buscaPost")
    public String buscar(@RequestParam("termoBusca") String termoBusca, Model model) {
        model.addAttribute("resultadoBusca", termoBusca);
        return "buscar"; // renderiza buscar.html com o valor
    }
}

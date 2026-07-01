package com.java.atividadeweb05;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class AlunoController {

    @GetMapping("/")
    public String formulario() {
        return "formulario";
    }

    @PostMapping("/resultado")
    public String resultado(Aluno aluno, Model model) {

        model.addAttribute("aluno", aluno);

        return "resultado";
    }
}

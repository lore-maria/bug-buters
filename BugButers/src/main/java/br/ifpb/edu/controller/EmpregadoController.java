package br.ifpb.edu.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import br.ifpb.edu.entity.Empregado;
import br.ifpb.edu.service.EmpregadoService;


@Controller
@RequestMapping("/empregado")
public class EmpregadoController {

    @Autowired
    private EmpregadoService service;

    @GetMapping("/form")
    public String form(Model model) {
        model.addAttribute("empregado", new Empregado());
        return "cadastrarEmpregado";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute Empregado empregado, Model model) {
        if (service.existsByEmail(empregado.getEmail())) {
            model.addAttribute("mensagemErro", "Já existe um empregado com esse email!");
            return "cadastrarEmpregado";
        }
        service.save(empregado);
        model.addAttribute("mensagemSucesso", "Empregado " + empregado.getNome() + " cadastrado com sucesso!");
        return "redirect:/empregado/list";
        
    }

    @GetMapping("/list")
    public String list(Model model) {
        model.addAttribute("empregados", service.listAll());
        return "listarEmpregado";
    }


    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "redirect:/empregado/list";
    }
}

package com.form.Form.controller;

import org.springframework.ui.Model;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
public class FormController {
    @GetMapping("/")
    public String home(){
        return "index";
    }


    @PostMapping("/")
    public String cadastrar(@RequestParam(required = false) String nome,
                            @RequestParam(required = false) String email,
                            @RequestParam(required = false) int idade,
                            Model model){

        model.addAttribute("nome", nome);
        model.addAttribute("email", email);
        model.addAttribute("idade", idade);
        return "sucesso";
    }

}

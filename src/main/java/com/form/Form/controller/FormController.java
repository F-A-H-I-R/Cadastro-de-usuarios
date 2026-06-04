package com.form.Form.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

@Controller
public class FormController {
    @GetMapping("/")
    public String home(){
        return "index";
    }

    @PostMapping("/postado")
    public String cadastrar(@RequestParam String nome,
                            @RequestParam String sobrenome,
                            @RequestParam String data_nas,
                            @RequestParam String email,
                            @RequestParam String cpf){

        if (nome == null || nome.isBlank()
                || sobrenome == null || sobrenome.isBlank()
                || data_nas == null || data_nas.isBlank()
                || email == null || email.isBlank()
                || cpf == null || cpf.isBlank()) {

            throw new IllegalArgumentException("Todos os campos são obrigatórios.");
        }

        try{

            Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/User",
                                                                 "root",
                                                                 "123exemple");

            Statement stt = connection.createStatement();
            stt.executeUpdate(
                    "INSERT INTO usuario (nome, sobrenome, data_nas, email, cpf) " +
                            "VALUES ('" + nome + "', '" + sobrenome + "', '" + data_nas +
                            "', '" + email + "', '" + cpf + "')"
            );

        stt.close();
        connection.close();

        } catch (Exception e){
            System.out.println("ERROR: "+ e.getMessage());
        }

             return "sucesso";
    }
}

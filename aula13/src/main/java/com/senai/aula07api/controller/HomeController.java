package com.senai.aula07api.controller;
import org.springframework.web.bind.annotation.*;
@RestController
public class HomeController {
    @GetMapping("/") public String home(){return "Aula 13 - Computacao em Nuvem - API de Produtos";}
}

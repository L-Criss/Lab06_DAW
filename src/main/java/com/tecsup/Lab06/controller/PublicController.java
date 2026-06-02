package com.tecsup.Lab06.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PublicController {

    @GetMapping("/public/info")
    public String info() {
        return "Sistema de Biblioteca Segura";
    }
}
package com.rian.spring_greetings;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class WelcomeController {

    @GetMapping("/welcome")
    public String welcome() {
        return "Hello World!";
    }

    @GetMapping("/hello/{nome}")
    public String hello(@PathVariable String nome) {
        return "Saudações Jovem Gafanhoto, meu nome é " + nome + ", Seja bem vindo ou bem vinda";
    }
}

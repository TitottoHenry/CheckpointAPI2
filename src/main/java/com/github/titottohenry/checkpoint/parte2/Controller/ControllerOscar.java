package com.github.titottohenry.checkpoint.parte2.Controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
public class ControllerOscar {
    @GetMapping("vencedor/oscar")
    public String vencedor(){
        return ("Uma Batalha Após a outra");
    }
    @GetMapping("brasil")
    public String brasil(){
        return ("O Agente Secreto");
    }


}

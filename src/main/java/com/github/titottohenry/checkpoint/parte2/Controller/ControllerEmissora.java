package com.github.titottohenry.checkpoint.parte2.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
public class ControllerEmissora {
    @GetMapping("globo")
    public String globo() {
        return ("Oscar É Na Globo");
    }
}

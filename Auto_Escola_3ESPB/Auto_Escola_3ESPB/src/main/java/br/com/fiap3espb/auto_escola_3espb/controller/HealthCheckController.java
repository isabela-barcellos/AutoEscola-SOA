package br.com.fiap3espb.auto_escola_3espb.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

//Para o Springboot entender que é uma classe e entender o que é
@RestController //classe controller da api rest
@RequestMapping("/health-check")
public class HealthCheckController {
    @GetMapping //pPegar a informação
    public String healthCheck(){
        return "Verificação de integridade da API da Auto Escola 3ESPB ";
    }
}

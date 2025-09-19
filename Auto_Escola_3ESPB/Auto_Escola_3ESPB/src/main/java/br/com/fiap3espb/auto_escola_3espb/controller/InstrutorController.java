package br.com.fiap3espb.auto_escola_3espb.controller;

import br.com.fiap3espb.auto_escola_3espb.instrutor.DadosCadastroInstrutor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/instrutores")
public class InstrutorController {

    @PostMapping
    public void cdastrarInstrutor(@RequestBody DadosCadastroInstrutor dados){
        System.out.println(dados);
    }
    @GetMapping
    public void listarInstrutores(){

    }
    @PutMapping //ou patch
    //put - permite atualizar vários dados ao meso tempo o patch é um po vez
    public void atualizarInstrutor(){

    }
    @DeleteMapping
    public void excluirInstrutor(){

    }
}

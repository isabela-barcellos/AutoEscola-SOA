package br.com.fiap3espb.auto_escola_3espb.controller;

import br.com.fiap3espb.auto_escola_3espb.instrutor.DadosCadastroInstrutor;
import br.com.fiap3espb.auto_escola_3espb.instrutor.Instrutor;
import br.com.fiap3espb.auto_escola_3espb.instrutor.InstrutorRepository;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/instrutores")
public class InstrutorController {

    @Autowired
    private InstrutorRepository repository; //maneira antiga de se fazer

    @PostMapping
    @Transactional
    //@valid- vai validar os campos que colocamos as validações
    public void cdastrarInstrutor(@RequestBody @Valid DadosCadastroInstrutor dados){
        //System.out.println(dados);
        repository.save(new Instrutor(dados));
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

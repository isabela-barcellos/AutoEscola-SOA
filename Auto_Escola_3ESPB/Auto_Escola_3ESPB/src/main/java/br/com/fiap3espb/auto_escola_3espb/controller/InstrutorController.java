package br.com.fiap3espb.auto_escola_3espb.controller;

import br.com.fiap3espb.auto_escola_3espb.instrutor.DadosCadastroInstrutor;
import br.com.fiap3espb.auto_escola_3espb.instrutor.DadosListagemInstrutor;
import br.com.fiap3espb.auto_escola_3espb.instrutor.Instrutor;
import br.com.fiap3espb.auto_escola_3espb.instrutor.InstrutorRepository;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.*;

import java.util.List;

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
    //pegou o repository e mostra - aula_10
    //@GetMapping
   // //public List<DadosListagemInstrutor> listarInstrutores(){
     //   return repository.findAll().map(DadosListagemInstrutor::new).toList(); //metodo que vem de JPArepository

    //}

    //page - > uma paginação na pagina
    @GetMapping
        public Page<DadosListagemInstrutor> listarInstrutores(@PageableDefault(size = 10,sort = {"nome"}) Pageable paginacao){
        return repository.findAll(paginacao).map(DadosListagemInstrutor::new); //metodo que vem de JPArepository

    }
    @PutMapping //ou patch
    //put - permite atualizar vários dados ao meso tempo o patch é um po vez
    public void atualizarInstrutor(){

    }
    @DeleteMapping
    public void excluirInstrutor(){

    }
}

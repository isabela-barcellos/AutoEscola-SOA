package br.com.fiap3espb.auto_escola_3espb.controller;

import br.com.fiap3espb.auto_escola_3espb.instrutor.*;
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
        return repository.findAllByAtivoTrue(paginacao).map(DadosListagemInstrutor::new); //metodo que vem de JPArepository
        //buscar somente os ativos
    }

    @PutMapping //ou patch
    @Transactional
    //put - permite atualizar vários dados ao meso tempo o patch é um po vez
    public void atualizarInstrutor(@RequestBody @Valid DadosAtualizacaoInstrutor dados){
        Instrutor instrutor = repository.getReferenceById(dados.id());
        instrutor.atualizarInformacoes(dados);


    }
    @DeleteMapping("/{id}")
    @Transactional
    public void excluirInstrutor(@PathVariable Long id){
        Instrutor instrutor = repository.getReferenceById(id);
        instrutor.excluir();

    }
}

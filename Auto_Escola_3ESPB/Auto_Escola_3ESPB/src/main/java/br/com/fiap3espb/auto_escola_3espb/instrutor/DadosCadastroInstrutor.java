package br.com.fiap3espb.auto_escola_3espb.instrutor;

import br.com.fiap3espb.auto_escola_3espb.DadosEndereco.DadosEndereco;
import br.com.fiap3espb.auto_escola_3espb.Especialidde.Especialidade;

//vamos criar uma organização por feature em vez de artefatos como model
public record DadosCadastroInstrutor(
        String nome,
        String email,
        String cnh,
        Especialidade especialidade,
        DadosEndereco endereco) {

}

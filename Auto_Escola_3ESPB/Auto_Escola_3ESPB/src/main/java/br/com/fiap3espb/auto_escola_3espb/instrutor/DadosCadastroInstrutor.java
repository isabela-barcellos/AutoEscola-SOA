package br.com.fiap3espb.auto_escola_3espb.instrutor;

import br.com.fiap3espb.auto_escola_3espb.endereco.DadosEndereco;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

//vamos criar uma organização por feature em vez de artefatos como model
public record DadosCadastroInstrutor(
        @NotBlank
        String nome,
        @NotBlank
        @Email//validando o email
        String email,

        @NotBlank
        String telefone,

        @NotBlank//não pode ser nulo e nem vazio
        @Pattern(regexp = "\\d{9,11}") //validando a número
        String cnh,

        @NotNull
        Especialidade especialidade,
        @NotNull
        @Valid
        DadosEndereco endereco) {

}

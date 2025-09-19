package br.com.fiap3espb.auto_escola_3espb.DadosEndereco;

public record DadosEndereco(
        String logradouro,
        String numero,
        String complemento,
        String bairro,
        String cidade,
        String uf,
        String cep) {
}

package br.com.fiap3espb.auto_escola_3espb.instrutor;

public record DadosListagemInstrutor(
        Long id, //Buscar pelo id também, mandar uma informação util
        String nome,
        String email,
        String cnh,
        Especialidade especialidade) {
    public DadosListagemInstrutor(Instrutor instrutor){
        this(instrutor.getId(),instrutor.getNome(), instrutor.getEmail(), instrutor.getCnh(), instrutor.getEspecialidade());
    }

}

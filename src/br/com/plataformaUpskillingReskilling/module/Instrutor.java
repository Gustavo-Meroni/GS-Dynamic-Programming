package br.com.plataformaUpskillingReskilling.module;

public class Instrutor extends Usuario {

    private String especialidade;
    
    private FilaDuvidas filaDeDuvidas;

    public Instrutor(int id, String cpf, String nome, String email, String senha, String especialidade) {
        super(id, cpf, nome, email, senha, "Instrutor");
        this.especialidade = especialidade;
        this.filaDeDuvidas = new FilaDuvidas(5); 
    }

    public void criarCurso(Curso curso) {
        System.out.println("Instrutor " + getNome() + " criou o curso: " + curso.getTitulo());
    }

    public void publicarModulo(Modulo modulo) {
        System.out.println("Instrutor publicou o módulo: " + modulo.getTitulo());
    }
    
    public void receberDuvida(String duvida) {
        filaDeDuvidas.adicionarDuvida(duvida);
        System.out.println("Nova dúvida recebida na fila.");
    }
    
    public void responderDuvida() {
        String duvidaRespondida = filaDeDuvidas.atenderDuvida();
        System.out.println("Instrutor respondeu: " + duvidaRespondida);
    }
    
    @Override
    public void atualizarPerfil(String novoNome) {
        super.atualizarPerfil(novoNome);
        System.out.println("Perfil do instrutor atualizado: " + novoNome + " | Especialidade: " + this.especialidade);
    }

    public String getEspecialidade() { return especialidade; }
    public void setEspecialidade(String especialidade) { this.especialidade = especialidade; }
}
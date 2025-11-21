package br.com.plataformaUpskillingReskilling.module;

public class Curso {

    private int id;
    private String titulo;
    private String descricao;
    private String nivel;
    private int duracaoHoras;
    
    private NodeModulo inicioModulos; 

    public Curso(int id, String titulo, String descricao, String nivel, int duracaoHoras) {
        this.id = id;
        this.titulo = titulo;
        this.descricao = descricao;
        this.nivel = nivel;
        this.duracaoHoras = duracaoHoras;
        this.inicioModulos = null;
    }

    public void adicionarModulo(Modulo modulo) {
        NodeModulo novoNo = new NodeModulo(modulo);
        
        if (inicioModulos == null) {
            inicioModulos = novoNo;
        } else {
            NodeModulo atual = inicioModulos;
            while (atual.getProximo() != null) {
                atual = atual.getProximo();
            }
            atual.setProximo(novoNo);
        }
    }
    
    public String listarModulos() {
        if (inicioModulos == null) return "Nenhum módulo cadastrado.";
        
        StringBuilder sb = new StringBuilder();
        NodeModulo atual = inicioModulos;
        while (atual != null) {
            sb.append("- ").append(atual.getModulo().getTitulo()).append("\n");
            atual = atual.getProximo();
        }
        return sb.toString();
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    public String getNivel() { return nivel; }
    public void setNivel(String nivel) { this.nivel = nivel; }
    public int getDuracaoHoras() { return duracaoHoras; }
    public void setDuracaoHoras(int duracaoHoras) { this.duracaoHoras = duracaoHoras; }
}
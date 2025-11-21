package br.com.plataformaUpskillingReskilling.module;

public class TrilhaAprendizagem {

    private int id;
    private String nome;
    private double progresso;
    
    private Curso[] cursos;
    private int contadorCursos; 

    public TrilhaAprendizagem(int id, String nome) {
        this.id = id;
        this.nome = nome;
        this.cursos = new Curso[2]; 
        this.contadorCursos = 0;
        this.progresso = 0.0;
    }

    public void adicionarCurso(Curso curso) {
        if (contadorCursos == cursos.length) {
            redimensionarArray();
        }
        cursos[contadorCursos] = curso;
        contadorCursos++;
    }
    
    private void redimensionarArray() {
        System.out.println("--- Array cheio! Redimensionando (Dobrando capacidade)... ---");
        Curso[] novoArray = new Curso[cursos.length * 2];
        for (int i = 0; i < cursos.length; i++) {
            novoArray[i] = cursos[i];
        }
        this.cursos = novoArray;
    }

    public String listarCursosNaTrilha() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < contadorCursos; i++) {
            sb.append(i + 1).append(". ").append(cursos[i].getTitulo()).append("\n");
        }
        return sb.toString();
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public double getProgresso() { return progresso; }
    public void setProgresso(double progresso) { this.progresso = progresso; }
}
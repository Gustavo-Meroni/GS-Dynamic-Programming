package br.com.plataformaUpskillingReskilling.module;

public class Modulo {

    private int id;
    private String titulo;
    private String tipo;
    private String conteudo;

    public Modulo(int id, String titulo, String tipo, String conteudo) {
        this.id = id;
        this.titulo = titulo;
        this.tipo = tipo;
        this.conteudo = conteudo;
    }

    public void exibirConteudo() {
        System.out.println("Conteúdo do módulo: " + titulo);
        System.out.println(conteudo);
    }

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

	public String getConteudo() {
		return conteudo;
	}

	public void setConteudo(String conteudo) {
		this.conteudo = conteudo;
	}

    
}
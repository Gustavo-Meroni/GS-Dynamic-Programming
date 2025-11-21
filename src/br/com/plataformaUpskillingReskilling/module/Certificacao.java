package br.com.plataformaUpskillingReskilling.module;

public class Certificacao {

    private int id;
    private String nomeCurso;
    private String cpf;
    private String nomeAluno;
    private String dataConclusao;

    public Certificacao(int id, String nomeCurso, String cpf, String nomeAluno, String dataConclusao) {
        this.id = id;
        this.nomeCurso = nomeCurso;
        this.cpf = cpf;
        this.nomeAluno = nomeAluno;
        this.dataConclusao = dataConclusao;
    }

    public boolean validar() {
        return dataConclusao != null && !dataConclusao.isEmpty();
    }

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getNomeCurso() {
		return nomeCurso;
	}

	public void setNomeCurso(String nomeCurso) {
		this.nomeCurso = nomeCurso;
	}

	public String getCpf() {
		return cpf;
	}

	public void setCpf(String cpf) {
		this.cpf = cpf;
	}

	public String getNomeAluno() {
		return nomeAluno;
	}

	public void setNomeAluno(String nomeAluno) {
		this.nomeAluno = nomeAluno;
	}

	public String getDataConclusao() {
		return dataConclusao;
	}

	public void setDataConclusao(String dataConclusao) {
		this.dataConclusao = dataConclusao;
	}

    
}

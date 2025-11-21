package br.com.plataformaUpskillingReskilling.module;

public class Usuario {

    private int id;
    private String cpf;
    private String nome;
    private String email;
    private String senha;
    private String tipoUsuario;

    public Usuario(int id, String cpf, String nome, String email, String senha, String tipoUsuario) {
        this.id = id;
        this.cpf = cpf;
        this.nome = nome;
        this.email = email;
        this.senha = senha;
        this.tipoUsuario = tipoUsuario;
    }

    /**
     * Atualiza o nome do usuário.
     */
    public void atualizarPerfil(String novoNome) {
        this.nome = novoNome;
    }

    /**
     * Autentica o usuário pelo email e senha.
     *
     * @param email Email informado
     * @param senha Senha informada
     * @return true se os dados estiverem corretos
     */
    public boolean autenticar(String email, String senha) {
        return this.email.equals(email) && this.senha.equals(senha);
    }

	public int getId() {
		return id;
	}

	public String getCpf() {
		return cpf;
	}

	public void setCpf(String cpf) {
		this.cpf = cpf;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getSenha() {
		return senha;
	}

	public void setSenha(String senha) {
		this.senha = senha;
	}

	public String getTipoUsuario() {
		return tipoUsuario;
	}

	public void setTipoUsuario(String tipoUsuario) {
		this.tipoUsuario = tipoUsuario;
	}

  
   
}

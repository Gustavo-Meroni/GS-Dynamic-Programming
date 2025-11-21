package br.com.plataformaUpskillingReskilling.module;

import java.util.ArrayList;
import java.util.List;

public class Trabalhador extends Usuario {

    private String areaAtual;
    private String areaDesejada;
    private List<String> habilidades;
    
    private PilhaHistorico historicoNavegacao;

    public Trabalhador(int id, String cpf, String nome, String email, String senha, String areaAtual, String areaDesejada) {
        super(id, cpf, nome, email, senha, "Trabalhador");
        this.areaAtual = areaAtual;
        this.areaDesejada = areaDesejada;
        this.habilidades = new ArrayList<>();
        this.historicoNavegacao = new PilhaHistorico(10); 
    }

    public void adicionarHabilidade(String habilidade) {
        habilidades.add(habilidade);
    }
    
    public void adicionarHabilidade(List<String> novasHabilidades) {
        habilidades.addAll(novasHabilidades);
    }

    public List<String> listarHabilidades() {
        return habilidades;
    }
    
    public void acessarRecurso(String recurso) {
        historicoNavegacao.push(recurso);
        System.out.println("Acessou: " + recurso);
    }
    
    public String desfazerUltimaAcao() {
        return historicoNavegacao.pop();
    }
    
    public String verUltimaAcao() {
        return historicoNavegacao.peek();
    }

    public String getAreaAtual() { return areaAtual; }
    public void setAreaAtual(String areaAtual) { this.areaAtual = areaAtual; }
    public String getAreaDesejada() { return areaDesejada; }
    public void setAreaDesejada(String areaDesejada) { this.areaDesejada = areaDesejada; }
    public List<String> getHabilidades() { return habilidades; }
    public void setHabilidades(List<String> habilidades) { this.habilidades = habilidades; }
}
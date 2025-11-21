package br.com.plataformaUpskillingReskilling.module;

import java.util.ArrayList;
import java.util.List;

public class IARecomendador {

    private String algoritmo;

    public IARecomendador(String algoritmo) {
        this.algoritmo = algoritmo;
    }

    public TrilhaAprendizagem recomendarTrilha(Trabalhador trabalhador) {
        return new TrilhaAprendizagem(1, "Trilha Recomendada para " + trabalhador.getNome());
    }

    public List<String> analisarGaps(Trabalhador trabalhador) {
        List<String> gaps = new ArrayList<>();
        gaps.add("Lógica de Programação");
        gaps.add("Análise de Dados");
        return gaps;
    }

	public String getAlgoritmo() {
		return algoritmo;
	}

	public void setAlgoritmo(String algoritmo) {
		this.algoritmo = algoritmo;
	}

    
}
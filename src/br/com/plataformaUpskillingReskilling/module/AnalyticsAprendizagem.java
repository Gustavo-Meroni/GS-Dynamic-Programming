package br.com.plataformaUpskillingReskilling.module;

public class AnalyticsAprendizagem {

    private int totalHorasEstudo;
    private int cursosConcluidos;
    private double desempenho;

    public AnalyticsAprendizagem() {
        this.totalHorasEstudo = 0;
        this.cursosConcluidos = 0;
        this.desempenho = 0.0;
    }

    public String gerarRelatorio(Trabalhador trabalhador) {
        return "Relatório do trabalhador " + trabalhador.getNome() +
                "\nCursos concluídos: " + cursosConcluidos +
                "\nTotal de horas estudadas: " + totalHorasEstudo +
                "\nDesempenho: " + desempenho;
    }
    
    /**
     * Calcula o desempenho com base nas horas estudadas e cursos concluídos.
     *
     * 
     * @return desempenho calculado
     */
    public double calcularDesempenho(double fator) {
        if (cursosConcluidos == 0) return 0;
        this.desempenho = (totalHorasEstudo * fator) / cursosConcluidos;
        return desempenho;
    }

    public double calcularDesempenho() {
        if (cursosConcluidos == 0) return 0;
        return desempenho;
    }

	public int getTotalHorasEstudo() {
		return totalHorasEstudo;
	}

	public void setTotalHorasEstudo(int totalHorasEstudo) {
		this.totalHorasEstudo = totalHorasEstudo;
	}

	public int getCursosConcluidos() {
		return cursosConcluidos;
	}

	public void setCursosConcluidos(int cursosConcluidos) {
		this.cursosConcluidos = cursosConcluidos;
	}

	public double getDesempenho() {
		return desempenho;
	}

	public void setDesempenho(double desempenho) {
		this.desempenho = desempenho;
	}

    
}

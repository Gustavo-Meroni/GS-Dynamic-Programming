package br.com.plataformaUpskillingReskilling.module;

public class FilaDuvidas {

    private String[] fila;
    private int tamanho;
    private int inicio;
    private int fim;
    private int totalElementos;

    public FilaDuvidas(int capacidade) {
        this.fila = new String[capacidade];
        this.tamanho = capacidade;
        this.inicio = 0;
        this.fim = -1;
        this.totalElementos = 0;
    }

    public void adicionarDuvida(String duvida) {
        if (totalElementos < tamanho) {
            if (fim == tamanho - 1) {
                fim = -1;
            }
            fim++;
            fila[fim] = duvida;
            totalElementos++;
        } else {
            System.out.println("Fila de dúvidas cheia!");
        }
    }

    public String atenderDuvida() {
        if (totalElementos > 0) {
            String temp = fila[inicio];
            inicio++;
            if (inicio == tamanho) {
                inicio = 0;
            }
            totalElementos--;
            return temp;
        } else {
            return "Não há dúvidas para atender.";
        }
    }
    
    public boolean isEmpty() {
        return totalElementos == 0;
    }
}
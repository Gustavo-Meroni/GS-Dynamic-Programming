package br.com.plataformaUpskillingReskilling.module;

public class PilhaHistorico {
    
    private String[] elementos;
    private int topo;

    public PilhaHistorico(int capacidade) {
        this.elementos = new String[capacidade];
        this.topo = -1; 
    }

    public void push(String acao) {
        if (topo < elementos.length - 1) {
            topo++;
            elementos[topo] = acao;
        } else {
            System.out.println("Pilha cheia! Não é possível adicionar histórico.");
        }
    }

    public String pop() {
        if (!isEmpty()) {
            String elementoRemovido = elementos[topo];
            topo--;
            return elementoRemovido;
        } else {
            return null;
        }
    }

    public boolean isEmpty() {
        return topo == -1;
    }
    
    public String peek() {
        if (!isEmpty()) {
            return elementos[topo];
        }
        return "Histórico Vazio";
    }
}
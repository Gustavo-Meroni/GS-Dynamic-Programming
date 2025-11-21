package br.com.plataformaUpskillingReskilling.module;

public class NodeModulo {
    private Modulo modulo;
    private NodeModulo proximo;

    public NodeModulo(Modulo modulo) {
        this.modulo = modulo;
        this.proximo = null;
    }

    public Modulo getModulo() {
        return modulo;
    }

    public void setModulo(Modulo modulo) {
        this.modulo = modulo;
    }

    public NodeModulo getProximo() {
        return proximo;
    }

    public void setProximo(NodeModulo proximo) {
        this.proximo = proximo;
    }
}
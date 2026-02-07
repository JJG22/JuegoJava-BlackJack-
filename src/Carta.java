public class Carta {
    private String palo;
    private String valor;

    public Carta(String palo, String valor) {
        this.palo = palo;
        this.valor = valor;
    }

    public String getPalo() {
        return palo;
    }

    public void setPalo(String palo) {
        this.palo = palo;
    }

    public String getValor() {
        return valor;
    }

    public void setValor(String valor) {
        this.valor = valor;
    }

    public int getValorPuntaje() {
        if ("A".equals(valor)) {
            return 11;
        }
        if ("K".equals(valor) || "Q".equals(valor) || "J".equals(valor)) {
            return 10;
        }
        if ("10".equals(valor)) {
            return 10;
        }
        return Integer.parseInt(valor);
    }

    @Override
    public String toString() {
        return valor + " de " + palo;
    }
}

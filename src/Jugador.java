import java.util.ArrayList;

public class Jugador {
    private String nombre;
    private ArrayList<Carta> mano;

    public Jugador(String nombre) {
        this.nombre = nombre;
        this.mano = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public ArrayList<Carta> getMano() {
        return mano;
    }

    public void setMano(ArrayList<Carta> mano) {
        this.mano = mano;
    }

    public void recibirCarta(Carta carta) {
        mano.add(carta);
    }

    public void limpiarMano() {
        mano.clear();
    }

    public int calcularPuntaje() {
        int total = 0;
        int ases = 0;

        for (Carta carta : mano) {
            int valor = carta.getValorPuntaje();
            total += valor;
            if ("A".equals(carta.getValor())) {
                ases++;
            }
        }

        while (total > 21 && ases > 0) {
            total -= 10;
            ases--;
        }

        return total;
    }

    @Override
    public String toString() {
        if (mano.isEmpty()) {
            return "(sin cartas)";
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < mano.size(); i++) {
            sb.append(mano.get(i));
            if (i < mano.size() - 1) {
                sb.append(", ");
            }
        }
        return sb.toString();
    }
}

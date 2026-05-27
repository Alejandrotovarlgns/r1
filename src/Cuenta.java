import java.io.Serializable;
import java.util.ArrayList;

public class Cuenta implements Serializable {
    private Cliente titular;
    private ArrayList<Movimiento> listaMovimientos; // Aquí se guardan todos los ingresos/gastos

    public Cuenta(Cliente titular) {
        this.titular = titular;
        this.listaMovimientos = new ArrayList<>(); // Iniciamos la lista vacía
    }

    // Método para añadir un movimiento a la lista
    public void registrarOperacion(String concepto, double cantidad) {
        Movimiento nuevoMovi = new Movimiento(concepto, cantidad);
        listaMovimientos.add(nuevoMovi);
    }

    // Método para imprimir por pantalla el resumen
    public void mostrarExtracto() {
        System.out.println("---------------------------------");
        System.out.println("CLIENTE: " + titular.getNombre());
        System.out.println("HISTORIAL DE MOVIMIENTOS:");

        // Recorremos la lista y mostramos uno por uno
        for (Movimiento m : listaMovimientos) {
            System.out.println(m);
        }
        System.out.println("---------------------------------");
    }
}
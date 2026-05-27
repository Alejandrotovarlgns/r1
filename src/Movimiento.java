import java.io.Serializable;

public class Movimiento implements Serializable {
    private String concepto; // Ejemplo: "Sueldo" o "Compra Amazon"
    private double cantidad; // Ejemplo: 100.0 o -50.0

    public Movimiento(String concepto, double cantidad) {
        this.concepto = concepto;
        this.cantidad = cantidad;
    }

    // El toString() sirve para que cuando imprimamos el movimiento
    // no salga un código raro, sino el texto que nosotros queramos.
    @Override
    public String toString() {
        return concepto + " | Cantidad: " + cantidad + "€";
    }
}
import java.io.Serializable; // Importante: Permite guardar esta clase en un archivo

public class Cliente implements Serializable {
    private String nombre;

    public Cliente(String nombre) {
        this.nombre = nombre;
    }
    public String getNombre() {
        return nombre;
    }
}

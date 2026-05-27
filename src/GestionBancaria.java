import java.io.*;
import java.util.Scanner;

public class GestionBancaria {
    // Definimos dónde se guardará el archivo para no escribirlo muchas veces
    private static final String CARPETA = "datos";
    private static final String ARCHIVO = CARPETA + "/cuenta.dat";

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        // 1. CARGAR DATOS AL EMPEZAR
        // Intentamos recuperar la cuenta del archivo, si no, creamos una nueva
        Cuenta cuentaActual = cargarDesdeArchivo();

        int opcion;
        do {
            System.out.println("\n--- MI BANCO ---");
            System.out.println("1. Ingresar dinero");
            System.out.println("2. Retirar dinero");
            System.out.println("3. Ver movimientos");
            System.out.println("4. Salir y Guardar");
            System.out.print("Elige una opción: ");
            opcion = teclado.nextInt();

            switch (opcion) {
                case 1:
                    System.out.print("Concepto del ingreso: ");
                    String cIng = teclado.next();
                    System.out.print("Importe: ");
                    double iIng = teclado.nextDouble();
                    cuentaActual.registrarOperacion(cIng, iIng);
                    break;
                case 2:
                    System.out.print("Concepto de la retirada: ");
                    String cRet = teclado.next();
                    System.out.print("Importe a sacar: ");
                    double iRet = teclado.nextDouble();
                    // Guardamos el importe negativo para que sea una resta
                    cuentaActual.registrarOperacion(cRet, -iRet);
                    break;
                case 3:
                    cuentaActual.mostrarExtracto();
                    break;
                case 4:
                    // 2. GUARDAR DATOS ANTES DE SALIR
                    guardarEnArchivo(cuentaActual);
                    System.out.println("Cerrando aplicación...");
                    break;
            }
        } while (opcion != 4);
    }

    // --- MÉTODOS MÁGICOS DE PERSISTENCIA (Para el 10 en el proyecto) ---

    private static Cuenta cargarDesdeArchivo() {
        File folder = new File(CARPETA);
        File file = new File(ARCHIVO);

        // Si la carpeta no existe, la creamos (Criterio 1a)
        if (!folder.exists()) {
            folder.mkdir();
        }

        // Si el archivo existe, lo leemos (Criterio 1c)
        if (file.exists()) {
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
                return (Cuenta) ois.readObject(); // "Descongelamos" el objeto
            } catch (Exception e) {
                System.out.println("No se pudo cargar: " + e.getMessage());
            }
        }
        // Si no hay archivo, devolvemos una cuenta nueva para empezar
        return new Cuenta(new Cliente("Usuario Nuevo"));
    }

    private static void guardarEnArchivo(Cuenta cuenta) {
        // Guardamos el objeto entero en el archivo (Criterio 1d)
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(ARCHIVO))) {
            oos.writeObject(cuenta);
            System.out.println("Archivo guardado con éxito.");
        } catch (IOException e) {
            // Manejo de errores (Criterio 1f)
            System.out.println("Error al guardar: " + e.getMessage());
        }
    }
}
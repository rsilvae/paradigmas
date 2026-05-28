package backend.modelo;

/**
 * Especialización de Ejercicio para los ejercicios de fuerza.
 */
public class EjercicioFuerza extends Ejercicio {

    public EjercicioFuerza(int codigo, String nombre, String intensidad, int tiempoMinutos,
                           String descripcion, int ultimaSemanaUso, String clienteUltimoUso) {
        super(codigo, nombre, "Fuerza", intensidad, tiempoMinutos, descripcion,
              ultimaSemanaUso, clienteUltimoUso);
    }

    @Override
    public void mostrar() {
        System.out.println("=== FUERZA ===");
        super.mostrar();
    }
}

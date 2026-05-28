package backend.modelo;

/**
 * Especialización de Ejercicio para los movimientos cardiovasculares.
 */
public class EjercicioCardio extends Ejercicio {

    public EjercicioCardio(int codigo, String nombre, String intensidad, int tiempoMinutos,
                           String descripcion, int ultimaSemanaUso, String clienteUltimoUso) {
        super(codigo, nombre, "Cardiovascular", intensidad, tiempoMinutos, descripcion,
              ultimaSemanaUso, clienteUltimoUso);
    }

    @Override
    public void mostrar() {
        System.out.println("=== CARDIO ===");
        super.mostrar();
    }
}

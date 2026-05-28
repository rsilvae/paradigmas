package backend.modelo;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Vector;

/**
 * Agrupa ejercicios seleccionados para un cliente.
 * Calcula el tiempo total y los conteos por tipo e intensidad.
 */
public class Rutina {
    private Vector<Ejercicio> ejercicios;
    private int tiempoTotal;
    private Cliente clienteAsignado;
    private int semanaGeneracion;

    public Rutina() {
        ejercicios = new Vector<>();
        tiempoTotal = 0;
        clienteAsignado = null;
        semanaGeneracion = 0;
    }

    public void agregarEjercicio(Ejercicio ejercicio) {
        ejercicios.add(ejercicio);
        tiempoTotal += ejercicio.getTiempoMinutos();
    }

    public Vector<Ejercicio> getEjercicios() {
        return ejercicios;
    }

    public int getTiempoTotal() {
        return tiempoTotal;
    }

    public Cliente getClienteAsignado() {
        return clienteAsignado;
    }

    public void setClienteAsignado(Cliente clienteAsignado) {
        this.clienteAsignado = clienteAsignado;
    }

    public int getSemanaGeneracion() {
        return semanaGeneracion;
    }

    public void setSemanaGeneracion(int semanaGeneracion) {
        this.semanaGeneracion = semanaGeneracion;
    }

    public int contarPorTipo(String tipoBuscado) {
        int contador = 0;
        for (Ejercicio ejercicio : ejercicios) {
            if (ejercicio.getTipo().equalsIgnoreCase(tipoBuscado)) {
                contador++;
            }
        }
        return contador;
    }

    public int contarPorIntensidad(String intensidadBuscada) {
        int contador = 0;
        for (Ejercicio ejercicio : ejercicios) {
            if (ejercicio.getIntensidad().equalsIgnoreCase(intensidadBuscada)) {
                contador++;
            }
        }
        return contador;
    }

    public int contarCardio() {
        return contarPorTipo("Cardiovascular");
    }

    public int contarFuerza() {
        return contarPorTipo("Fuerza");
    }

    public String resumenRutina() {
        StringBuilder sb = new StringBuilder();
        sb.append("Cantidad cardio: ").append(contarCardio()).append("\n");
        sb.append("Cantidad fuerza: ").append(contarFuerza()).append("\n");
        sb.append("Tiempo total: ").append(tiempoTotal).append(" min\n");
        return sb.toString();
    }

    public void exportarTxt(File archivo) throws IOException {
        if (archivo == null) {
            throw new IOException("Archivo de salida inválido.");
        }

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(archivo))) {
            bw.write("=== RUTINA DE ENTRENAMIENTO ===");
            bw.newLine();

            if (clienteAsignado != null) {
                bw.write("Cliente: " + clienteAsignado.getNombreCliente());
                bw.newLine();
                bw.write("ID Cliente: " + clienteAsignado.getIdCliente());
                bw.newLine();
            }

            bw.write("Semana de generacion: " + semanaGeneracion);
            bw.newLine();
            bw.write("Cantidad cardio: " + contarCardio());
            bw.newLine();
            bw.write("Cantidad fuerza: " + contarFuerza());
            bw.newLine();
            bw.write("Tiempo total estimado: " + tiempoTotal + " min");
            bw.newLine();
            bw.newLine();

            bw.write("DETALLE DE EJERCICIOS");
            bw.newLine();
            bw.write("----------------------");
            bw.newLine();

            for (int i = 0; i < ejercicios.size(); i++) {
                Ejercicio ejercicio = ejercicios.get(i);
                bw.write((i + 1) + ". " + ejercicio.getNombre());
                bw.newLine();
                bw.write("   Tipo: " + ejercicio.getTipo());
                bw.newLine();
                bw.write("   Intensidad: " + ejercicio.getIntensidad());
                bw.newLine();
                bw.write("   Tiempo: " + ejercicio.getTiempoMinutos() + " min");
                bw.newLine();
                bw.write("   Descripcion: " + ejercicio.getDescripcion());
                bw.newLine();
                bw.newLine();
            }
        }
    }
}

package backend.controlador;

import backend.eventos.EventoSistema;
import backend.eventos.PublicadorSistema;
import backend.excepciones.ArchivoNoEncontradoException;
import backend.excepciones.DatosIncompletosException;
import backend.excepciones.FormatoArchivoInvalidoException;
import backend.modelo.Cliente;
import backend.modelo.Ejercicio;
import backend.modelo.EjercicioCardio;
import backend.modelo.EjercicioFuerza;
import backend.modelo.Rutina;
import backend.persistencia.ArchivoEjercicios;

import java.io.File;
import java.io.IOException;
import java.util.Vector;

/**
 * Controlador central de la aplicación.
 * Mantiene los datos en memoria y coordina la lógica de negocio.
 */
public class ControladorPrincipal extends PublicadorSistema {
    private Vector<Ejercicio> ejercicios;
    private Vector<Cliente> clientes;
    private Rutina rutinaActual;

    public ControladorPrincipal() {
        ejercicios = new Vector<>();
        clientes = new Vector<>();
        rutinaActual = new Rutina();
    }

    public void registrarCliente(Cliente cliente) {
        if (cliente != null) {
            clientes.add(cliente);
            notificar(new EventoSistema("CLIENTE_REGISTRADO",
                    "Se registró el cliente: " + cliente.getNombreCliente(), cliente));
        }
    }

    public Vector<Cliente> getClientes() {
        return clientes;
    }

    public Cliente buscarClientePorId(int id) {
        for (Cliente cliente : clientes) {
            if (cliente.getIdCliente() == id) {
                return cliente;
            }
        }
        return null;
    }

    public void cargarEjercicios(File archivo)
            throws ArchivoNoEncontradoException, FormatoArchivoInvalidoException, DatosIncompletosException {
        Vector<Ejercicio> cargados = ArchivoEjercicios.cargar(archivo);
        ejercicios.clear();
        ejercicios.addAll(cargados);

        notificar(new EventoSistema("CARGA_EXITOSA",
                "Se cargaron " + ejercicios.size() + " ejercicios correctamente.", null));
    }

    public Vector<Ejercicio> getEjercicios() {
        return ejercicios;
    }

    public int getCantidadTotalEjercicios() {
        return ejercicios.size();
    }

    public int getTiempoTotalDisponible() {
        int total = 0;
        for (Ejercicio ejercicio : ejercicios) {
            total += ejercicio.getTiempoMinutos();
        }
        return total;
    }

    public int contarPorTipo(String tipo) {
        int contador = 0;
        for (Ejercicio ejercicio : ejercicios) {
            if (ejercicio.getTipo().equalsIgnoreCase(tipo)) {
                contador++;
            }
        }
        return contador;
    }

    public int contarPorIntensidad(String intensidad) {
        int contador = 0;
        for (Ejercicio ejercicio : ejercicios) {
            if (ejercicio.getIntensidad().equalsIgnoreCase(intensidad)) {
                contador++;
            }
        }
        return contador;
    }

    public String obtenerResumenCarga() {
        StringBuilder sb = new StringBuilder();
        sb.append("Total ejercicios: ").append(getCantidadTotalEjercicios()).append("\n");
        sb.append("Tiempo total disponible: ").append(getTiempoTotalDisponible()).append(" min\n");
        sb.append("Cardio: ").append(contarPorTipo("Cardiovascular")).append("\n");
        sb.append("Fuerza: ").append(contarPorTipo("Fuerza")).append("\n");
        sb.append("Basico: ").append(contarPorIntensidad("Basico")).append("\n");
        sb.append("Intermedio: ").append(contarPorIntensidad("Intermedio")).append("\n");
        sb.append("Avanzado: ").append(contarPorIntensidad("Avanzado")).append("\n");
        sb.append("Alto rendimiento: ").append(contarPorIntensidad("Alto rendimiento")).append("\n");
        return sb.toString();
    }

    public Rutina getRutinaActual() {
        return rutinaActual;
    }

    /**
     * Genera la rutina buscando ejercicios por tipo e intensidad,
     * y aplicando la regla de no repetición en semanas consecutivas.
     */
    public Rutina generarRutina(int cantCardio, String intensidadCardio,
                                int cantFuerza, String intensidadFuerza,
                                Cliente cliente, int semanaActual) throws Exception {
        if (cliente == null) {
            throw new Exception("Debe seleccionar un cliente válido.");
        }

        Rutina rutina = new Rutina();
        int agregadosCardio = 0;
        int agregadosFuerza = 0;

        for (Ejercicio ejercicio : ejercicios) {
            boolean mismoCliente = ejercicio.getClienteUltimoUso().equalsIgnoreCase(cliente.getNombreCliente());
            boolean fueUsadoSemanaAnterior = ejercicio.getUltimaSemanaUso() == semanaActual - 1;
            boolean bloqueado = mismoCliente && fueUsadoSemanaAnterior;

            if (ejercicio instanceof EjercicioCardio
                    && agregadosCardio < cantCardio
                    && ejercicio.getIntensidad().equalsIgnoreCase(intensidadCardio)
                    && !bloqueado) {
                rutina.agregarEjercicio(ejercicio);
                ejercicio.setUltimaSemanaUso(semanaActual, cliente.getNombreCliente());
                agregadosCardio++;
                continue;
            }

            if (ejercicio instanceof EjercicioFuerza
                    && agregadosFuerza < cantFuerza
                    && ejercicio.getIntensidad().equalsIgnoreCase(intensidadFuerza)
                    && !bloqueado) {
                rutina.agregarEjercicio(ejercicio);
                ejercicio.setUltimaSemanaUso(semanaActual, cliente.getNombreCliente());
                agregadosFuerza++;
            }

            if (agregadosCardio == cantCardio && agregadosFuerza == cantFuerza) {
                break;
            }
        }

        rutina.setClienteAsignado(cliente);
        rutina.setSemanaGeneracion(semanaActual);

        if (agregadosCardio < cantCardio || agregadosFuerza < cantFuerza) {
            notificar(new EventoSistema("RUTINA_INCOMPLETA",
                    "No fue posible completar toda la rutina solicitada. Se generó una versión parcial.", rutina));
        }

        rutinaActual = rutina;
        notificar(new EventoSistema("RUTINA_GENERADA",
                "Se generó una rutina con " + rutina.getEjercicios().size() + " ejercicios.", rutina));
        return rutina;
    }

    public void exportarRutinaActual(File archivo) throws IOException {
        if (rutinaActual == null || rutinaActual.getEjercicios().isEmpty()) {
            throw new IOException("No hay rutina generada para exportar.");
        }
        rutinaActual.exportarTxt(archivo);
    }

    public String obtenerResumenRutina() {
        if (rutinaActual == null || rutinaActual.getEjercicios().isEmpty()) {
            return "No hay rutina generada todavía.";
        }

        StringBuilder sb = new StringBuilder();
        sb.append("Cardio: ").append(rutinaActual.contarCardio()).append("\n");
        sb.append("Fuerza: ").append(rutinaActual.contarFuerza()).append("\n");
        sb.append("Basico: ").append(rutinaActual.contarPorIntensidad("Basico")).append("\n");
        sb.append("Intermedio: ").append(rutinaActual.contarPorIntensidad("Intermedio")).append("\n");
        sb.append("Avanzado: ").append(rutinaActual.contarPorIntensidad("Avanzado")).append("\n");
        sb.append("Alto rendimiento: ").append(rutinaActual.contarPorIntensidad("Alto rendimiento")).append("\n");
        sb.append("Tiempo total: ").append(rutinaActual.getTiempoTotal()).append(" min\n");
        return sb.toString();
    }
}

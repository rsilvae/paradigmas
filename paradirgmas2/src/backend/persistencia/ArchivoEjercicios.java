package backend.persistencia;

import backend.excepciones.ArchivoNoEncontradoException;
import backend.excepciones.DatosIncompletosException;
import backend.excepciones.FormatoArchivoInvalidoException;
import backend.modelo.Ejercicio;
import backend.modelo.EjercicioCardio;
import backend.modelo.EjercicioFuerza;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.Vector;

/**
 * Lee ejercicios desde archivo de texto.
 * Formato por línea:
 * codigo;nombre;tipo;intensidad;tiempo;descripcion;ultimaSemana;clienteUltimoUso
 */
public class ArchivoEjercicios {

    public static Vector<Ejercicio> cargar(File archivo)
            throws ArchivoNoEncontradoException, FormatoArchivoInvalidoException, DatosIncompletosException {
        if (archivo == null || !archivo.exists()) {
            throw new ArchivoNoEncontradoException("El archivo seleccionado no existe.");
        }

        Vector<Ejercicio> ejercicios = new Vector<>();

        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea;
            int numeroLinea = 0;

            while ((linea = br.readLine()) != null) {
                numeroLinea++;
                linea = linea.trim();

                if (linea.isEmpty()) {
                    continue;
                }

                String[] partes = linea.split(";");
                if (partes.length != 8) {
                    throw new FormatoArchivoInvalidoException(
                            "Formato incorrecto en línea " + numeroLinea + ". Se esperaban 8 campos.");
                }

                if (tieneCampoVacio(partes)) {
                    throw new DatosIncompletosException(
                            "Datos incompletos en línea " + numeroLinea + ".");
                }

                int codigo;
                int tiempo;
                int ultimaSemana;
                try {
                    codigo = Integer.parseInt(partes[0].trim());
                    tiempo = Integer.parseInt(partes[4].trim());
                    ultimaSemana = Integer.parseInt(partes[6].trim());
                } catch (NumberFormatException e) {
                    throw new FormatoArchivoInvalidoException(
                            "Error numérico en línea " + numeroLinea + ".");
                }

                String nombre = partes[1].trim();
                String tipo = partes[2].trim();
                String intensidad = partes[3].trim();
                String descripcion = partes[5].trim();
                String clienteUltimoUso = partes[7].trim();

                Ejercicio ejercicio;
                if (tipo.equalsIgnoreCase("Cardio") || tipo.equalsIgnoreCase("Cardiovascular")) {
                    ejercicio = new EjercicioCardio(codigo, nombre, intensidad, tiempo, descripcion, ultimaSemana, clienteUltimoUso);
                } else if (tipo.equalsIgnoreCase("Fuerza")) {
                    ejercicio = new EjercicioFuerza(codigo, nombre, intensidad, tiempo, descripcion, ultimaSemana, clienteUltimoUso);
                } else {
                    throw new FormatoArchivoInvalidoException(
                            "Tipo inválido en línea " + numeroLinea + ". Use Cardio o Fuerza.");
                }

                ejercicios.add(ejercicio);
            }
        } catch (IOException e) {
            throw new ArchivoNoEncontradoException("No se pudo leer el archivo: " + e.getMessage());
        }

        return ejercicios;
    }

    private static boolean tieneCampoVacio(String[] partes) {
        for (String parte : partes) {
            if (parte == null || parte.trim().isEmpty()) {
                return true;
            }
        }
        return false;
    }
}

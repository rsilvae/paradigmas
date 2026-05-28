package backend.modelo;

/**
 * Clase base del sistema.
 * Modela la información común de cualquier ejercicio.
 * Se usa como base para Cardio y Fuerza.
 */
public abstract class Ejercicio {
    private int codigo;
    private String nombre;
    private String tipo;
    private String intensidad;
    private int tiempoMinutos;
    private String descripcion;
    private int ultimaSemanaUso;
    private String clienteUltimoUso;

    public Ejercicio(int codigo, String nombre, String tipo, String intensidad,
                     int tiempoMinutos, String descripcion, int ultimaSemanaUso,
                     String clienteUltimoUso) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.tipo = tipo;
        this.intensidad = intensidad;
        this.tiempoMinutos = tiempoMinutos;
        this.descripcion = descripcion;
        this.ultimaSemanaUso = ultimaSemanaUso;
        this.clienteUltimoUso = clienteUltimoUso == null ? "" : clienteUltimoUso;
    }

    public int getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public String getTipo() { return tipo; }
    public String getIntensidad() { return intensidad; }
    public int getTiempoMinutos() { return tiempoMinutos; }
    public String getDescripcion() { return descripcion; }
    public int getUltimaSemanaUso() { return ultimaSemanaUso; }
    public String getClienteUltimoUso() { return clienteUltimoUso; }

    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setTipo(String tipo) { this.tipo = tipo; }
    public void setIntensidad(String intensidad) { this.intensidad = intensidad; }
    public void setTiempoMinutos(int tiempoMinutos) { this.tiempoMinutos = tiempoMinutos; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public void setUltimaSemanaUso(int ultimaSemanaUso, String clienteUltimoUso) {
        this.ultimaSemanaUso = ultimaSemanaUso;
        this.clienteUltimoUso = clienteUltimoUso == null ? "" : clienteUltimoUso;
    }

    /**
     * Cada hija redefine la presentación.
     * Aquí queda el contenido común del ejercicio.
     */
    public void mostrar() {
        System.out.println("Codigo: " + codigo);
        System.out.println("Nombre: " + nombre);
        System.out.println("Tipo: " + tipo);
        System.out.println("Intensidad: " + intensidad);
        System.out.println("Tiempo: " + tiempoMinutos + " min");
        System.out.println("Descripcion: " + descripcion);
        System.out.println("Ultima semana de uso: " + ultimaSemanaUso);
        System.out.println("Cliente ultimo uso: " + clienteUltimoUso);
    }

    public String resumen() {
        return nombre + " | " + tipo + " | " + intensidad + " | " + tiempoMinutos + " min";
    }

    @Override
    public String toString() {
        return resumen();
    }
}

package backend.modelo;

/**
 * Entidad que representa al cliente de entrenamiento.
 */
public class Cliente {
    private int idCliente;
    private String nombreCliente;
    private String objetivoCliente;

    public Cliente(int idCliente, String nombreCliente, String objetivoCliente) {
        this.idCliente = idCliente;
        this.nombreCliente = nombreCliente;
        this.objetivoCliente = objetivoCliente;
    }

    public int getIdCliente() { return idCliente; }
    public String getNombreCliente() { return nombreCliente; }
    public String getObjetivoCliente() { return objetivoCliente; }

    public void setNombreCliente(String nombreCliente) { this.nombreCliente = nombreCliente; }
    public void setObjetivoCliente(String objetivoCliente) { this.objetivoCliente = objetivoCliente; }

    public void mostrar() {
        System.out.println("ID: " + idCliente);
        System.out.println("Nombre: " + nombreCliente);
        System.out.println("Objetivo: " + objetivoCliente);
    }

    @Override
    public String toString() {
        return idCliente + " - " + nombreCliente;
    }
}

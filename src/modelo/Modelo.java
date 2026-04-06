package modelo;

public class Modelo extends Persona {

    private String codigoModelo;
    private int estatura;
    private String categoria;
    private boolean disponibilidad;

    public Modelo(String nombre, String identificacion, int contacto, String codigoModelo, int estatura,
            String categoria, boolean disponibilidad) {
        super(nombre, identificacion, contacto);
        this.codigoModelo = codigoModelo;
        this.estatura = estatura;
        this.categoria = categoria;
        this.disponibilidad = disponibilidad;
    }

    public Modelo(String codigoModelo, int estatura, String categoria, boolean disponibilidad) {
        this.codigoModelo = codigoModelo;
        this.estatura = estatura;
        this.categoria = categoria;
        this.disponibilidad = disponibilidad;
    }

    public Modelo(String nombre, String identificacion, int contacto, String codigoModelo, String categoria) {
        super(nombre, identificacion, contacto);
        this.codigoModelo = codigoModelo;
        this.categoria = categoria;
    }

    public String getCodigoModelo() {
        return codigoModelo;
    }

    public void setCodigoModelo(String codigoModelo) {
        this.codigoModelo = codigoModelo;
    }

    public int getEstatura() {
        return estatura;
    }

    public void setEstatura(int estatura) {
        this.estatura = estatura;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public boolean isDisponibilidad() {
        return disponibilidad;
    }

    public void setDisponibilidad(boolean disponibilidad) {
        this.disponibilidad = disponibilidad;
    }

    @Override
    public String mostrarInformacion() {
        return "Nombre: " + nombre + "\n" +
                "Identificación: " + identificacion + "\n" +
                "Contacto: " + contacto + "\n" +
                "Codigo de Modelo: " + codigoModelo + "\n" +
                "Estatura: " + estatura + "\n" +
                "Categoria: " + categoria + "\n" +
                "Disponibilidad: " + disponibilidad;
    }

    /**
     * Permite obtener una cadena descriptiva del modelo.
     * Ideal para identificar al modelo en las ventanas y registros visuales.
     */
    @Override
    public String toString() {
        if (nombre != null) {
            return nombre + " (ID: " + identificacion + ")";
        }
        return "Mod. " + codigoModelo;
    }
}

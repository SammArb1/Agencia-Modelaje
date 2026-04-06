package sistema;

import modelo.Modelo;
import modelo.Fotografo;
import modelo.Evento;
import modelo.Lugar;
import persistencia.Persistencia;

public class Agencia {

    private Modelo[] modelos;
    private Fotografo[] fotografos;
    private Evento[] eventos;
    private Lugar[] lugares; // Para la GUI

    private int numModelos;
    private int numFotografos;
    private int numEventos;
    private int numLugares; // Para la GUI

    public Agencia(int maxModelos, int maxFotografos, int maxEventos) {

        modelos = new Modelo[maxModelos];
        fotografos = new Fotografo[maxFotografos];
        eventos = new Evento[maxEventos];
        lugares = new Lugar[100]; // Por defecto para lugares

        numModelos = 0;
        numFotografos = 0;
        numEventos = 0;
        numLugares = 0;
    }

    // GESTIONAR MODELOS

    public boolean agregarModelo(Modelo m) {
        if (numModelos >= modelos.length) {
            Modelo[] nuevos = new Modelo[modelos.length * 2];
            System.arraycopy(modelos, 0, nuevos, 0, modelos.length);
            modelos = nuevos;
        }
        modelos[numModelos] = m;
        numModelos++;
        return true;
    }

    public void mostrarModelos() {

        for (int i = 0; i < numModelos; i++) {
            System.out.println(modelos[i]);
        }
    }

    public Modelo[] getModelos() {
        Modelo[] registrados = new Modelo[numModelos];
        for (int i = 0; i < numModelos; i++)
            registrados[i] = modelos[i];
        return registrados;
    }

    // GESTIONAR FOTOGRAFOS

    public boolean agregarFotografo(Fotografo f) {
        if (numFotografos >= fotografos.length) {
            Fotografo[] nuevos = new Fotografo[fotografos.length * 2];
            System.arraycopy(fotografos, 0, nuevos, 0, fotografos.length);
            fotografos = nuevos;
        }
        fotografos[numFotografos] = f;
        numFotografos++;
        return true;
    }

    public void mostrarFotografos() {

        for (int i = 0; i < numFotografos; i++) {
            System.out.println(fotografos[i]);
        }
    }

    public Fotografo[] getFotografos() {
        Fotografo[] registrados = new Fotografo[numFotografos];
        for (int i = 0; i < numFotografos; i++)
            registrados[i] = fotografos[i];
        return registrados;
    }

    // GESTIONAR EVENTOS

    public boolean agregarEvento(Evento e) {
        if (numEventos >= eventos.length) {
            Evento[] nuevos = new Evento[eventos.length * 2];
            System.arraycopy(eventos, 0, nuevos, 0, eventos.length);
            eventos = nuevos;
        }
        eventos[numEventos] = e;
        numEventos++;
        return true;
    }

    public void mostrarEventos() {

        for (int i = 0; i < numEventos; i++) {
            System.out.println(eventos[i].getNombreEvento());
        }
    }

    public Evento[] getEventos() {
        Evento[] registrados = new Evento[numEventos];
        for (int i = 0; i < numEventos; i++)
            registrados[i] = eventos[i];
        return registrados;
    }

    // ==========================================
    // GESTIÓN DE LUGARES
    // ==========================================
    /**
     * Registra un lugar en la base de datos temporal de la agencia.
     * 
     * @param l Objeto de tipo Lugar.0
     * @return true si se agregó con éxito, false en caso contrario.
     */
    public boolean agregarLugar(Lugar l) {
        if (numLugares >= lugares.length) {
            Lugar[] nuevos = new Lugar[lugares.length * 2];
            System.arraycopy(lugares, 0, nuevos, 0, lugares.length);
            lugares = nuevos;
        }
        lugares[numLugares] = l;
        numLugares++;
        return true;
    }

    public Lugar[] getLugares() {
        Lugar[] registrados = new Lugar[numLugares];
        for (int i = 0; i < numLugares; i++)
            registrados[i] = lugares[i];
        return registrados;
    }

    // RELACIONAR PERSONAS CON EVENTOS Y VALIDACIONES
    
    public boolean existeIdentificacion(String id) {
        for (int i = 0; i < numModelos; i++) {
            if (modelos[i].getIdentificacion().equals(id)) return true;
        }
        for (int i = 0; i < numFotografos; i++) {
            if (fotografos[i].getIdentificacion().equals(id)) return true;
        }
        return false;
    }

    public boolean existeCodigoModelo(String codigo) {
        for (int i = 0; i < numModelos; i++) {
            if (modelos[i].getCodigoModelo().equals(codigo)) return true;
        }
        return false;
    }

    public Evento buscarEvento(String nombre) {

        for (int i = 0; i < numEventos; i++) {

            if (eventos[i].getNombreEvento().equals(nombre)) {
                return eventos[i];
            }
        }

        return null;

    }

    public void agregarModeloEvento(String nombreEvento, Modelo m) {

        Evento e = buscarEvento(nombreEvento);

        if (e != null) {
            e.agregarModelo(m);
        } else {
            System.out.println("Evento no encontrado");
        }
    }

    public void agregarFotografoEvento(String nombreEvento, Fotografo f) {

        Evento e = buscarEvento(nombreEvento);

        if (e != null) {
            e.agregarFotografo(f);
        } else {
            System.out.println("Evento no encontrado");
        }
    }

    // ==========================================
    // MÉTODOS DE PERSISTENCIA Y CARGA DE DATOS
    // ==========================================
    /**
     * Guarda el estado actual de todas las listas maestras del sistema en archivos
     * texto.
     * Esta funcionalidad asegura que los datos no se pierdan al cerrar la sesión.
     */
    public void guardarDatos() {
        Persistencia persistencia = new Persistencia();
        persistencia.guardarModelos(modelos, numModelos);
        persistencia.guardarFotografos(fotografos, numFotografos);
        persistencia.guardarLugares(lugares, numLugares);
        persistencia.guardarEventos(eventos, numEventos);
    }

    public void cargarDatos() {
        Persistencia persistencia = new Persistencia();
        numModelos = persistencia.cargarModelos(modelos);
        numFotografos = persistencia.cargarFotografos(fotografos);
        numLugares = persistencia.cargarLugar(lugares);
        numEventos = persistencia.cargarEventos(eventos);
    }

}

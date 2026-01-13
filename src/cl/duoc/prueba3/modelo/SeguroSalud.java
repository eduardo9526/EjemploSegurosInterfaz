package cl.duoc.prueba3.modelo;

/**
 *
 * @author 19233.065-3
 */
public class SeguroSalud {
    private int id;
    private String nombre;
    private String descripcion;
    private String descripcionCobertura;
    private int cobertura;

    public SeguroSalud() {
    }

    public SeguroSalud(int id, String nombre, String descripcion, String descripcionCobertura, int cobertura) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.descripcionCobertura = descripcionCobertura;
        this.cobertura = cobertura;
    }

    /**
     * @return the id
     */
    public int getId() {
        return id;
    }

    /**
     * @param id the id to set
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * @return the nombre
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * @param nombre the nombre to set
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * @return the descripcion
     */
    public String getDescripcion() {
        return descripcion;
    }

    /**
     * @param descripcion the descripcion to set
     */
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    /**
     * @return the descripcionCobertura
     */
    public String getDescripcionCobertura() {
        return descripcionCobertura;
    }

    /**
     * @param descripcionCobertura the descripcionCobertura to set
     */
    public void setDescripcionCobertura(String descripcionCobertura) {
        this.descripcionCobertura = descripcionCobertura;
    }

    /**
     * @return the cobertura
     */
    public int getCobertura() {
        return cobertura;
    }

    /**
     * @param cobertura the cobertura to set
     */
    public void setCobertura(int cobertura) {
        this.cobertura = cobertura;
    }

    @Override
    public String toString() {
        return "SeguroSalud{" + "id=" + id + ", nombre=" + nombre + ", descripcion=" + descripcion + ", descripcionCobertura=" + descripcionCobertura + ", cobertura=" + cobertura + '}';
    }

   

    
}

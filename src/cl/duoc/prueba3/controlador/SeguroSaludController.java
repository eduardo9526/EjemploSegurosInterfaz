package cl.duoc.prueba3.controlador;

import cl.duoc.prueba3.dao.SeguroSaludDao;
import cl.duoc.prueba3.modelo.SeguroSalud;
import java.util.ArrayList;

/**
 *
 * @author 19233065-3
 */
public class SeguroSaludController {
    public boolean agregar(String nombre, String descripcion,String Descripcion_cobertura,int cobertura){
        SeguroSalud s = new SeguroSalud();
        
        s.setNombre(nombre);
        s.setDescripcion(descripcion);
        s.setDescripcionCobertura(Descripcion_cobertura);
        s.setCobertura(cobertura);
        
        SeguroSaludDao d = new SeguroSaludDao();
        return d.AgregarDao(s);
        
    }
    
    public ArrayList<SeguroSalud> listar(){
        SeguroSaludDao d = new SeguroSaludDao();
        return d.recuperarToodoDao();
    }
    
    
    public boolean eliminar(String rut){
        SeguroSaludDao d = new SeguroSaludDao();
        return d.eliminarDao(rut);
        
    }
    public boolean actualizarPaciente(String rut, String campo, String nuevoDato) {
    SeguroSaludDao d = new SeguroSaludDao();
    return d.actualizarDao(rut, campo, nuevoDato);
    }
    
}

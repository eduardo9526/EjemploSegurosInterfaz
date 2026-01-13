package cl.duoc.prueba3.dao;

import cl.duoc.prueba3.bd.Conexion;
import cl.duoc.prueba3.controlador.SeguroSaludController;
import cl.duoc.prueba3.modelo.SeguroSalud;

import java.sql.*;
import java.util.ArrayList;

/**
 *
 * @author 19233065-3
 */
public class SeguroSaludDao {

    public boolean AgregarDao(SeguroSalud s) {
        ////llamar a todas las intrucciones de BD y retorna un boolean
        //"insert into alumno(edad, rut, nombre, matricula) values(?,?,?,?)"
        boolean resultado = false;
        Connection con = null;
        PreparedStatement pst = null;
        ResultSet rs = null;
        try {
            con = Conexion.getInstance().getConnection();
            pst = con.prepareStatement("insert into seguro_salud(nombre_seguro, descripcion, descripcion_cobertura,porcentaje_cobertura) values(?,?,?,?) ");

            pst.setString(1, s.getNombre());
            pst.setString(2, s.getDescripcion());
            pst.setString(3, s.getDescripcionCobertura());
            pst.setDouble(4, s.getCobertura());
            pst.executeUpdate();
            resultado = true;
        } catch (SQLException e) {
            resultado = false;
            e.printStackTrace();
        } finally {
            try {
                pst.close();
                con.close();
            } catch (SQLException ex) {

            }
        }

        return resultado;
    }

    public ArrayList<SeguroSalud> recuperarToodoDao() {

        ArrayList<SeguroSalud> arr = new ArrayList<SeguroSalud>();
        //instruccion de BD que van a llenar el arrayList
        Connection con = null;
        PreparedStatement pst = null;
        ResultSet rs = null;
        try {
            con = Conexion.getInstance().getConnection();
            pst = con.prepareStatement("select * from seguro_salud");

            rs = pst.executeQuery();

            while (rs.next()) {
                SeguroSalud s = new SeguroSalud();
                s.setId(rs.getInt("id"));
                s.setNombre(rs.getString("nombre_seguro"));
                s.setDescripcion("descripcion");
                s.setDescripcionCobertura("descripcion_cobertura");
                s.setCobertura(rs.getInt("porcentaje_cobertura"));

                arr.add(s);
            }

        } catch (SQLException e) {
            e.printStackTrace();

        } finally {

            try {
                rs.close();
                pst.close();
                con.close();
            } catch (SQLException ex) {

            }

        }

        return arr;
    }

    public boolean eliminarDao(String id) {
        /// instrucciones de eliminació

        boolean resultado = false;
        Connection con = null;
        PreparedStatement pst = null;
        ResultSet rs = null;
        try {
            con = Conexion.getInstance().getConnection();
            pst = con.prepareStatement("delete from seguro_salud where id = ? ");
            pst.setString(1, id);

            pst.executeUpdate();
            resultado = true;
        } catch (SQLException e) {
            e.printStackTrace();
            resultado = false;
        } finally {
            try {
                pst.close();
                con.close();
            } catch (SQLException ex) {

            }
        }

        return resultado;

    }
    
    public boolean actualizarDao(String rut, String campo, String nuevoDato) {

    boolean resultado = false;
    Connection con = null;
    PreparedStatement pst = null;

    try {
        con = Conexion.getInstance().getConnection();

        String sql;

        if (campo.equals("nombre")) {
            sql = "UPDATE paciente SET nombre = ? WHERE rut = ?";
            pst = con.prepareStatement(sql);
            pst.setString(1, nuevoDato);
            pst.setString(2, rut);
        }

        else if (campo.equals("edad")) {
            sql = "UPDATE paciente SET edad = ? WHERE rut = ?";
            pst = con.prepareStatement(sql);
            pst.setInt(1, Integer.parseInt(nuevoDato));
            pst.setString(2, rut);
        }

        pst.executeUpdate();
        resultado = true;

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return resultado;
}


}

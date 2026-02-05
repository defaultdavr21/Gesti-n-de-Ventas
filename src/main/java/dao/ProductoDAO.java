package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import utils.ConexionBD;
import model.Producto;

public class ProductoDAO {

    // GUARDAR PRODUCTO
    public boolean guardar(Producto p) {
        boolean resultado = false;
        String sql = "INSERT INTO producto(nombre, precio) VALUES (?, ?)";

        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, p.getNombre());
            ps.setDouble(2, p.getPrecio());

            ps.executeUpdate();
            resultado = true;

        } catch (Exception e) {
            System.out.println("Error en ProductoDAO.guardar: " + e.getMessage());
        }

        return resultado;
    }


    // LISTAR TODOS LOS PRODUCTOS (para combos)
    public ArrayList<Producto> listar() {
        ArrayList<Producto> lista = new ArrayList<>();
        String sql = "SELECT * FROM producto";

        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Producto p = new Producto();
                p.setId(rs.getInt("id"));
                p.setNombre(rs.getString("nombre"));
                p.setPrecio(rs.getDouble("precio"));
                lista.add(p);
            }

        } catch (Exception e) {
            System.out.println("Error en ProductoDAO.listar: " + e.getMessage());
        }

        return lista;
    }


    // OBTENER PRODUCTO POR ID
    public Producto obtenerPorId(int id) {
        Producto p = null;
        String sql = "SELECT * FROM producto WHERE id=?";

        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                p = new Producto();
                p.setId(rs.getInt("id"));
                p.setNombre(rs.getString("nombre"));
                p.setPrecio(rs.getDouble("precio"));
            }

        } catch (Exception e) {
            System.out.println("Error en ProductoDAO.obtenerPorId: " + e.getMessage());
        }

        return p;
    }
}
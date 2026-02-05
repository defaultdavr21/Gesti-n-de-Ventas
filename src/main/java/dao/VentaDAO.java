package dao;

import utils.ConexionBD;
import model.Venta;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class VentaDAO {

    public boolean guardarVenta(Venta venta) {
        String sql = "INSERT INTO regventas (producto_id, cantidad, total) VALUES (?, ?, ?)";

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, venta.getProductoId());
            ps.setInt(2, venta.getCantidad());
            ps.setDouble(3, venta.getTotal());

            ps.executeUpdate();
            return true;

        } catch (Exception e) {
            System.out.println("Error al guardar venta: " + e.getMessage());
            return false;
        }
    }
    public List<Venta> listar() {
        List<Venta> lista = new ArrayList<>();

        String sql = "SELECT v.id, p.nombre, v.cantidad, v.total, v.fecha " +
                     "FROM regventas v " +
                     "INNER JOIN producto p ON v.producto_id = p.id";

        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Venta venta = new Venta();
                venta.setId(rs.getInt("id"));
                venta.setProductoNombre(rs.getString("nombre"));
                venta.setCantidad(rs.getInt("cantidad"));
                venta.setTotal(rs.getDouble("total"));
                venta.setFecha(rs.getTimestamp("fecha"));

                lista.add(venta);
            }

        } catch (Exception e) {
            System.out.println("Error listar ventas: " + e.getMessage());
        }

        return lista;
    }
}

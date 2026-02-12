package controller;

import dao.ProductoDAO;
import dao.VentaDAO;
import model.Producto;
import model.Venta;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/registrarVenta")
public class RegistrarVentaServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        int productoId = Integer.parseInt(req.getParameter("producto"));
        int cantidad = Integer.parseInt(req.getParameter("cantidad"));

        // Obtener precio del producto
        ProductoDAO pdao = new ProductoDAO();
        Producto producto = pdao.obtenerPorId(productoId);

        if (producto == null) {
            resp.getWriter().println("Error: el producto no existe.");
            return;
        }

        double total = producto.getPrecio() * cantidad;

        Venta venta = new Venta(productoId, cantidad, total);
        VentaDAO vdao = new VentaDAO();

        if (vdao.guardarVenta(venta)) {
            resp.getWriter().println("Venta registrada correctamente. Total: " + total);
        } else {
            resp.getWriter().println("Error al registrar venta.");
        }
        req.getRequestDispatcher("menup.jsp").forward(req, resp);
    }
}

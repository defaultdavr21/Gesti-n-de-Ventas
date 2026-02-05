package controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.ProductoDAO;
import model.Producto;

@WebServlet("/producto")
public class ProductoServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String nombre = req.getParameter("nombre");
        double precio = Double.parseDouble(req.getParameter("precio"));

        Producto p = new Producto();
        p.setNombre(nombre);
        p.setPrecio(precio);

        ProductoDAO dao = new ProductoDAO();
        boolean ok = dao.guardar(p);

        if (ok) {
            req.setAttribute("msg", "Producto guardado correctamente");
        } else {
            req.setAttribute("msg", "Error al guardar el producto");
        }

        req.getRequestDispatcher("menup.jsp").forward(req, resp);
    }
}

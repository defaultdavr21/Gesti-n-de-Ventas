package controller;

import dao.VentaDAO;
import model.Venta;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/reporteVentas")
public class ReporteVentasServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        VentaDAO dao = new VentaDAO();
        List<Venta> ventas = dao.listar();

        req.setAttribute("ventas", ventas);
        req.getRequestDispatcher("reporteVentas.jsp").forward(req, resp);
    }
}

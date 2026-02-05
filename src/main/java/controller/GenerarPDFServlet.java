package controller;

import com.lowagie.text.*;
import com.lowagie.text.pdf.*;

import dao.VentaDAO;
import model.Venta;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/generarPDF")
public class GenerarPDFServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        try {
            // Configurar respuesta HTTP como PDF
            resp.setContentType("application/pdf");
            resp.setHeader("Content-Disposition", "attachment; filename=reporte_ventas.pdf");

            // Obtener ventas de la base
            VentaDAO dao = new VentaDAO();
            List<Venta> ventas = dao.listar();

            // Crear documento PDF
            Document document = new Document(PageSize.A4);
            PdfWriter.getInstance(document, resp.getOutputStream());

            document.open();

            // Título
            document.add(new Paragraph("REPORTE DE VENTAS",
                    new Font(Font.HELVETICA, 20, Font.BOLD)));
            document.add(new Paragraph("\n")); // salto de línea

            // Tabla PDF
            PdfPTable table = new PdfPTable(5);
            table.addCell("ID");
            table.addCell("Producto");
            table.addCell("Cantidad");
            table.addCell("Total");
            table.addCell("Fecha");

            for (Venta v : ventas) {
                table.addCell(String.valueOf(v.getId()));
                table.addCell(v.getProductoNombre());
                table.addCell(String.valueOf(v.getCantidad()));
                table.addCell(String.valueOf(v.getTotal()));
                table.addCell(String.valueOf(v.getFecha()));
            }

            document.add(table);
            document.close();

        } catch (Exception e) {
            resp.getWriter().println("Error generando PDF: " + e.getMessage());
        }
    }
}

<%@ page import="java.util.List" %>
<%@ page import="model.Venta" %>
<%@ page import="dao.VentaDAO" %>

<%
    VentaDAO dao = new VentaDAO();
    List<Venta> ventas = dao.listar();
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Reporte de Ventas</title>

    <!-- Bootstrap -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
</head>

<body class="bg-light">

<div class="container py-5">

    <h2 class="text-center mb-4">Reporte de Ventas</h2>

    <div class="card shadow-lg p-4" style="border-radius: 20px;">

        <table class="table table-striped table-hover">

            <thead class="table-dark">
                <tr>
                    <th>ID</th>
                    <th>Producto</th>
                    <th>Cantidad</th>
                    <th>Total</th>
                    <th>Fecha</th>
                </tr>
            </thead>

            <tbody>
                <% if (ventas != null) {
                       for (Venta v : ventas) { %>

                    <tr>
                        <td><%= v.getId() %></td>
                        <td><%= v.getProductoNombre() %></td>
                        <td><%= v.getCantidad() %></td>
                        <td>$<%= String.format("%.2f", v.getTotal()) %></td>
                        <td><%= v.getFecha() %></td>
                    </tr>

                <%   }
                   } %>
            </tbody>

        </table>

        <div class="text-center mt-4">
            <form action="generarPDF" method="GET">
                <button type="submit" class="btn btn-danger btn-lg">
                    Descargar PDF
                </button>
            </form>
        </div>

        <div class="text-center mt-3">
            <a href="menup.jsp" class="btn btn-secondary btn-lg">Volver al Menú</a>
        </div>

    </div>

</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>

</body>
</html>

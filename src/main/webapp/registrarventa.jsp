<%@ page import="dao.ProductoDAO" %>
<%@ page import="model.Producto" %>
<%@ page import="java.util.List" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<%
    request.setCharacterEncoding("UTF-8");

    ProductoDAO pdao = new ProductoDAO();
    List<Producto> productos = pdao.listar();
%>

<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Registrar Venta</title>

    <!-- Bootstrap -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
</head>

<body class="bg-light">

<div class="container d-flex justify-content-center align-items-center" style="min-height: 100vh;">

    <div class="card shadow-lg p-4" style="width: 480px; border-radius: 20px;">

        <h3 class="text-center mb-4">Registrar Venta</h3>

        <form action="registrarVenta" method="post">

            <!-- Selector de producto -->
            <div class="mb-3">
                <label class="form-label">Producto</label>
                <select class="form-select" name="producto" required>
                    <% for (Producto p : productos) { %>
                        <option value="<%= p.getId() %>">
                            <%= p.getNombre() %> — $<%= String.format("%.2f", p.getPrecio()) %>
                        </option>
                    <% } %>
                </select>
            </div>

            <!-- Cantidad -->
            <div class="mb-3">
                <label class="form-label">Cantidad</label>
                <input type="number"
                       class="form-control"
                       name="cantidad"
                       min="1"
                       step="1"
                       required>
            </div>

            <!-- Botón -->
            <div class="d-grid">
                <button type="submit" class="btn btn-success btn-lg">
                    Registrar Venta
                </button>
            </div>

        </form>

        <div class="text-center mt-3">
            <a href="menup.jsp" class="btn btn-secondary btn-lg">Volver al Menú</a>
        </div>

    </div>
</div>

<!-- Validación adicional: evita negativos aunque los peguen -->
<script>
document.querySelector("input[name='cantidad']").addEventListener("input", function () {
    if (this.value < 1) {
        this.value = "";
    }
});
</script>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>

</body>
</html>

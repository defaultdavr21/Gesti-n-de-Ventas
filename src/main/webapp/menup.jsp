<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Menú Principal</title>

    <!-- Bootstrap 5 -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
</head>

<body class="bg-light">

<div class="container d-flex justify-content-center align-items-center" style="height: 100vh;">
    <div class="card shadow-lg p-4" style="width: 420px; border-radius: 20px;">
        
        <h3 class="text-center mb-4">Menú del Sistema de Ventas</h3>

        <div class="d-grid gap-3">
            <a class="btn btn-primary btn-lg" href="registrarpro.jsp">Registrar Producto</a>
            <a class="btn btn-success btn-lg" href="registrarventa.jsp">Registrar Venta</a>
            <a class="btn btn-warning btn-lg" href="reporteventas.jsp">Reporte de Ventas</a>
        </div>

    </div>
</div>

<!-- Bootstrap JS (opcional) -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>

</body>
<% if (request.getAttribute("msg") != null) { %>

<div class="alert alert-success text-center w-50 mx-auto mt-3" role="alert">
    <%= request.getAttribute("msg") %>
</div>

<script>
    setTimeout(function() {
        window.location.href = "menup.jsp";
    }, 2500); // 2.5 segundos
</script>

<% } %>

</html>

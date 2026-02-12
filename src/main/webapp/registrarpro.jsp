<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Registrar Producto</title>

    <!-- Bootstrap -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
</head>

<body class="bg-light">

<div class="container d-flex justify-content-center align-items-center" style="height: 100vh;">

    <div class="card shadow-lg p-4" style="width: 450px; border-radius: 20px;">

        <h3 class="text-center mb-4">Registrar Producto</h3>

        <form action="producto" method="post">

            <!-- Nombre -->
            <div class="mb-3">
                <label class="form-label">Nombre del Producto</label>
                <input type="text" class="form-control" name="nombre" required>
            </div>

            <!-- Precio (solo números, sin negativos) -->
            <div class="mb-3">
                <label class="form-label">Precio</label>
                <input type="number"
                       class="form-control"
                       name="precio"
                       step="0.01"
                       min="0"
                       required>
            </div>

            <div class="d-grid">
                <button type="submit" class="btn btn-primary btn-lg">Guardar</button>
            </div>

        </form>

        <div class="text-center mt-3">
            <a href="menup.jsp" class="btn btn-secondary btn-lg">Volver al Menú</a>
        </div>

    </div>
</div>

<!-- VALIDACIÓN EXTRA (evita negativos incluso pegando valores) -->
<script>
document.querySelector("input[name='precio']").addEventListener("input", function () {
    if (parseFloat(this.value) < 0) {
        this.value = "";
    }
});
</script>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>

</body>
</html>

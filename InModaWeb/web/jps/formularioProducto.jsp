<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head><title>Nuevo Producto</title></head>
<body>
<h2>Agregar producto</h2>
<form action="ProductoServlet" method="post">
    <label>Nombre:</label><br>
    <input type="text" name="nombre"><br><br>
    <label>Descripción:</label><br>
    <input type="text" name="descripcion"><br><br>
    <label>Precio:</label><br>
    <input type="number" step="0.01" name="precio"><br><br>
    <label>Cantidad:</label><br>
    <input type="number" name="cantidad"><br><br>
    <input type="submit" value="Guardar">
</form>
</body>
</html>

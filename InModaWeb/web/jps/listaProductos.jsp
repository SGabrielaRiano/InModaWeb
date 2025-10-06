<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.List, com.inmoda.model.Producto" %>
<html>
<head><title>Listado de Productos</title></head>
<body>
<h2>Lista de Productos</h2>
<a href="ProductoServlet?accion=nuevo">Agregar nuevo producto</a>
<table border="1">
    <tr><th>ID</th><th>Nombre</th><th>Descripción</th><th>Precio</th><th>Cantidad</th><th>Acción</th></tr>
    <%
        List<Producto> lista = (List<Producto>) request.getAttribute("productos");
        if (lista != null) {
            for (Producto p : lista) {
    %>
        <tr>
            <td><%= p.getId() %></td>
            <td><%= p.getNombre() %></td>
            <td><%= p.getDescripcion() %></td>
            <td><%= p.getPrecio() %></td>
            <td><%= p.getCantidad() %></td>
            <td><a href="ProductoServlet?accion=eliminar&id=<%=p.getId()%>">Eliminar</a></td>
        </tr>
    <%
            }
        }
    %>
</table>
</body>
</html>

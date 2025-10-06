package com.inmoda.controller;

import com.inmoda.dao.ProductoDAO;
import com.inmoda.model.Producto;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

/**
 * Servlet controlador que maneja las operaciones del módulo Producto.
 */
public class ProductoServlet extends HttpServlet {
    ProductoDAO dao = new ProductoDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String accion = request.getParameter("accion");
        if (accion == null) accion = "listar";

        switch (accion) {
            case "nuevo":
                request.getRequestDispatcher("jsp/formularioProducto.jsp").forward(request, response);
                break;
            case "eliminar":
                int id = Integer.parseInt(request.getParameter("id"));
                dao.eliminar(id);
                response.sendRedirect("ProductoServlet?accion=listar");
                break;
            default:
                List<Producto> lista = dao.listar();
                request.setAttribute("productos", lista);
                request.getRequestDispatcher("jsp/listaProductos.jsp").forward(request, response);
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Producto p = new Producto();
        p.setNombre(request.getParameter("nombre"));
        p.setDescripcion(request.getParameter("descripcion"));
        p.setPrecio(Double.parseDouble(request.getParameter("precio")));
        p.setCantidad(Integer.parseInt(request.getParameter("cantidad")));
        dao.agregar(p);
        response.sendRedirect("ProductoServlet?accion=listar");
    }
}

package web;

import jakarta.ejb.EJB;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import modelo.Registro;
import service.RegistroService;

@WebServlet("/listado")
public class ListadoServlet extends HttpServlet {

    @EJB
    private RegistroService service;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("text/html; charset=UTF-8");

        List<Registro> lista = service.listar();

        try (PrintWriter out = resp.getWriter()) {
            out.println("<!DOCTYPE html><html><head><meta charset='UTF-8'><title>Listado</title></head><body>");
            out.println("<h1>Lista de Registros</h1>");
            out.println("<a href='" + req.getContextPath() + "/Formulario.html'>Volver</a><br><br>");
            out.println("<table border='1' cellpadding='8'>");
            out.println("<tr><th>ID</th><th>Nombre</th><th>Descripción</th><th>Categoría</th></tr>");

            for (Registro r : lista) {
                out.println("<tr>");
                out.println("<td>" + r.getId() + "</td>");
                out.println("<td>" + safe(r.getNombre()) + "</td>");
                out.println("<td>" + safe(r.getDescripcion()) + "</td>");
                out.println("<td>" + safe(r.getCategoria()) + "</td>");
                out.println("</tr>");
            }

            out.println("</table></body></html>");
        }
    }

    private String safe(String s) {
        if (s == null) return "";
        return s.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");
    }
}
package web;

import jakarta.inject.Inject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import service.RegistroService;
import modelo.Registro;

import jakarta.ejb.EJB;

@WebServlet("/registro")
public class RegistroServlet extends HttpServlet {

	@EJB
	private RegistroService service;

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String nombre = req.getParameter("nombre");
        String descripcion = req.getParameter("descripcion");
        String categoria = req.getParameter("categoria");

        Registro r = new Registro();
        r.setNombre(nombre);
        r.setDescripcion(descripcion);
        r.setCategoria(categoria);

        service.crear(r);

        resp.sendRedirect(req.getContextPath() + "/Formulario.html");
    }
}
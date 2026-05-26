package com.pruebajava.servlets; // Cambia esto por tu paquete real

import com.pruebajava.modelo.Turno;
import com.pruebajava.persistencia.TurnoDAO;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

@WebServlet("/SvPrimerServlet") // Esta es la URL para entrar desde el navegador
public class SvPrimerServlet extends HttpServlet {
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

    }


    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<Turno> listaTurnos = TurnoDAO.listarTodos();
       /* listaTurnos.add(new Turno("juan cruz","patricio","teñido",null,null,null,"13:30"));
        listaTurnos.add(new Turno("martina lopez","carolina","corte","ondulacion",null,null,"14:00"));
        listaTurnos.add(new Turno("franco diaz","iván","corte",null,"alisado",null,"15:00"));
        listaTurnos.add(new Turno("camila rodriguez","franco",null,null,null,"teñido","13:00"));
        listaTurnos.add(new Turno("lucas fernandez","juan carlos","corte","ondulacion","alisado",null,"14:30"));
        listaTurnos.add(new Turno("sofia martinez","patricio",null,null,"alisado","teñido","15:30"));
        listaTurnos.add(new Turno("valentina garcia","carolina","corte",null,null,null,"16:00"));
        listaTurnos.add(new Turno("tomas pereyra","iván",null,"ondulacion",null,null,"16:30"));
        listaTurnos.add(new Turno("agustina suarez","franco","corte",null,"alisado","teñido","17:00"));
        listaTurnos.add(new Turno("mateo gomez","juan carlos",null,null,null,null,"17:30")); */
        HttpSession sesion = request.getSession();
        sesion.setAttribute("listaTurnos", listaTurnos);

        response.sendRedirect("verTurnos.jsp");

    }
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String nombre = request.getParameter("nombre").toLowerCase(Locale.ROOT);
        String estilista = request.getParameter("estilista");

        boolean corte = request.getParameter("corte") != null;
        boolean tenido = request.getParameter("tenido") != null;
        boolean ondulacion = request.getParameter("ondulacion") != null;
        boolean alisado = request.getParameter("alisado") != null;

        LocalDate fecha = LocalDate.parse(request.getParameter("fecha"));
        LocalTime horario = LocalTime.parse(request.getParameter("horario"));

        Turno turno = new Turno(fecha, estilista, nombre, corte, tenido, alisado, ondulacion, horario);

        TurnoDAO turnoDAO = new TurnoDAO();
        turnoDAO.guardar(turno);
        response.sendRedirect("index.jsp");
    }

    @Override
    public String getServletInfo(){
        return "Short description";
    }
}


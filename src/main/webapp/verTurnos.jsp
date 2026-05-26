<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="com.pruebajava.modelo.Turno"%>
<%@page import="java.util.List"%>
<%@page import="org.apache.commons.text.WordUtils"%>


<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Turnos</title>
</head>
<body>
    <h1>Turnos futuros registrados</h1>

    <%
        List<Turno> listaTurnos =  (List<Turno>) request.getSession().getAttribute("listaTurnos");

        String seCorta;
        String seOndula;
        String seAlisa;
        String seTinie;

        for(Turno turno : listaTurnos){
            seCorta = (!turno.isCorte()) ? "No" : "Sí";
            seOndula = (!turno.isOndulacion()) ? "No" : "Sí";
            seAlisa = (!turno.isAlisado()) ? "No" : "Sí";
            seTinie = (!turno.isTenido()) ? "No" : "Sí";
    %>

        <p><b>Turno nro° <%= turno.getIdTurno() %></b></p>
        <p>Nombre: <%= WordUtils.capitalize(turno.getNombre()) %></p>
        <p><i>Horario: <%= turno.getHorario() %></i></p>
        <p>¿Se corta?: <%= seCorta %></p>
        <p>¿Se alisa?: <%= seAlisa %></p>
        <p>¿Se tiñe?: <%= seTinie %></p>
        <p>¿Se ondula?: <%= seOndula %></p>

        <br>

    <%
        }
    %>

</body>
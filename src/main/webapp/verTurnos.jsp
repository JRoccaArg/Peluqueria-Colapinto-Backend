<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="com.pruebajava.modelo.Turno"%>
<%@page import="java.util.List"%>


<!DOCTYPE html>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>Turnos</title>
</head>
<body>
    <h1>Turnos futuros registrados</h1>
    <%
        List<Turno> listaTurnos = (List) request.getSession().getAttribute("listaTurnos");
            int cont = 1;
            String seCorta;
            String seOndula;
            String seAlisa;
            String seTinie;
            for(Turno turno : listaTurnos){
            seCorta=(null==turno.getCorte())?"No":"Sí";
            seOndula=(null==turno.getOndulacion())?"No":"Sí";
            seAlisa=(null==turno.getAlisado())?"No":"Sí";
            seTinie=(null==turno.getTeñido())?"No":"Sí";
%>
        <p><b>Turno nro°<%=cont%></b></p>
        <p>Nombre: <%=turno.getNombre()%></p>
        <p><i>Horario: <%=turno.getHorario()%></i></p>
        <p>¿Se corta?: <%=seCorta%></p>
        <p>¿Se alisa?: <%=seAlisa%></p>
        <p>¿Se tiñe?: <%=seTinie%></p>
        <p>¿Se ondula?: <%=seOndula%></p>

    <%cont++;}%>

</body>
</html>
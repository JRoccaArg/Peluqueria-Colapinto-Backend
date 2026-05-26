<%--
Comentario
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.time.LocalDate" %>

<%------Variables locales de interés------%>
<% String fechaHoy = LocalDate.now().toString(); %>
<!DOCTYPE html>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>Reservá tu turno</title>
</head>
<body>
        <img src="img/Logo_Principal.png" width="698" height="318" />
        <h1>Reservá tu turno</h1>
        <form action="SvPrimerServlet" method="POST">
            <label for="nombre">Tu Nombre: <input type="text" id="nombre" name="nombre"></label>
            <br>
            <br>
            <label for="estilista">Estilista: <select name="estilista" id="estilista">
                <option value="cualquiera">Cualquiera</option>
                <option value="patricio">Patricio</option>
                <option value="franco">Franco</option>
                <option value="juan carlos">Juan Carlos</option>
                <option value="carolina">Carolina</option>
                <option value="ivan">Iván</option>
            </select></label>
            <br>
            <br>
            Servicios que desea realizarse:
            <br>
            <input type="checkbox" id="Corte de pelo" value="corte" name="corte"></input>
            <label for="Corte de pelo"> <b>Corte de pelo</b></label>
            <br>
            <input type="checkbox" id="Teñido" value="tenido" name="tenido"></input>
            <label for="Teñido"> <b>Teñido</b></label>
            <br>
            <input type="checkbox" id="Ondulacion" value="ondulacion" name="ondulacion"></input>
            <label for="Ondulacion"> <b>Ondulación</b></label>
            <br>
            <input type="checkbox" id="Alisado" value="alisado" name="alisado"></input>
            <label for="Alisado"> <b>Alisado</b></label>
            <br>
            <br>
            Seleccione el día/fecha:
            <br>
            <input type="date" id="fecha" name="fecha" min="<%= fechaHoy %>">
            <br>
            Seleccione el horario:
            <br>
            <br>
            <input type="radio" id="13:00" value="13:00" name="horario"></input>
            <label for="13:00"> 13:00</label>
            <br>
            <input type="radio" id="13:30" value="13:30" name="horario"></input>
            <label for="13:30"> 13:30</label>
            <br>
            <input type="radio" id="14:00" value="14:00" name="horario"></input>
            <label for="14:00"> 14:00</label>
            <br>
            <input type="radio" id="14:30" value="14:30" name="horario"></input>
            <label for="14:30"> 14:30</label>
            <br>
            <input type="radio" id="15:00" value="15:00" name="horario"></input>
            <label for="15:00"> 15:00</label>
            <br>
            <br>
            <button type="submit">Reservar</button>
        </form>

        <p><nav><a href="index.jsp">Volver a la página principal</a></nav></p>

    </body>

</html>
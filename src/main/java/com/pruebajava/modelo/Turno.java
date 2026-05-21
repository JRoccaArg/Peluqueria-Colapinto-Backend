package com.pruebajava.modelo;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "Turnos")
public class Turno {
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private int idTurno;

    private String estilista ;
    private String nombre;

    private boolean corte;
    private boolean tenido;
    private boolean alisado;
    private boolean ondulacion;

    private LocalDate fecha;
    private LocalTime horario;

    public Turno(LocalDate fecha, String estilista, String nombre, boolean corte, boolean tenido, boolean alisado, boolean ondulacion, LocalTime horario) {
        this.horario = horario;
        this.estilista = estilista;
        this.nombre = nombre;
        this.corte = corte;
        this.tenido = tenido;
        this.alisado = alisado;
        this.ondulacion = ondulacion;
        this.fecha = fecha;
    }

    public Turno() { //Para JPA
    }

    public String getEstilista() {
        return estilista;
    }

    public void setEstilista(String estilista) {
        this.estilista = estilista;
    }

    public int getIdTurno() {
        return idTurno;
    }

    public void setIdTurno(int idTurno) {
        this.idTurno = idTurno;
    }

    public boolean isCorte() {
        return corte;
    }

    public void setCorte(boolean corte) {
        this.corte = corte;
    }

    public boolean isTenido() {
        return tenido;
    }

    public void setTenido(boolean tenido) {
        this.tenido = tenido;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public boolean isAlisado() {
        return alisado;
    }

    public void setAlisado(boolean alisado) {
        this.alisado = alisado;
    }

    public boolean isOndulacion() {
        return ondulacion;
    }

    public void setOndulacion(boolean ondulacion) {
        this.ondulacion = ondulacion;
    }

    public LocalTime getHorario() {
        return horario;
    }

    public void setHorario(LocalTime horario) {
        this.horario = horario;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }
}

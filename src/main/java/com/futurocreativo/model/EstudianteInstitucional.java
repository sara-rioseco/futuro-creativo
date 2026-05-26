package com.futurocreativo.model;

public class EstudianteInstitucional {

    private String nombre;
    private String primerApellido;
    private String segundoApellido;
    private String rut;
    private int edad;
    private String carrera;
    private String estadoMatricula;

    public EstudianteInstitucional() {
        this.nombre = "Estudiante";
        this.primerApellido = "Institucional";
        this.segundoApellido = "Ejemplo";
        this.rut = "12345678-9";
        this.edad = 20;
        this.carrera = "Analista Programador Computacional";
        this.estadoMatricula = "Vigente";
    }

    public EstudianteInstitucional(String nombre, String primerApellido, String segundoApellido, String rut, int edad, String carrera, String estadoMatricula) {
        this.nombre = nombre;
        this.primerApellido = primerApellido;
        this.segundoApellido = segundoApellido;
        this.rut = rut;
        this.edad = edad;
        this.carrera = carrera;
        this.estadoMatricula = estadoMatricula;
    }

    public String getNombre() {
        return this.nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getPrimerApellido() {
        return this.primerApellido;
    }

    public void setPrimerApellido(String primerApellido) {
        this.primerApellido = primerApellido;
    }

    public String getSegundoApellido() {
        return this.segundoApellido;
    }

    public void setSegundoApellido(String segundoApellido) {
        this.segundoApellido = segundoApellido;
    }

    public String getRut() {
        return this.rut;
    }

    public void setRut(String rut) {
        this.rut = rut;
    }

    public int getEdad() {
        return this.edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getCarrera() {
        return this.carrera;
    }

    public void setCarrera(String carrera) {
        this.carrera = carrera;
    }

    public String getEstadoMatricula() {
        return this.estadoMatricula;
    }

    public void setEstadoMatricula(String estadoMatricula) {
        this.estadoMatricula = estadoMatricula;
    }

    @Override
    public String toString() {
        return String.format("""
                Datos de Estudiante:
                Nombre: %s %s %s
                RUT: %s
                Edad: %d
                Carrera: %s
                Estado de Matrícula: %s
                """, nombre, primerApellido, segundoApellido, rut, edad, carrera, estadoMatricula);
    }
}

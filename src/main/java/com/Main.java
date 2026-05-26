package com;

import com.futurocreativo.model.EstudianteInstitucional;

import static com.futurocreativo.model.Color.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    static String nombre1 = "Sara";
    static String primerApellido1 = "Rioseco";
    static String segundoApellido1 = "Romero";
    static String rut1 = "16901339-K";
    static int edad1 = 37;
    static String carrera1 = "Analista Programador Computacional";
    static String estadoMatricula1 = "Vigente";

    static String nombre2 = "Alan";
    static String primerApellido2 = "Brito";
    static String segundoApellido2 = "Doblado";
    static String rut2 = "18765432-9";
    static int edad2 = 20;
    static String carrera2 = "Analista Programador Computacional";
    static String estadoMatricula2 = "Vigente";

    public static EstudianteInstitucional estudiante1 = new EstudianteInstitucional(nombre1, primerApellido1, segundoApellido1, rut1, edad1, carrera1, estadoMatricula1);
    public static EstudianteInstitucional estudiante2 = new EstudianteInstitucional(nombre2, primerApellido2, segundoApellido2, rut2, edad2, carrera2, estadoMatricula2);


    public static void main(String[] args) {
        System.out.println(BLACK.getColor() + "-------------------------------------------------" + RESET.getColor());
        System.out.println("~ Bienvenid@ a la Aplicación de " + WHITE.getColor() + "Futuro Creativo" + RESET.getColor() + " ~");
        System.out.println(BLACK.getColor() + "--------------------------------------------------" + RESET.getColor());

        System.out.println("Estudiantes Registrados: ");
        System.out.println(BLACK.getColor() + "--------------------------------------------------" + RESET.getColor());
        System.out.print(estudiante1);
        System.out.println(BLACK.getColor() + "------------------------------------------------------------" + RESET.getColor());
        System.out.print(estudiante2);
    }


}
package com.empresa.empresa.model;

public class Empleado {

    private int id;
    private String nombre;
    private String email;
    private String puesto;
    private Double salario;

    public Empleado() {

    }

    public Empleado(int id, String nombre, String email, String puesto, Double salario) {
        this.id = id;
        this.nombre = nombre;
        this.email = email;
        this.puesto = puesto;
        this.salario = salario;
    }

    public int getId() {
        return this.id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {

        return this.nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEmail() {
        return this.email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPuesto() {
        return this.puesto;
    }

    public void setPuesto(String puesto) {
        this.puesto = puesto;
    }

    public Double getSalario() {
        return this.salario;
    }

    public void setSalario(Double salario) {
        this.salario = salario;
    }


}

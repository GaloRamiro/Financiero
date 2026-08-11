package com.krakedev.financiero.entidades;

public class Cuenta {
    private String id;
    private double saldoActual;
    private String tipo; // "A" -> Ahorros, "C" -> Corriente
    private Cliente propietario; // Composición

    // Constructor que recibe únicamente el id
    public Cuenta(String id) {
        this.id = id;
        this.saldoActual = 0.0;
        this.tipo = "A";
        this.propietario = new Cliente(); // Solución al NullPointerException
    }

    // Getters y Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public double getSaldoActual() {
        return saldoActual;
    }

    public void setSaldoActual(double saldoActual) {
        this.saldoActual = saldoActual;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public Cliente getPropietario() {
        return propietario;
    }

    public void setPropietario(Cliente propietario) {
        this.propietario = propietario;
    }

    // Método imprimir actualizado con los datos del propietario
    public void imprimir() {
        System.out.println("===== INFORMACIÓN DE LA CUENTA =====");
        System.out.println("ID Cuenta: " + id);
        System.out.println("Saldo Actual: " + saldoActual);
        System.out.println("Tipo: " + tipo);
        System.out.println("--- Propietario ---");
        if (propietario != null) {
            System.out.println("Cédula cliente: " + propietario.getCedula());
            System.out.println("Nombre cliente: " + propietario.getNombre());
            System.out.println("Apellido cliente: " + propietario.getApellido());
        }
        System.out.println("===================================");
    }
}
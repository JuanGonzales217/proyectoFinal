package com.example.demo.model;

public class Cita {

    private Cliente cliente;
    private Manicurista manicurista;
    private String fecha;

    public Cita() {}

    public Cita(Cliente cliente, Manicurista manicurista, String fecha) {
        this.cliente = cliente;
        this.manicurista = manicurista;
        this.fecha = fecha;
    }

    public Cliente getCliente() { return cliente; }
    public void setCliente(Cliente cliente) { this.cliente = cliente; }

    public Manicurista getManicurista() { return manicurista; }
    public void setManicurista(Manicurista manicurista) { this.manicurista = manicurista; }

    public String getFecha() { return fecha; }
    public void setFecha(String fecha) { this.fecha = fecha; }
}
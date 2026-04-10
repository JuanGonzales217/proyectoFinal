package com.example.demo.model;

public class Cliente extends Persona {

    private String email;

    public Cliente() {}

    public Cliente(String nombre, String telefono, String email) {
        super(nombre, telefono);
        this.email = email;
    }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}
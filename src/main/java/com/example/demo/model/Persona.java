package com.example.demo.model;
// 📦 Paquete donde están los modelos

public class Persona {
    // 🧠 Clase base (clase padre)

    private String nombre;
    // 👤 Atributo: nombre de la persona

    private String telefono;
    // 📞 Atributo: teléfono de la persona

    // 🔧 Constructor vacío (buena práctica)
    public Persona() {}

    // 🔧 Constructor con parámetros
    public Persona(String nombre, String telefono) {
        this.nombre = nombre;
        this.telefono = telefono;
    }

    // 🔓 Getter → obtener nombre
    public String getNombre() {
        return nombre;
    }

    // 🔒 Setter → modificar nombre
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    // 🔓 Getter → obtener teléfono
    public String getTelefono() {
        return telefono;
    }

    // 🔒 Setter → modificar teléfono
    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }
}
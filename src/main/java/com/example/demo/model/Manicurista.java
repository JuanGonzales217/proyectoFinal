package com.example.demo.model;
// 📦 Paquete donde están los modelos (clases de datos)

public class Manicurista extends Persona {
    // 🧠 La clase Manicurista HEREDA de Persona
    // 👉 Esto significa que obtiene: nombre y telefono automáticamente

    private String especialidad;
    // 💅 Atributo propio de la manicurista (qué tipo de servicio hace)

    // 🔧 Constructor vacío (buena práctica)
    public Manicurista() {}

    // 🔧 Constructor con parámetros
    public Manicurista(String nombre, String telefono, String especialidad) {

        super(nombre, telefono);
        // 🔥 Llama al constructor de la clase padre (Persona)
        // 👉 Inicializa nombre y telefono

        this.especialidad = especialidad;
        // 👉 Inicializa el atributo propio
    }

    // 🔓 Getter → obtener especialidad
    public String getEspecialidad() {
        return especialidad;
    }
    private boolean disponible = true;

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }
    // 🔒 Setter → modificar especialidad
    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }
}
package com.example.demo.service;

import com.example.demo.model.Manicurista;
import com.example.demo.interfaz.Servicio;

import java.util.ArrayList;
import java.util.List;

public class ManicuristaService implements Servicio<Manicurista> {

    // 🔥 LISTA GLOBAL
    private static List<Manicurista> lista = new ArrayList<>();

    // ✅ MÉTODO NORMAL
    public void guardar(Manicurista m) {
        lista.add(m);
    }

    // 🔥 MÉTODO SOBRECARGADO
    public void guardar(String nombre, String telefono, String especialidad) {
        Manicurista m = new Manicurista(nombre, telefono, especialidad);
        lista.add(m);
    }

    // 🗑️ ELIMINAR
    public void eliminar(Manicurista m) {
        lista.remove(m);
    }

    // 📋 LISTAR
    public List<Manicurista> listar() {
        return lista;
    }
}
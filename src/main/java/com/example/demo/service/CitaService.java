package com.example.demo.service;

import com.example.demo.model.Cita;
import com.example.demo.interfaz.Servicio;

import java.util.ArrayList;
import java.util.List;

public class CitaService implements Servicio<Cita> {



    private static List<Cita> lista = new ArrayList<>();

    public void guardar(Cita c) {
        lista.add(c);
    }
    private boolean disponible = true;

    public boolean isDisponible() {
        return disponible;
    }
    public void eliminar(Cita c) {
        lista.remove(c);
    }
    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }
    public List<Cita> listar() {
        return lista;
    }
}
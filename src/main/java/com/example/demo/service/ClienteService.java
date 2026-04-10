package com.example.demo.service;

import com.example.demo.model.Cliente;
import com.example.demo.interfaz.Servicio;

import java.util.ArrayList;
import java.util.List;

public class ClienteService implements Servicio<Cliente> {

    private static List<Cliente> lista = new ArrayList<>();


    public void guardar(Cliente c) {
        lista.add(c);
    }
    public void eliminar(Cliente c) {
        lista.remove(c);
    }
    public List<Cliente> listar() {
        return lista;
    }
}
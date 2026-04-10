package com.example.demo.interfaz;

import java.util.List;

public interface Servicio<T> {

    void guardar(T t);

    List<T> listar();
}
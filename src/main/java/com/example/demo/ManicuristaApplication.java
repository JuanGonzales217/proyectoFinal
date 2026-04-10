package com.example.demo;
// 📦 Paquete principal del proyecto (desde aquí Spring escanea todo)

import org.springframework.boot.SpringApplication;
// 🚀 Clase que permite arrancar la aplicación

import org.springframework.boot.autoconfigure.SpringBootApplication;
// ⚙️ Anotación que configura automáticamente todo el proyecto

// 🔥 Esta anotación hace 3 cosas importantes:
// 1. Configura Spring automáticamente
// 2. Activa el escaneo de componentes (model, service, view)
// 3. Permite que la app funcione sin tanta configuración manual
@SpringBootApplication
public class ManicuristaApplication {

    // 🚀 Método principal (main) → punto de entrada del programa
    public static void main(String[] args) {

        // ▶️ Arranca el servidor Spring Boot
        SpringApplication.run(ManicuristaApplication.class, args);

        // 💡 Esto levanta el servidor (Tomcat interno)
        // 💡 Inicializa Vaadin
        // 💡 Carga todas tus vistas (MainView, ClienteView, CitaView)
    }
}
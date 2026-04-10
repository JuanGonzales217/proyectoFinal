package com.example.demo.view;

import com.example.demo.model.Cita;
import com.example.demo.service.CitaService;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.Route;

import java.util.List;

@Route("mis-citas")
public class MisCitasView extends VerticalLayout {

    private CitaService citaService = new CitaService();
    private Grid<Cita> grid = new Grid<>(Cita.class);

    // 🔥 SIMULAMOS USUARIO LOGUEADO
    private String usuarioActual = "Juan"; // ⚠️ luego lo puedes cambiar dinámico

    public MisCitasView() {

        add(new HeaderView());

        // 🔥 CONFIGURAR GRID BONITO
        grid.removeAllColumns();
        grid.addColumn(c -> c.getCliente().getNombre()).setHeader("Cliente");
        grid.addColumn(c -> c.getManicurista().getNombre()).setHeader("Manicurista");
        grid.addColumn(Cita::getFecha).setHeader("Fecha");

        // 🔥 BOTÓN ELIMINAR
        grid.addComponentColumn(cita -> {
            Button eliminar = new Button("Eliminar", e -> {

                citaService.eliminar(cita);

                // 🔓 liberar manicurista
                cita.getManicurista().setDisponible(true);

                actualizarGrid();

                Notification.show("Cita eliminada");
            });

            return eliminar;
        });

        actualizarGrid();

        add(grid);
    }

    // 🔥 FILTRAR SOLO CITAS DEL USUARIO
    private void actualizarGrid() {

        List<Cita> citasUsuario = citaService.listar()
                .stream()
                .filter(c -> c.getCliente().getNombre().equals(usuarioActual))
                .toList();

        grid.setItems(citasUsuario);
    }
}
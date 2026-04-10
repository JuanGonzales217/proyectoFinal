package com.example.demo.view;

import com.example.demo.model.Cita;
import com.example.demo.model.Cliente;
import com.example.demo.model.Manicurista;
import com.example.demo.service.CitaService;
import com.example.demo.service.ManicuristaService;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.datetimepicker.DateTimePicker;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.*;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.router.Route;

import java.util.List;

@Route("citas")
public class CitaView extends VerticalLayout {

    private CitaService citaService = new CitaService();
    private ManicuristaService manicuristaService = new ManicuristaService();

    private Grid<Cita> grid = new Grid<>(Cita.class);

    public CitaView() {

        add(new HeaderView());

        setAlignItems(Alignment.CENTER);
        setSpacing(true);

        // 🔥 CONTENEDOR TIPO TARJETA
        VerticalLayout card = new VerticalLayout();
        card.setWidth("350px");
        card.getStyle()
                .set("padding", "20px")
                .set("border-radius", "15px")
                .set("box-shadow", "0 4px 15px rgba(0,0,0,0.1)")
                .set("background", "#ffffff");

        // 👤 CLIENTE
        TextField clienteField = new TextField("Nombre del cliente");
        clienteField.setPlaceholder("Ej: Juan Pérez");
        clienteField.setWidthFull();

        // 💅 MANICURISTA
        ComboBox<Manicurista> manicuristaCombo = new ComboBox<>("Servicio");
        manicuristaCombo.setWidthFull();

        manicuristaCombo.setItemLabelGenerator(m ->
                m.getNombre() + " - " + m.getEspecialidad()
        );

        cargarManicuristasDisponibles(manicuristaCombo);

        // 📅 FECHA PRO
        DateTimePicker fecha = new DateTimePicker("Fecha y hora");
        fecha.setWidthFull();

        // 🔘 BOTÓN PRO
        Button guardar = new Button("Guardar cita 💅");
        guardar.getStyle()
                .set("background", "#ec407a")
                .set("color", "white")
                .set("border-radius", "10px");

        guardar.setWidthFull();

        guardar.addClickListener(e -> {

            if(clienteField.isEmpty() || manicuristaCombo.isEmpty() || fecha.isEmpty()){
                Notification.show("Completa todos los campos");
                return;
            }

            Cliente cliente = new Cliente(clienteField.getValue(), "", "");
            Manicurista manicurista = manicuristaCombo.getValue();

            Cita cita = new Cita(
                    cliente,
                    manicurista,
                    fecha.getValue().toString()
            );

            citaService.guardar(cita);

            grid.setItems(citaService.listar());

            cargarManicuristasDisponibles(manicuristaCombo);

            clienteField.clear();
            manicuristaCombo.clear();
            fecha.clear();

            Notification.show("Cita creada 💅");
        });

        card.add(clienteField, manicuristaCombo, fecha, guardar);

        // 📊 GRID BONITO
        grid.removeAllColumns();

        grid.addColumn(c -> c.getCliente().getNombre()).setHeader("Cliente");
        grid.addColumn(c -> c.getManicurista().getNombre()).setHeader("Manicurista");
        grid.addColumn(Cita::getFecha).setHeader("Fecha");
        grid.addComponentColumn(cita -> {
            Button eliminar = new Button("❌");

            eliminar.getStyle()
                    .set("background", "#e53935")
                    .set("color", "white");

            eliminar.addClickListener(e -> {

                citaService.eliminar(cita);

                // 🔓 liberar manicurista
                cita.getManicurista().setDisponible(true);

                grid.setItems(citaService.listar());
                cargarManicuristasDisponibles(manicuristaCombo);

                Notification.show("Cita eliminada");
            });

            return eliminar;
        });
        grid.setWidthFull();

        // 🔥 BOTÓN ELIMINAR BONITO
        grid.addComponentColumn(cita -> {
            Button eliminar = new Button("❌");

            eliminar.getStyle()
                    .set("background", "#e53935")
                    .set("color", "white");

            eliminar.addClickListener(e -> {
                citaService.eliminar(cita);
                cita.getManicurista().setDisponible(true);

                grid.setItems(citaService.listar());
                cargarManicuristasDisponibles(manicuristaCombo);

                Notification.show("Cita eliminada");
            });

            return eliminar;
        });

        add(card, grid);
    }

    // 🔥 MÉTODO DISPONIBLES
    private void cargarManicuristasDisponibles(ComboBox<Manicurista> combo) {

        List<Manicurista> disponibles = manicuristaService.listar()
                .stream()
                .filter(Manicurista::isDisponible)
                .toList();

        combo.setItems(disponibles);
    }
}
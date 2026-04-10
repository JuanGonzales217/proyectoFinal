package com.example.demo.view;

import com.example.demo.model.Manicurista;
import com.example.demo.service.ManicuristaService;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.*;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.router.Route;

@Route("")
public class MainView extends VerticalLayout {

    private ManicuristaService service = new ManicuristaService();
    private Grid<Manicurista> grid = new Grid<>(Manicurista.class);

    public MainView() {

        add(new HeaderView());

        setAlignItems(Alignment.CENTER);

        // 🎨 TARJETA
        VerticalLayout card = new VerticalLayout();
        card.setWidth("350px");
        card.getStyle()
                .set("padding", "20px")
                .set("border-radius", "15px")
                .set("box-shadow", "0 4px 15px rgba(0,0,0,0.1)")
                .set("background", "#ffffff");

        TextField nombre = new TextField("Nombre");
        TextField telefono = new TextField("Teléfono");
        TextField especialidad = new TextField("Especialidad");

        nombre.setWidthFull();
        telefono.setWidthFull();
        especialidad.setWidthFull();

        Button guardar = new Button("Guardar 💅");
        guardar.setWidthFull();

        guardar.getStyle()
                .set("background", "#ec407a")
                .set("color", "white")
                .set("border-radius", "10px");

        guardar.addClickListener(e -> {

            if(nombre.isEmpty() || telefono.isEmpty() || especialidad.isEmpty()){
                Notification.show("Campos vacíos");
                return;
            }

            Manicurista m = new Manicurista(
                    nombre.getValue(),
                    telefono.getValue(),
                    especialidad.getValue()
            );

            service.guardar(m);

            grid.setItems(service.listar());

            Notification.show("Guardado correctamente");

            nombre.clear();
            telefono.clear();
            especialidad.clear();
        });

        card.add(nombre, telefono, especialidad, guardar);

        // 📊 GRID
        grid.removeAllColumns();
        grid.addColumn(Manicurista::getNombre).setHeader("Nombre");
        grid.addColumn(Manicurista::getTelefono).setHeader("Teléfono");
        grid.addColumn(Manicurista::getEspecialidad).setHeader("Especialidad");
        grid.addComponentColumn(manicurista -> {
            Button eliminar = new Button("❌");

            eliminar.getStyle()
                    .set("background", "#e53935")
                    .set("color", "white");

            eliminar.addClickListener(e -> {
                service.eliminar(manicurista);
                grid.setItems(service.listar());

                Notification.show("Manicurista eliminada");
            });

            return eliminar;
        });
        grid.setWidthFull();

        add(card, grid);
    }
}
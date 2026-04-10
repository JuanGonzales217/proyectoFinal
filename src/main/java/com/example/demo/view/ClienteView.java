package com.example.demo.view;

import com.example.demo.model.Cliente;
import com.example.demo.service.ClienteService;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.*;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.router.Route;

@Route("clientes")
public class ClienteView extends VerticalLayout {

    private ClienteService service = new ClienteService();
    private Grid<Cliente> grid = new Grid<>(Cliente.class);

    public ClienteView() {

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
        TextField email = new TextField("Email");

        nombre.setWidthFull();
        telefono.setWidthFull();
        email.setWidthFull();

        Button guardar = new Button("Guardar 👩‍🦰");
        guardar.setWidthFull();

        guardar.getStyle()
                .set("background", "#ec407a")
                .set("color", "white")
                .set("border-radius", "10px");

        guardar.addClickListener(e -> {

            if(nombre.isEmpty() || telefono.isEmpty() || email.isEmpty()){
                Notification.show("Campos vacíos");
                return;
            }

            Cliente c = new Cliente(
                    nombre.getValue(),
                    telefono.getValue(),
                    email.getValue()
            );

            service.guardar(c);

            grid.setItems(service.listar());

            Notification.show("Cliente guardado");

            nombre.clear();
            telefono.clear();
            email.clear();
        });

        card.add(nombre, telefono, email, guardar);

        // 📊 GRID
        grid.removeAllColumns();
        grid.addColumn(Cliente::getNombre).setHeader("Nombre");
        grid.addColumn(Cliente::getTelefono).setHeader("Teléfono");
        grid.addColumn(Cliente::getEmail).setHeader("Email");
        grid.addComponentColumn(cliente -> {
            Button eliminar = new Button("❌");

            eliminar.getStyle()
                    .set("background", "#e53935")
                    .set("color", "white");

            eliminar.addClickListener(e -> {
                service.eliminar(cliente);
                grid.setItems(service.listar());

                Notification.show("Cliente eliminado");
            });

            return eliminar;
        });
        grid.setWidthFull();

        add(card, grid);
    }
}
package com.example.demo.view;

import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.FlexComponent.Alignment;
import com.vaadin.flow.router.RouterLink;

public class HeaderView extends HorizontalLayout {

    public HeaderView() {

        setWidthFull();
        setAlignItems(Alignment.CENTER);
        setJustifyContentMode(JustifyContentMode.CENTER);

        Image logo = new Image(
                "https://georgebarnett.co.uk/wp-content/uploads/2019/01/centro-cocoon.jpg",
                "logo"
        );
        logo.setWidth("60px");

        H2 titulo = new H2(" Nails App");
        titulo.getStyle().set("color", "#ec407a");

        RouterLink m = new RouterLink("💅 Manicuristas", MainView.class);
        RouterLink c = new RouterLink("👩 Clientes", ClienteView.class);
        RouterLink ci = new RouterLink("📅 Citas", CitaView.class);

        add(logo, titulo, m, c, ci);
    }
}
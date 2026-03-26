package com.example.vaadin;

import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.router.Route;


import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;

@Route("")
public class MainView extends VerticalLayout {

    private final TextField nameField = new TextField("Your name");
    private final Button greetButton = new Button("Send to REST API");
    private final Paragraph result = new Paragraph();

    public MainView() {
        add(new H1("Vaadin + REST Demo"), nameField, greetButton, result);

        greetButton.addClickListener(event -> {
            String name = nameField.getValue();
            String response = callRestApi(name);
            result.setText(response);
        });
    }

    private String callRestApi(String name) {
        try {
            String urlPath = "http://localhost:8080/api/users/" + name;
            URI uri = URI.create(urlPath);
            URL url = uri.toURL();

            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");

            BufferedReader reader =
                    new BufferedReader(new InputStreamReader(connection.getInputStream()));

            String line;
            StringBuilder response = new StringBuilder(" ");
            while ((line = reader.readLine()) != null) {
                response.append(line);
            }
            reader.close();
            return response.toString();
        } catch (Exception e) {
            return "Error contacting REST API: " + e.getMessage();
        }
    }
}

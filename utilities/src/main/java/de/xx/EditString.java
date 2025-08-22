package de.xx;

import java.time.LocalDate;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class EditString {

    public String editString(String str) {
        return str.toUpperCase() + " " + LocalDate.now();
    }
}

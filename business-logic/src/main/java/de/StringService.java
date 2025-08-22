package de;

import de.xx.EditString;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class StringService {
    @Inject
    EditString editString;

    public String toUpperCaseWithFromAhmad(String str) {
        str = "From Ahmad " + str;
        return editString.editString(str);
    }
}

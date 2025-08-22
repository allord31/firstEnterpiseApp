import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.LocalDate;

import org.jboss.weld.junit5.auto.AddBeanClasses;
import org.jboss.weld.junit5.auto.EnableAutoWeld;
import org.junit.jupiter.api.Test;

import de.xx.EditString;
import jakarta.inject.Inject;


@EnableAutoWeld
@AddBeanClasses(EditString.class)
public class EditStringTest {
    @Inject
    EditString editString;

    @Test
    public void editStringTest() {
        assertEquals(editString.editString("hello"), "HELLO " + LocalDate.now());
    }

    @Test
    public void editStringTest2() {
        assertEquals(editString.editString("hello"), "HELLO " + LocalDate.now());
    }
}

import de.StringService;
import jakarta.inject.Inject;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.LocalDate;

import org.jboss.weld.junit5.auto.AddBeanClasses;
import org.jboss.weld.junit5.auto.EnableAutoWeld;
import org.junit.jupiter.api.Test;
@EnableAutoWeld
@AddBeanClasses(StringService.class)
public class StringServiceTest {
    @Inject
    private StringService stringService;

    @Test
    public void StringService() {
        assertEquals(stringService.toUpperCaseWithFromAhmad("hello"), "FROM AHMAD HELLO " + LocalDate.now());
    }

}

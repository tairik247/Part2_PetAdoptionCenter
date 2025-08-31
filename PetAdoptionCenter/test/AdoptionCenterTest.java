import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class AdoptionCenterTest {

    @Test
    void testAddAndAdoptPet() {
        AdoptionCenter center = new AdoptionCenter(5);
        Pet dog = new Dog("Rocky", 4, "Bulldog");
        assertTrue(center.addPet(dog));

        assertNotNull(center.findPetByName("Rocky"));
        assertTrue(center.adoptPet("Rocky"));
        assertNull(center.findPetByName("Rocky"));
    }
}

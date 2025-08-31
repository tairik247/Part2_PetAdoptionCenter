import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class PetTest {

    @Test
    void testAdoptPet() {
        Pet pet = new Pet("Testy", 5, "Dog");
        assertFalse(pet.isAdopted());
        pet.adopt();
        assertTrue(pet.isAdopted());
    }
}

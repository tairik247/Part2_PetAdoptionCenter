public class AdoptionCenter {
    private Pet[] pets;
    private int count;

    public AdoptionCenter(int capacity) {
        pets = new Pet[capacity];
        count = 0;
    }

    public boolean addPet(Pet pet) {
        if (count < pets.length) {
            pets[count++] = pet;
            return true;
        }
        return false;
    }

    public Pet findPetByName(String name) {
        for (int i = 0; i < count; i++) {
            if (pets[i].getName().equalsIgnoreCase(name) && !pets[i].isAdopted()) {
                return pets[i];
            }
        }
        return null;
    }

    public boolean adoptPet(String name) {
        Pet pet = findPetByName(name);
        if (pet != null) {
            pet.adopt();
            return true;
        }
        return false;
    }

    public void showAvailablePets() {
        System.out.println("Available Pets:");
        for (int i = 0; i < count; i++) {
            if (!pets[i].isAdopted()) {
                System.out.println(pets[i]);
            }
        }
    }
}

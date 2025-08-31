public class Dog extends Pet {
    private String breed;

    public Dog(String name, int age, String breed) {
        super(name, age, "Dog");
        this.breed = breed;
    }

    public String getBreed() { return breed; }

    @Override
    public String toString() {
        return super.toString() + " Breed: " + breed;
    }
}

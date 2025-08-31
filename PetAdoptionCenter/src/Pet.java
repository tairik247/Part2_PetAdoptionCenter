public class Pet {
    private String name;
    private int age;
    private String type;
    private boolean adopted;

    public Pet(String name, int age, String type) {
        this.name = name;
        this.age = age;
        this.type = type;
        this.adopted = false;
    }

    public String getName() { return name; }
    public int getAge() { return age; }
    public String getType() { return type; }
    public boolean isAdopted() { return adopted; }

    public void adopt() { this.adopted = true; }

    @Override
    public String toString() {
        return name + " (" + type + ", " + age + " yrs) " + (adopted ? "[Adopted]" : "[Available]");
    }
}

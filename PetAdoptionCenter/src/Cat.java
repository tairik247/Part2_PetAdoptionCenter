public class Cat extends Pet {
    private boolean indoor;

    public Cat(String name, int age, boolean indoor) {
        super(name, age, "Cat");
        this.indoor = indoor;
    }

    public boolean isIndoor() { return indoor; }

    @Override
    public String toString() {
        return super.toString() + (indoor ? " [Indoor]" : " [Outdoor]");
    }
}

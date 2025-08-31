public class Bird extends Pet {
    private String color;

    public Bird(String name, int age, String color) {
        super(name, age, "Bird");
        this.color = color;
    }

    public String getColor() { return color; }

    @Override
    public String toString() {
        return super.toString() + " Color: " + color;
    }
}

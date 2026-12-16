public class Screen {
    private final TypeOfScreen type;
    private final double size;
    private final double weight;

    public Screen(TypeOfScreen type, double size, double weight) {
        this.type = type;
        this.size = size;
        this.weight = weight;
    }

    public TypeOfScreen getType() {
        return type;
    }

    public double getSize() {
        return size;
    }

    public double getWeight() {
        return weight;
    }

    public String toString() {
        return "Экран " + getType() + " " + getSize() + " дюймов";
    }
}


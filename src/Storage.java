public class Storage {
    private final TypeOfStorage type;
    private final String size;
    private final double weight;

    public Storage(TypeOfStorage type, String size, double weight) {
        this.type = type;
        this.size = size;
        this.weight = weight;
    }

    public TypeOfStorage getType() {
        return type;
    }

    public String getSize() {
        return size;
    }

    public double getWeight() {
        return weight;
    }

    public String toString() {
        return "Накопитель информации " + getType() + " " + getSize() + " МБ";
    }
}


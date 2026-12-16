public class Computer {
    private final String name;
    private final String vendor;

    private Processor processor;
    private Memory memory;
    private Storage storage;
    private Screen screen;
    private Keyboard keyboard;

    public Computer(String name, String vendor) {
    this.name = name;
    this.vendor = vendor;
    }
public String getName() {
        return name;
}
public String getVendor() {
        return vendor;
}
    public Processor getProcessor() {
        return processor;
    }

    public Memory getMemory() {
        return memory;
    }

    public Storage getStorage() {
        return storage;
    }

    public Screen getScreen() {
        return screen;
    }

    public Keyboard getKeyboard() {
        return keyboard;
    }

    public void setProcessor(Processor processor) {
        this.processor = processor;
    }

    public void setMemory(Memory memory) {
        this.memory = memory;
    }

    public void setStorage(Storage storage) {
        this.storage = storage;
    }

    public void setScreen(Screen screen) {
        this.screen = screen;
    }

    public void setKeyboard(Keyboard keyboard) {
        this.keyboard = keyboard;
    }

    public double getWeight() {
        double weight = 0;

        if (processor != null) weight = weight + processor.getWeight();
        if (memory != null) weight = weight + memory.getWeight();
        if (storage != null) weight = weight + storage.getWeight();
        if (screen != null) weight = weight + screen.getWeight();
        if (keyboard != null) weight = weight + keyboard.getWeight();

        return weight;
    }

    public String toString() {
        String string = "Компьютер " + getName() + " " + getVendor();

        if (processor != null) string += "\n" + processor;
        if (memory != null) string += "\n" + memory;
        if (storage != null) string += "\n" + storage;
        if (screen != null) string += "\n" + screen;
        if (keyboard != null) string += "\n" + keyboard;

        return string;
    }
}


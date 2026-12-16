public class Main {
    public static void main(String[] args) {
        Computer computer1 = new Computer("AppleIMac", "Apple");

        computer1.setProcessor(new Processor(1200, 8, "Apple Inc", 0.3));
        computer1.setMemory(new Memory("SSD", 512, 0.05));
        computer1.setStorage(new Storage(TypeOfStorage.HDD, "SSD", 1.03));
        computer1.setScreen(new Screen(TypeOfScreen.IPS, 15.6, 1.5));
        computer1.setKeyboard(new Keyboard("Magic Keyboard", true, 0.3));

        Computer computer2 = new Computer("Corsair One i500", "Corsair");

        computer2.setProcessor(new Processor(1200, 24, "Intel", 0.2));
        computer2.setMemory(new Memory("SSD", 256, 0.04));
        computer2.setScreen(new Screen(TypeOfScreen.TN, 10.2, 0.9));
        computer2.setKeyboard(new Keyboard("SteelSeries Apex Pro", false, 0.3));

        System.out.println(computer1);
        System.out.println("Вес компьютера " + computer1.getWeight());

        System.out.println(computer2);
        System.out.println("Вес компьютера " + computer2.getWeight());
    }
}

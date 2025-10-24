package mypackage;

public class Test {
    public static void main(String[] args) {
        Myclass math = new Myclass();
        double radius =10;
        System.out.println("Длина окружности: "  +
                2 * math.PI * radius + "\n");
        double base = 2, i = 1.5;
        System.out.println("|" + base + " + " + i + "i| = " + math.mod(base, i));
    }
}

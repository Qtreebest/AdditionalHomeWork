import java.util.Arrays;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        System.out.println("Task1");
        int a = -800_000;
        int b = -1_000_000;
        randomAB zus = new randomAB(a, b);
        int value = zus.getRandom();
        System.out.println(value);

        System.out.println("Task2");
        String n = "1111";
        Name tim = new Name(n);
        System.out.println(tim);
    }
}
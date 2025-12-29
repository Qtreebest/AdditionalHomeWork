import java.util.Random;
public class Main {
    public static void main(String[] args) {
        Random random = new Random();
        System.out.println("TaskR1");
        int A1 = 1;
        int A2 = 10;
        int A3 = random.nextInt(A2 - A1 + 1) + A1;
        System.out.println("Рандомное число " + A3);

        System.out.println();
        System.out.println("TaskR2");
        int B1 = 1;
        int B2 = 2;
        int B3 = random.nextInt(B2 - B1 + 1) + B1;
        if (B3 == 1){
            System.out.println("Орел");
        } else if (B3 == 2){
            System.out.println("Решка");
        } else {
            System.out.println("ERROR");
        }


        System.out.println();
        System.out.println("TaskR3");
        int C1 = 100;
        int C2 = 500;
        int C3 = random.nextInt(C2 - C1 + 1) + C1;
        if (C3 % 50 == 0){
            System.out.println("Бонус начислен");
        } else {
            System.out.println("Без бонуса");
        }
        System.out.println();
        System.out.println("taskR4");
        int number = 0;
        System.out.print("Пароль: ");
        while (number < 4){
            int D2 = random.nextInt(10);
            System.out.print(D2);
            number++;
        }


        System.out.println();
        System.out.println();
        System.out.println("TaskR5");
        int randomNumber = random.nextInt(20) + 1;
        int attempt;
        for (int i = 1; i <= 5; i++){
            attempt = random.nextInt(20)+1;
            if (attempt == randomNumber){
                System.out.println("Число угадано! Попытка №" + i);
                break;
            }
            if (i == 5){
                System.out.println("Число не угадано.");
            }
        }
    }
}
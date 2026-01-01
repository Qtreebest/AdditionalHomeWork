import java.util.Random;
public class Main {
    public static void main(String[] args) {
        System.out.println("Task1");
        Random random = new Random();
        int A = random.nextInt(20) + 1;
        if (A % 2 == 0){
            System.out.println("Число " + A + " четное число");
        } else {
            System.out.println("Число " + A + " не четное число");
        }


        System.out.println();
        System.out.println("Task2");
        double p = random.nextDouble() * 20;
        double d = random.nextDouble() * 20;
        double distP;
        double distD;
        System.out.printf("p = %.2f%nd = %.2f%n", p, d);
        if (p > 10){
            distP = p - 10;
        } else {
            distP = 10 - p;
        }


        if (d > 10){
            distD = d - 10;
        } else {
            distD = 10 - d;
        }

        if (distP > distD){
            System.out.println("d ближе к 10");
        } else if (distP < distD) {
            System.out.println("p ближе к 10");
        } else if (distP == distD) {
            System.out.println("d так же близко к 10 как и p");
        }

        System.out.println();
        System.out.println("Task3");
        int A1 = 3;
        int A2 = 158;
        int R = random.nextInt(A2 - A1 + 1) + A1;
        if (R >= 22 && R <= 99){
            System.out.println("Число " + R + " попало в отрезок (22;99)");
        }else{
            System.out.println("Число " + R + " не попало в отрезок (22;99)");
        }


        System.out.println();
        System.out.println("Task4");
        int min = 100;
        int max = 999;
        int rndm = random.nextInt(max - min + 1) + min;
        int a1 = rndm / 100;
        int a2 = (rndm % 100)/10;  //2 знак
        int a3 = rndm % 10; //3 знак
        System.out.println(rndm + " " + a1 + " " + a2 + " " + a3);
        if (a1 >= a2 && a1 >= a3) {
            System.out.println("В числе " + rndm + " самое большое " + a1);
        }else if (a2 >= a3 && a2 >= a1){
            System.out.println("В числе " + rndm + " самое большое " + a2);
        } else if (a3 >= a1 && a3 >= a2) {
            System.out.println("В числе " + rndm + " самое большое " + a3);
        }


        System.out.println();
        System.out.println("Task5");
        min = -100;
        max = 100;
        int a5 = random.nextInt(max - min + 1) + min;
        int b5 = random.nextInt(max - min + 1) + min;
        int c5 = random.nextInt(max - min + 1) + min;
        System.out.println(a5 + " " + b5 + " " + c5);
        if (a5 >= b5 && a5 >= c5){
            if (b5 >= c5){
                System.out.println("Самое большое - " + a5 + ". среднее - " + b5 + ", самое маленькое - " + c5);
            } else if (c5 > b5){
                System.out.println("Самое большое - " + a5 + ". среднее - " + c5 + ", самое маленькое - " + b5);
            }
        } else if (b5 >= a5 && b5 >= c5) {
            if (a5 >= c5) {
                System.out.println("Самое большое - " + b5 + ". среднее - " + a5 + ", самое маленькое - " + c5);
            } else if (c5 > b5) {
                System.out.println("Самое большое - " + b5 + ". среднее - " + c5 + ", самое маленькое - " + a5);
            }
        }else if (c5 >= a5 && c5 >= b5) {
            if (a5 >= b5) {
                System.out.println("Самое большое - " + c5 + ". среднее - " + a5 + ", самое маленькое - " + b5);
            } else if (b5 > a5) {
                System.out.println("Самое большое - " + c5 + ". среднее - " + b5 + ", самое маленькое - " + a5);
            }
        }


        System.out.println();
        System.out.println("Task6");
        min = 0;
        max = 28800;
        int second = random.nextInt(max - min + 1) + min;
        int hour = (second / 60) / 60;    //часов
        int minute = (second - (hour * 60 * 60)) / 60; //минут
        int second2 = second % 60;
        System.out.println("До конца дня " + hour + " часов " + minute + " минут " + second2 + " секунд. Всего секунд " + second);
    }
}
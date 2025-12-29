public class Main {
    public static void main(String[] args) {
        System.out.println("Task1.2.1");
        int A1 = 47;
        int A2 = 13;
        int A3 = A1 / A2;
        int A4 = A1 % A2;
        System.out.println("47/13 = " + A3 + " и " + A4 + " в остатке.");


        System.out.println();
        System.out.println("Task1.2.2");
        int B1 = 12;
        int B2 = B1 % 10;
        int B3 = B1 / 10;
        System.out.println("Сумма цифр числа " + B1 + " равна " + (B2 + B3));


        System.out.println();
        System.out.println("Task1.2.3");
        int C = 345;
        int C1 = C / 100;
        int C2 = (C % 100) / 10;
        int C3 = C % 10;
        System.out.println("Сумма цифр числа " + C + " равна " + (C1 + C2 + C3));


        System.out.println();
        System.out.println("Task1.2.4");
        int D1 = 4899;
        int D2 = 157;
        int D3 = D1 + D2;  // сумма двух покупок
        double D4 = D3 * 0.9;    // сумма с учетом скидки
        double D5 = D3 - D4;
        System.out.println("Сумма покупки со скидкой составляет " + D4 + " рублей. Сумма скидки составила " + D5 + " рублей." );


        System.out.println();
        System.out.println("Task1.2.5");
        int E1 = 73;  //цена апельсинов
        int E2 = 95;  //цена бананов
        double E3 = (E1 * 10 * 0.85) + (E2 * 2);
        System.out.println("Сумма покупки с учетом скидки составила " + E3 + " рублей.");

        int E4 = 2870; //цена шампанского
        int E5 = 27; //цена хлеба
        double E6 = (E4 * 7 * 0.5) + E5;
        System.out.println("Сумма покупки с учетом скидки составила " + E6 + " рублей.");

        int E7 = 436; //цена шампиньонов
        int E8 = 578; //цена белых грибов
        double E9 = (E7 * 2.5) + (E8 * 0.95 * 3.75);
        System.out.println("Сумма покупки с учетом скидки составила " + E9 + " рублей.");


        System.out.println();
        System.out.println("Task1.2.6");
        double x = 0.40;
        double y = 0.87;
        double xy1 = (11 * x) + y;
        double xy2 = (x + (10 * y)) - (15 * (x / y));
        System.out.println("11 * x + y = " + xy1);
        System.out.println("(x + 10 * y) - 15 * (x / y) = " + xy2);
    }
}
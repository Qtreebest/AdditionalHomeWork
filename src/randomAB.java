import java.util.Random;

public class randomAB {
    private int a;
    private int b;

    public randomAB(int a, int b) {
        this.a = a;
        this.b = b;
    }
    //первый вариант
    public int getRandom(){
        Random random = new Random();;
        if (a > b){
            return random.nextInt(a - b + 1) + b;
        }else if (b > a){
            return random.nextInt(b - a + 1) + a;
        }
        return a;
    }
}

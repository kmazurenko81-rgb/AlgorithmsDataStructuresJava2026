import java.util.Scanner;

public class task8520 {
    public static void main(String[] args) {
        // example below, replace it with your solution
        Scanner in = new Scanner(System.in);
        int x = in.nextInt();
        int y;
        if(x<5){
            y=x*x-3*x+4;
        }
        else{
            y=x+7;
        }
        System.out.println(y);

    }
}

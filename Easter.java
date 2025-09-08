import java.util.*;
public class Easter{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        //Input year
        System.out.print("Enter year: ");
        int year = scanner.nextInt();

        //Constants used in the algorithm
        int a = year % 19;
        int b = year / 100;
        int c = year % 100;
        int d = b / 4; 
        int e = b % 4;
        int f = (b + 8) / 25;
        int g = (b - f + 1) / 3;
        int h = (19 * a + b - d - g + 15) % 30;
        int i = c / 16;
        int k = c % 16;
        int r = (32 + 2 * e + 2 * i - h - k) % 7;
        int m = (a + 11 * h + 22 * r) / 451;
        int n= (h + r - 7 * m + 114)/31;
        int p = ((h + r - 7 * m + 114) % 31) + 1;
        //Display result
        System.out.println("a=" + a);
        System.out.println("b=" + b);
        System.out.println("c=" + c);
        System.out.println("d=" + d);
        System.out.println("e=" + e);
        System.out.println("f=" + f);
        System.out.println("g=" + g);
        System.out.println("h=" + h);
        System.out.println("i=" + i);
        System.out.println("k=" + k);
        System.out.println("r=" + r);
        System.out.println("m=" + m);
        System.out.println("n=" + n);
        System.out.println("p=" + p);
        System.out.println("Easter in " + year + " is on " + n + "/" + p);
    }
}
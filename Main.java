import java.util.Scanner;

public class Main {

    public static long fact(int num){
        long temp = 1;
        for(int i=1; i<=num; i++){
            temp = temp * i;
        }
        return temp;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int r = sc.nextInt();

        // int nfact = fact(n);
        // int nmrfact = fact(n-r);

        long result = fact(n)/fact(n-r);

        System.out.println(result);
        sc.close();
    }
}

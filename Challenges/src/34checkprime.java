import java.util.Scanner;

class checkprime33 {
    public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);
        System.out.println("welcome to check prime number");
        System.out.println("enter a number");
        int n = sc.nextInt();
        boolean isprime = isprime(n);
        if (isprime) {
            System.out.println("Prime number");
        }else  {
            System.out.println("Not Prime number");
        }
    }
    public static boolean isprime(int n) {
        int i = 2;
        while (i < n) {
            if (n % i == 0) {
                return false;
            }
            i++;
        }
        return true;
    }
}

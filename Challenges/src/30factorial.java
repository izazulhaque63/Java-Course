import java.util.Scanner;

class factorial30 {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Welcome to factorial");
        System.out.println("Please enter your number:");
        int num = input.nextInt();
        long fact = factorial(num);
        System.out.println("factorial is: " + fact);
    }

    public static long factorial(int num) {
        if (num < 2) {
            return 1;
        }
        long fact = 1;
        int i = 2;
        while (i <= num) {
            System.out.println(i);
            fact *= i;
            i++;
        }
        return fact;
    }
}


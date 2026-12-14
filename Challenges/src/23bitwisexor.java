import java.util.Scanner;
class bitwisexor {
    public static void main (String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("showcasing bitwise xor oprator");
        System.out.println("plese enter first number");
        int a = sc.nextInt();
        System.out.println("plese enter second number");
        int b = sc.nextInt();
        int result = a ^ b;
        System.out.println("the result is: " + result);
    }
}

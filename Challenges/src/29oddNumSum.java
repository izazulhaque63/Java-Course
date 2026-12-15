import java.util.Scanner;

class oddNumSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("welcome to odd sum");
        System.out.println("Please enter a number");
        int n = sc.nextInt();
        int sum = oddSum(n);
        System.out.println(sum);
    }
    public static int oddSum(int n){
        int sum = 0;
        int i = 1;
        while(i <= n){
            System.out.println(i);
            sum = sum + i;
           i = i + 2;
        }
        return sum;
    }
}

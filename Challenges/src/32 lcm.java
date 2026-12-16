import java.util.Scanner;

class lcm {
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
        System.out.println("welcome to lcm");
        System.out.println("plese enter a first number");
        int first = sc.nextInt();
        System.out.println("please enter a second number");
        int second = sc.nextInt();
        int lcm  = lcm(first,second);
        System.out.println("lcm = "+lcm);
    }
    public static int lcm(int first, int second) {
        int i = 1;
        while (true) {
            int factor = first *i;
            if (factor % second == 0) {
                return factor;
            }
            i++;
        }
    }
}

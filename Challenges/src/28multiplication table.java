import java.util.Scanner;

class multiplicationTable {
   public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
       System.out.println("welcome to multiplication tabe");
       System.out.println("enter the number of multiplication table");
       int num = sc.nextInt();
       printTable(num);
    }
    public static  void printTable(int num) {
       int i = 1;
       while (i <= 10) {
           System.out.println(num + "x" + i + "=" + (num * i));
           i++;
       }
    }
}

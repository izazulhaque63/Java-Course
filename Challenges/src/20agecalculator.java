import java.util.Scanner;

 class agecalculator {
   public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
       System.out.println("welcome to age checker");
        System.out.print("please Enter your age: ");
        int age = input.nextInt();

        if (age >= 65) {
            System.out.println("you are a senieor citizen");
        }else if (age >= 20) {
            System.out.println("you are an adult");
        }else if (age >= 13) {
            System.out.println("you are an teeneger");
        }else if (age >= 10) {
            System.out.println("you are an child");
        }else {
            System.out.println("you are an unknown");
        }


    }
}

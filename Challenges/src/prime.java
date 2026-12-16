public class prime {
    public static void main(String[] args) {
        int n = 5;
        int i = 2;
        while (i < 5){
            System.out.println(i);
            i++;
        }
            if (n % i == 0){
                System.out.println("not prime");
            }else if (n % i != 0){
                System.out.println(" prime");
            }


    }
}

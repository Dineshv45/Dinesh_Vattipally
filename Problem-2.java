import java.util.Scanner;

class Problem2 {
    public static void main(String[] args) {
        Scanner in  = new Scanner(System.in);

        System.out.print("Enter a number : ");
        int a = in.nextInt();

        for(int i = 0; i < a; i++) {
            System.out.print(2*i + 1);
            if(i != a - 1) System.out.print(", ");
        }
        in.close();
    }   
}

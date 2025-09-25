import java.util.Scanner;

class Problem3 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Enter a number : ");
        int a = in.nextInt();

        int x = (a % 2 == 0) ? (a-1 ):a;

        for (int count = 0; count < x; count++) {
            if (count != 0) System.out.print(", ");
            System.out.print(2 * count + 1); // generates 1, 3, 5, 7...
        }

        in.close();
    }
}

// File: Problem-4.java
import java.util.Scanner;
import java.util.HashMap;

class Problem4 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Enter numbers separated by space: ");
        String[] input = in.nextLine().split(" ");
        
        int[] numbers = new int[input.length];
        for(int i = 0; i < input.length; i++) 
        numbers[i] = Integer.parseInt(input[i]);
        
        HashMap<Integer, Integer> count = new HashMap<>();
        for(int i = 1; i <= 9; i++) count.put(i, 0);
        
        for(int num : numbers) {
            for(int i = 1; i <= 9; i++) {
                if(num % i == 0) count.put(i, count.get(i) + 1);
            }
        }
        
        System.out.println(count);

        in.close();
    }
}

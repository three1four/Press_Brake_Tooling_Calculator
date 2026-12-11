import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class Main {
    static int[] tools = {10, 15, 20, 50, 100, 200, 300, 415, 830}; //available tools in mm

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Required Length in inches: ");
        float length = sc.nextFloat();
        int lengthMM = (int) (length*25.4);

        System.out.println("The total length is: " + lengthMM+"mm");
        //calculateGreedy(lengthMM);
        calculateDP(lengthMM);
    }

    //add check for under 5mm or not
    private static void calculateDP(int length) {
        int [] dp = new int [length+1];
        Arrays.fill(dp, length+1);
        dp[0]=0;
        for (int i = 1; i <= length; i++) {

                for(int tool:tools) {
                    if (tool <= i) {
                        dp[i] = Math.min(dp[i], 1 + dp[i - tool]);
                    }

                }
            }
        length -= length % 5;

        System.out.println(dp[length]);



    }


    private static void calculateGreedy(int length) {
        List<Integer> usedTools = new ArrayList<>();
        int currentLength = 0;
        for (int i = tools.length - 1; i >= 0; i--) {
            while (tools[i]+currentLength <= length) {
                currentLength+=tools[i];
                usedTools.add(tools[i]);
            }
    }
        System.out.println("Found Length: "+currentLength + "\nTools Used:");
        System.out.println(usedTools);


    }
}
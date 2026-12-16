import javafx.application.Application;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

import static javafx.application.Application.launch;

public class Main {
    static int[] tools = {10, 15, 20, 50, 100, 200, 300, 415, 830}; //available tools in mm
    static List<Integer> toolOut = new ArrayList<>();

    public static void main(String[] args) {
        Application.launch(gui.class, args);
        Scanner sc = new Scanner(System.in);

        System.out.print("Required Length in inches: ");
        float length = sc.nextFloat();
        int lengthMM = (int) (length*25.4);

        System.out.println("The total length is: " + lengthMM+"mm");
        //calculateGreedy(lengthMM);
        calculateDP(lengthMM);
    }

    private static void calculateDP(int length) {
        toolOut.clear();
        length -= length % 5;

        int[] dp = new int[length + 1]; //array for each individual length
        int [] usedTools = new int [length + 1];
        Arrays.fill(dp, length + 1);
        dp[0] = 0; //dp array would now be [0,length+1,length+1,...] -> 0 is base case since tools for length 0 is always 0, construct to target length from that
        for (int i = 1; i <= length; i++) { //starting from length 1 (0 is known) test if each tool fits within this length

            for (int tool : tools) { //for each tool
                if (tool <= i) { //test if fits
                    if ((1 + dp[i - tool] < dp[i])) { //check if current tool uses fewer segments than previously recorded tool
                        dp[i] = 1 + dp[i - tool]; //EX -> if tool = 20 for i = 30 -> dp[30] = 1 + dp[30-20] -> since dp[10] = 1 + dp[10-10] = 1 -> dp[30] = 1 + 1 -> 2 segments
                        usedTools[i] = tool;
                    }
                }
            }
        }
        int remaining = length;

        if (dp[length]== (length+1)) {
            System.out.println("No tooling combination found");
            return;
        }

        while (remaining > 0) {
            toolOut.add(usedTools[remaining]);
            remaining-= usedTools[remaining];

        }
            System.out.println(dp[length]);

        System.out.println(toolOut);

        }


        private static void calculateGreedy ( int length){
            int currentLength = 0;
            List<Integer> usedTools = new ArrayList<>();
            for (int i = tools.length - 1; i >= 0; i--) {
                while (tools[i] + currentLength <= length) {
                    currentLength += tools[i];
                    usedTools.add(tools[i]);
                }
            }
            System.out.println("Found Length: " + currentLength + "\nTools Used:");
            System.out.println(usedTools);


        }
    }

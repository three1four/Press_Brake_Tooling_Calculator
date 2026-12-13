import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Required Length in inches: ");
        float length = sc.nextFloat();
        int lengthMM = (int) (length*25.4);

        System.out.println("The total length is: " + lengthMM+"mm");
        calculateGreedy(lengthMM);





    }


    private static void calculateGreedy(int length) {
        int[] tools = {10, 15, 20, 50, 100, 200, 300, 415, 830}; //available tools in mm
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
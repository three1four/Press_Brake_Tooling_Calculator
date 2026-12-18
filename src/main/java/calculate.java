import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class calculate {
    int[] tools = {10, 15, 20, 50, 100, 200, 300, 415, 830}; //available tools in mm
    List<Integer> toolOut = new ArrayList<>();
    int length;
    int tolerance;
    int target;

    public calculate(float lengthFL, int tolerance){
        length = (int) (lengthFL*25.4);
        this.tolerance = tolerance;
    }
    public int getLength(){
        return length;
    }
    public int getTarget() {return target;}
    public List <Integer> getToolOut () {return List.copyOf(toolOut);}
    public String calculateDP() {
        String str = "[ ";

        toolOut.clear();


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
        for (int i = tolerance; i > 0 && remaining > 1; i--) {
            if (dp[remaining] != (length + 1)) {
                break;
            }
                remaining--;
        }


        if (dp[remaining] == (length+1)) {
            target = remaining;
            return "No such tooling";
        }
        target = remaining;


        while (remaining > 0) {
            toolOut.add(usedTools[remaining]);
            remaining-= usedTools[remaining];

        }
        for(int tool:toolOut) {
            str = str.concat(String.valueOf(tool)) + " ";
        }
        return str.concat("]");
    }
    //calculateGreedy(lengthMM);
    /*public void calculateGreedy ( int length){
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


     */

    }



import java.util.Scanner;
public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Required Length in inches: ");
        int length = sc.nextInt();

        System.out.println("The total length is: " + length);
        calculate(length);





    }


    private static int calculate(int length) {
        int [] tools = {10, 15, 20, 50, 100, 200, 300, 415, 830}; //available tools in mm

        System.out.println("Available tools: ");

        for (int tool: tools) {
            System.out.println(tool);
        }



        return 5; //placeholder
    }
}
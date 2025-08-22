
package test1;

import java.util.Scanner;

public class Test1 {
    public static void main(String[] args) {
        
        
        Scanner input = new Scanner(System.in);
        
        
        double prelimScore;
        double midtermScore;
        double totalAverage;
       
        System.out.print("Enter Prelim score: ");
        prelimScore = input.nextDouble();
       
        System.out.print("Enter Midterm score: ");
        midtermScore = input.nextDouble();
        
        totalAverage = (prelimScore + midtermScore) / 2;
        
        System.out.printf("Total average: %.2f%n", totalAverage);
        
        input.close();
    }
}

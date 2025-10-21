/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package fitnessprogresstracker;

import java.util.Scanner;

public class FitnessProgressTracker {

    
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        
        //3 user over 7 days
        int[][] steps = new int[3][7];
        
        //input tracker
       // for(int user = 0; user < 3; user++){ //outer loop - each user
           // for (int day = 0; day < 7; day++){ //inner loop- each day
                // input or calculation
                
            //}
        //}
        
            
        // step2 : input steps for each user/day 
        for (int user =0; user < steps.length;user++ ){
            System.out.println("Enter steps for " + (user + 1) + ":");
            for(int day = 0; day < steps[user].length; day++){
                System.out.println("Day" + (day + 1) + ":");
                steps[user][day] = input.nextInt();
            }
            System.out.println("");
        }
        
        //step 3: Calculate and display total steps per user
        System.out.println("\n=== Total Steps per User ===");
        for (int user = 0; user < steps.length; user++) {
            int totalSteps =0;
            for (int day = 0; day < steps [user].length; day++){
                totalSteps += steps[user][day];
            }
            System.out.println("User" + (user + 1) + ":" + totalSteps + "steps");
        }
        
        //step4: find highest single -day steps
        int maxSteps = steps[0][0];
        int bestUser= 0;
        int bestDay =0;
        
        for (int user =0; user < steps.length; user++){
            for (int day =0; day < steps[user].length; day++){
                if (steps[user][day] > maxSteps) {
                maxSteps= steps[user][day];
                bestUser = user;
                bestDay = day;
                }
            }
        }
        
        //step 5: display highest single day step
        System.out.println("\nHighest single day steps:");
        System.out.println("User" + (bestUser +1)+ "on Day" + (bestDay + 1) + "with" + maxSteps + "steps");
        
        
    }
    
}

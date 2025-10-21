/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package fitnesstracker;

import java.util.Scanner;
public class FitnessTracker {

    
    public static void main(String[] args) {
       Scanner input = new Scanner(System.in);
       
       //1= create users (stored in an array)
       User[] users = new User[2];
       users[0] = new User("Hope", 21, 55);
       users[1] = new User("Sandile" , 26, 78);
       
       //2= Assign workouts for each user (2D array)
       Workout[][] workouts =new Workout[users.length][3];
       
       workouts[0][0]= new CardioWorkout(30);
       workouts[0][1]= new CardioWorkout(40);
       workouts[0][2]= new CardioWorkout(20);
       
       workouts[1][0]= new CardioWorkout(50);
       workouts[1][1]= new CardioWorkout(25);
       workouts[1][2]= new CardioWorkout(35);
       
       //3 = generate report
       double totalCalories = 0;
       
        System.out.println("===== Fitness Tracker Report =====");
        
        //loop through all users (ARRAY + LOOP usage
        for (int i = 0; i < users.length; i++){
        double userCalories = 0;
        
        // Display user details
            System.out.println("\nUser: " + users[i].getName());
            System.out.println("Age: " + users[i].getAge() + ", Weight: " + users[i].getWeight() + "kg");
            System.out.println("Workouts:");
            
            // Loop through each user's workouts
            for (int j = 0; j < workouts[i].length; j++) {
                double calories = workouts[i][j].calculateCalories(users[i]); // Polymorphism
                userCalories += calories;
                // Print details of each workout
                System.out.println("- " + workouts[i][j].getType() + " (" + workouts[i][j].getDuration() + " min) : " + calories + " cal");
            }

           // Add user’s total calories to system total
            totalCalories += userCalories;
            System.out.println(">> Total Calories Burned by " + users[i].getName() + ": " + userCalories + " cal");
        }
       // Final overall report
        System.out.println("\n===== Overall Report =====");
        System.out.println("Total Calories Burned by All Users: " + totalCalories + " cal");
        System.out.println("=================================");
    }
        
    }
    


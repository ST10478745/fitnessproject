/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fitnesstracker;

/**
 *
 * @author KatlegoMabe
 */
public class StrengthWorkout extends Workout {
    
    //constructor calls the parent constructor 
    // Constructor calls the parent constructor
    public StrengthWorkout(int duration) {
        super("Strength", duration);
    }

    @Override
    public double calculateCalories(User user) {
        return duration * (0.06 * user.getWeight()); // Uses protected field from Workout
    }
}

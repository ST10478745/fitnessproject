/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fitnesstracker;


public class CardioWorkout extends Workout{
    
    //constructor calls the parent construtor using super()
    public CardioWorkout(int duration){
        super("Cardio", duration);
    }
    
    @Override 
    public double calculateCalories(User user) {
        //cardio formula
        return duration * (0.08 * user.getWeight());
    }
}

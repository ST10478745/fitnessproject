/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fitnesstracker;

/**
 *
 * @author KatlegoMabe
 */
public class Workout {
    //type of workout
    protected String type;
    //duration in minutes
    protected int duration;
    
    //Constructor
public Workout(String type, int duration){
    this.type = type;
    this.duration = duration;
}
    
   //default calories  
public double calculateCalories(User user){
    return duration *5;
 }

//getters
public String getType(){
    return type;
}
public int getDuration(){
    return duration;
}
}

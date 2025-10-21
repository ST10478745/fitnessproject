/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fitnesstracker;

/**
 *
 * @author KatlegoMabe
 */
public class User {
    
    private String name;
    private int age;
    private double weight;
    
    //constructor to initialize user details
    public User(String name, int age, double weight){
      this.name = name;
      this.age = age;
      this.weight = weight;
    
    }
    
    // getters (for controlledaccess to private fields)
    public String getName(){
        return name;
                }
    
    public int getAge(){
        return age;
    }
    
    public double getWeight(){
        return weight;
    }
}

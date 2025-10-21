/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package fitnesstracker;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author KatlegoMabe
 */
public class FitnessTrackerTest {
    // 1. Test User getters (User class)
    @Test
    public void testUserInfo() {
        User u = new User("Alice", 21, 60);
        assertEquals("Alice", u.getName());
        assertEquals(21, u.getAge());
        assertEquals(60.0, u.getWeight(), 0.1);
    }
   
    // 2. Test Cardio workout calories (CardioWorkout class)
    @Test
    public void testCardioCalories() {
        User u = new User("Alice", 21, 60); // 60kg
        Workout w = new CardioWorkout(30);  // 30 minutes
        double calories = w.calculateCalories(u);
        assertEquals(144.0, calories, 0.1);
        // Expected: 30 * (0.08 * 60) = 144
    }
// 3. Test Strength workout calories (StrengthWorkout class)
    @Test
    public void testStrengthCalories() {
        User u = new User("Bob", 25, 75); // 75kg
        Workout w = new StrengthWorkout(40); // 40 minutes
        double calories = w.calculateCalories(u);
        assertEquals(180.0, calories, 0.1);
        // Expected: 40 * (0.06 * 75) = 180
    }
    // 4. Test total calories across multiple workouts (array logic)
    @Test
    public void testTotalCaloriesWithArray() {
        User u = new User("Charlie", 30, 80); // 80kg
        Workout[] workouts = {
            new CardioWorkout(20),   // 20 * (0.08*80) = 128
            new StrengthWorkout(30)  // 30 * (0.06*80) = 144
        };
    double total = 0;
        for (Workout w : workouts) {
            total += w.calculateCalories(u);
        }

        assertEquals(272.0, total, 0.1); // 128 + 144 = 272
    }
        
}
    


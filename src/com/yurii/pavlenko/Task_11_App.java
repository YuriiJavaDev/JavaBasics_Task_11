package com.yurii.pavlenko;

/**
 * Task 11: Tracking hero health using increment and decrement operators.
 */

public class Task_11_App {
    public static void main(String[] args) {
        // Initial health level
        int heroHealth = 10;

        // Increase health by 1 using increment operator
        heroHealth++;
        System.out.println("Health after bonus: " + heroHealth + ", because the hero found the cure.");

        // Decrease health by 1 using decrement operator
        heroHealth--;
        System.out.println("Health after damage: " + heroHealth + ", because a brick fell on the hero.");
    }
}
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package consoleapp;

/**
 *
 * @author Alex
 */
public class ConsoleApp {

    
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Stadiums
        String[] stadiums = {"KingsMead", "St George", "Wanderers"};
        // Batsmen
        String[] batsmen = {"Jacques Kallis", "Hashim Amla", "AB de Villiers"};

        // 2D array for runs: [stadium][batsman]
        int[][] runs = {
            {5000, 3800, 4200}, // KingsMead
            {3500, 3700, 3900}, // St George
            {6200, 5000, 5200}  // Wanderers
        };

        // Print table header
        System.out.printf("%-12s %-15s %-15s %-15s%n", "", batsmen[0], batsmen[1], batsmen[2]);
        System.out.println("-------------------------------------------------------------");

        // Print stadium rows with runs
        for (int i = 0; i < stadiums.length; i++) {
            System.out.printf("%-12s", stadiums[i]);
            for (int j = 0; j < batsmen.length; j++) {
                System.out.printf(" %-15d", runs[i][j]);
            }
            System.out.println();
        }

        // Print totals per batsman
        System.out.println("\nTotals:");
        for (int j = 0; j < batsmen.length; j++) {
            int total = 0;
            for (int i = 0; i < stadiums.length; i++) {
                total += runs[i][j];
            }
            System.out.printf("%-15s: %d%n", batsmen[j], total);
        }
    }
    
}

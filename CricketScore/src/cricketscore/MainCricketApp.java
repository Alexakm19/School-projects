/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cricketscore;
import javax.swing.JOptionPane;

/**
 *
 * @author Alex
 */
// Main program
public class MainCricketApp {
    public static void main(String[] args) {
        
        // Collect scores using JOptionPane
        CricketScore.CricketScore[] scores = new CricketScore.CricketScore[9];

        scores[0] = new CricketScore.CricketScore("Jacques Kallis", "Kingsmead",
                Integer.parseInt(JOptionPane.showInputDialog("Enter runs scored by Jacques Kallis at Kingsmead")));
        scores[1] = new CricketScore.CricketScore("Hashim Amla", "Kingsmead",
                Integer.parseInt(JOptionPane.showInputDialog("Enter runs scored by Hashim Amla at Kingsmead")));
        scores[2] = new CricketScore.CricketScore("AB de Villiers", "Kingsmead",
                Integer.parseInt(JOptionPane.showInputDialog("Enter runs scored by AB de Villiers at Kingsmead")));

        scores[3] = new CricketScore.CricketScore("Jacques Kallis", "St George’s",
                Integer.parseInt(JOptionPane.showInputDialog("Enter runs scored by Jacques Kallis at St George’s")));
        scores[4] = new CricketScore.CricketScore("Hashim Amla", "St George’s",
                Integer.parseInt(JOptionPane.showInputDialog("Enter runs scored by Hashim Amla at St George’s")));
        scores[5] = new CricketScore.CricketScore("AB de Villiers", "St George’s",
                Integer.parseInt(JOptionPane.showInputDialog("Enter runs scored by AB de Villiers at St George’s")));

        scores[6] = new CricketScore.CricketScore("Jacques Kallis", "Wanderers",
                Integer.parseInt(JOptionPane.showInputDialog("Enter runs scored by Jacques Kallis at Wanderers")));
        scores[7] = new CricketScore.CricketScore("Hashim Amla", "Wanderers",
                Integer.parseInt(JOptionPane.showInputDialog("Enter runs scored by Hashim Amla at Wanderers")));
        scores[8] = new CricketScore.CricketScore("AB de Villiers", "Wanderers",
                Integer.parseInt(JOptionPane.showInputDialog("Enter runs scored by AB de Villiers at Wanderers")));
        
        // Print report in table format
        System.out.println("\n================ CRICKET SCORE REPORT ================");
        System.out.printf("%-20s %-12s %-12s\n", "Player", "Stadium", "Runs");
        System.out.println("------------------------------------------------------");

        for (CricketScore.CricketScore score : scores) {
            System.out.printf("%-20s %-12s %-12d\n", score.getBatsman(), score.getStadium(), score.getRunsScored());
        }
    }
}

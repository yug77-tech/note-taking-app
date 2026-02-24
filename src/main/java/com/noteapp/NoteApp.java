package com.noteapp;

/**
 * Main entry point for the Note-Taking Application
 * This class can be used as an alternative entry point
 */
public class NoteApp {
    public static void main(String[] args) {
        // Set system look and feel for better native appearance
        try {
            javax.swing.UIManager.setLookAndFeel(
                javax.swing.UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            System.err.println("Could not set system look and feel: " + e.getMessage());
        }
        
        // Launch the GUI on the Event Dispatch Thread
        javax.swing.SwingUtilities.invokeLater(() -> {
            com.noteapp.ui.NoteAppGUI app = new com.noteapp.ui.NoteAppGUI();
            app.setVisible(true);
            
            // Welcome message
            System.out.println("========================================");
            System.out.println("  Note-Taking Application Started!");
            System.out.println("========================================");
            System.out.println("Version: 1.0");
            System.out.println("Author: Java Developer Intern");
            System.out.println("========================================");
        });
    }
}

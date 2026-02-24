package com.noteapp.service;

import com.noteapp.model.Note;
import java.io.*;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Service class for managing notes - CRUD operations and persistence
 */
public class NoteService {
    private List<Note> notes;
    private static final String DATA_FILE = "notes_data.ser";
    
    public NoteService() {
        notes = new ArrayList<>();
        loadNotes();
    }
    
    /**
     * Create a new note
     */
    public Note createNote(String title, String content, String category) {
        Note note = new Note(title, content, category);
        notes.add(note);
        saveNotes();
        return note;
    }
    
    /**
     * Get all notes
     */
    public List<Note> getAllNotes() {
        return new ArrayList<>(notes);
    }
    
    /**
     * Get notes sorted by modification date (most recent first)
     */
    public List<Note> getNotesSortedByDate() {
        return notes.stream()
                .sorted((n1, n2) -> n2.getModifiedDate().compareTo(n1.getModifiedDate()))
                .collect(Collectors.toList());
    }
    
    /**
     * Get pinned notes
     */
    public List<Note> getPinnedNotes() {
        return notes.stream()
                .filter(Note::isPinned)
                .sorted((n1, n2) -> n2.getModifiedDate().compareTo(n1.getModifiedDate()))
                .collect(Collectors.toList());
    }
    
    /**
     * Get unpinned notes
     */
    public List<Note> getUnpinnedNotes() {
        return notes.stream()
                .filter(note -> !note.isPinned())
                .sorted((n1, n2) -> n2.getModifiedDate().compareTo(n1.getModifiedDate()))
                .collect(Collectors.toList());
    }
    
    /**
     * Get note by ID
     */
    public Note getNoteById(String id) {
        return notes.stream()
                .filter(note -> note.getId().equals(id))
                .findFirst()
                .orElse(null);
    }
    
    /**
     * Update an existing note
     */
    public boolean updateNote(String id, String title, String content, String category) {
        Note note = getNoteById(id);
        if (note != null) {
            note.setTitle(title);
            note.setContent(content);
            note.setCategory(category);
            saveNotes();
            return true;
        }
        return false;
    }
    
    /**
     * Delete a note
     */
    public boolean deleteNote(String id) {
        Note note = getNoteById(id);
        if (note != null) {
            notes.remove(note);
            saveNotes();
            return true;
        }
        return false;
    }
    
    /**
     * Toggle pin status of a note
     */
    public boolean togglePin(String id) {
        Note note = getNoteById(id);
        if (note != null) {
            note.setPinned(!note.isPinned());
            saveNotes();
            return true;
        }
        return false;
    }
    
    /**
     * Search notes by keyword (searches in title and content)
     */
    public List<Note> searchNotes(String keyword) {
        String lowerKeyword = keyword.toLowerCase();
        return notes.stream()
                .filter(note -> 
                    note.getTitle().toLowerCase().contains(lowerKeyword) ||
                    note.getContent().toLowerCase().contains(lowerKeyword))
                .sorted((n1, n2) -> n2.getModifiedDate().compareTo(n1.getModifiedDate()))
                .collect(Collectors.toList());
    }
    
    /**
     * Filter notes by category
     */
    public List<Note> filterByCategory(String category) {
        if (category == null || category.equals("All Categories")) {
            return getNotesSortedByDate();
        }
        return notes.stream()
                .filter(note -> note.getCategory().equals(category))
                .sorted((n1, n2) -> n2.getModifiedDate().compareTo(n1.getModifiedDate()))
                .collect(Collectors.toList());
    }
    
    /**
     * Get all unique categories
     */
    public Set<String> getAllCategories() {
        return notes.stream()
                .map(Note::getCategory)
                .collect(Collectors.toSet());
    }
    
    /**
     * Get note count
     */
    public int getNoteCount() {
        return notes.size();
    }
    
    /**
     * Save notes to file
     */
    private void saveNotes() {
        try (ObjectOutputStream oos = new ObjectOutputStream(
                new FileOutputStream(DATA_FILE))) {
            oos.writeObject(notes);
        } catch (IOException e) {
            System.err.println("Error saving notes: " + e.getMessage());
        }
    }
    
    /**
     * Load notes from file
     */
    @SuppressWarnings("unchecked")
    private void loadNotes() {
        File file = new File(DATA_FILE);
        if (file.exists()) {
            try (ObjectInputStream ois = new ObjectInputStream(
                    new FileInputStream(DATA_FILE))) {
                notes = (List<Note>) ois.readObject();
            } catch (IOException | ClassNotFoundException e) {
                System.err.println("Error loading notes: " + e.getMessage());
                notes = new ArrayList<>();
            }
        }
    }
    
    /**
     * Export notes to text file
     */
    public boolean exportToText(String filePath) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filePath))) {
            writer.println("========================================");
            writer.println("       NOTE-TAKING APP EXPORT");
            writer.println("========================================");
            writer.println();
            
            for (Note note : getNotesSortedByDate()) {
                writer.println("Title: " + note.getTitle());
                writer.println("Category: " + note.getCategory());
                writer.println("Created: " + note.getFormattedCreatedDate());
                writer.println("Modified: " + note.getFormattedModifiedDate());
                writer.println("Pinned: " + (note.isPinned() ? "Yes" : "No"));
                writer.println();
                writer.println("Content:");
                writer.println(note.getContent());
                writer.println();
                writer.println("----------------------------------------");
                writer.println();
            }
            return true;
        } catch (IOException e) {
            System.err.println("Error exporting notes: " + e.getMessage());
            return false;
        }
    }
}

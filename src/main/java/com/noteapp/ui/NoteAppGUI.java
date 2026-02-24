package com.noteapp.ui;

import com.noteapp.model.Note;
import com.noteapp.service.NoteService;
import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

/**
 * Main GUI class for the Note-Taking Application
 */
public class NoteAppGUI extends JFrame {
    private NoteService noteService;
    private JPanel notesPanel;
    private JTextField searchField;
    private JComboBox<String> categoryFilter;
    private JLabel statusLabel;
    private Note currentSelectedNote;
    
    // Colors
    private static final Color PRIMARY_COLOR = new Color(41, 128, 185);
    private static final Color SECONDARY_COLOR = new Color(52, 152, 219);
    private static final Color BACKGROUND_COLOR = new Color(236, 240, 241);
    private static final Color CARD_COLOR = Color.WHITE;
    private static final Color TEXT_COLOR = new Color(44, 62, 80);
    private static final Color PIN_COLOR = new Color(231, 76, 60);
    
    public NoteAppGUI() {
        noteService = new NoteService();
        initializeUI();
        refreshNotesList();
    }
    
    private void initializeUI() {
        setTitle("My Notes - Note-Taking Application");
        setSize(1200, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        // Main layout
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(BACKGROUND_COLOR);
        
        // Top Panel - Header and Controls
        add(createTopPanel(), BorderLayout.NORTH);
        
        // Center Panel - Notes Display
        add(createCenterPanel(), BorderLayout.CENTER);
        
        // Bottom Panel - Status Bar
        add(createBottomPanel(), BorderLayout.SOUTH);
    }
    
    private JPanel createTopPanel() {
        JPanel topPanel = new JPanel(new BorderLayout(10, 10));
        topPanel.setBackground(PRIMARY_COLOR);
        topPanel.setBorder(new EmptyBorder(15, 20, 15, 20));
        
        // Title
        JLabel titleLabel = new JLabel("📝 My Notes");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 28));
        titleLabel.setForeground(Color.WHITE);
        topPanel.add(titleLabel, BorderLayout.WEST);
        
        // Control Panel
        JPanel controlPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        controlPanel.setOpaque(false);
        
        // Search
        searchField = new JTextField(20);
        searchField.setFont(new Font("Arial", Font.PLAIN, 14));
        searchField.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(Color.WHITE, 1),
            new EmptyBorder(5, 10, 5, 10)
        ));
        searchField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                performSearch();
            }
        });
        
        JLabel searchLabel = new JLabel("🔍");
        searchLabel.setFont(new Font("Arial", Font.PLAIN, 18));
        searchLabel.setForeground(Color.WHITE);
        
        // Category Filter
        categoryFilter = new JComboBox<>();
        categoryFilter.setFont(new Font("Arial", Font.PLAIN, 14));
        categoryFilter.addActionListener(e -> filterByCategory());
        updateCategoryFilter();
        
        // New Note Button
        JButton newNoteBtn = createStyledButton("+ New Note", SECONDARY_COLOR);
        newNoteBtn.addActionListener(e -> showNoteDialog(null));
        
        // Export Button
        JButton exportBtn = createStyledButton("📤 Export", new Color(46, 204, 113));
        exportBtn.addActionListener(e -> exportNotes());
        
        controlPanel.add(searchLabel);
        controlPanel.add(searchField);
        controlPanel.add(new JLabel(" "));
        controlPanel.add(categoryFilter);
        controlPanel.add(new JLabel(" "));
        controlPanel.add(newNoteBtn);
        controlPanel.add(exportBtn);
        
        topPanel.add(controlPanel, BorderLayout.EAST);
        
        return topPanel;
    }
    
    private JPanel createCenterPanel() {
        JPanel centerPanel = new JPanel(new BorderLayout(10, 10));
        centerPanel.setBackground(BACKGROUND_COLOR);
        centerPanel.setBorder(new EmptyBorder(20, 20, 20, 20));
        
        // Notes Panel with scroll
        notesPanel = new JPanel();
        notesPanel.setLayout(new BoxLayout(notesPanel, BoxLayout.Y_AXIS));
        notesPanel.setBackground(BACKGROUND_COLOR);
        
        JScrollPane scrollPane = new JScrollPane(notesPanel);
        scrollPane.setBorder(null);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        
        centerPanel.add(scrollPane, BorderLayout.CENTER);
        
        return centerPanel;
    }
    
    private JPanel createBottomPanel() {
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        bottomPanel.setBackground(Color.WHITE);
        bottomPanel.setBorder(new EmptyBorder(10, 20, 10, 20));
        
        statusLabel = new JLabel("Ready");
        statusLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        statusLabel.setForeground(TEXT_COLOR);
        bottomPanel.add(statusLabel);
        
        return bottomPanel;
    }
    
    private JButton createStyledButton(String text, Color bgColor) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setBackground(bgColor);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setBorder(new EmptyBorder(8, 15, 8, 15));
        
        // Hover effect
        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                button.setBackground(bgColor.darker());
            }
            
            @Override
            public void mouseExited(MouseEvent e) {
                button.setBackground(bgColor);
            }
        });
        
        return button;
    }
    
    private void refreshNotesList() {
        notesPanel.removeAll();
        
        List<Note> pinnedNotes = noteService.getPinnedNotes();
        List<Note> unpinnedNotes = noteService.getUnpinnedNotes();
        
        // Add pinned notes section
        if (!pinnedNotes.isEmpty()) {
            JLabel pinnedLabel = new JLabel("📌 Pinned Notes");
            pinnedLabel.setFont(new Font("Arial", Font.BOLD, 16));
            pinnedLabel.setForeground(TEXT_COLOR);
            pinnedLabel.setBorder(new EmptyBorder(0, 5, 10, 0));
            pinnedLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
            notesPanel.add(pinnedLabel);
            
            for (Note note : pinnedNotes) {
                notesPanel.add(createNoteCard(note));
                notesPanel.add(Box.createRigidArea(new Dimension(0, 10)));
            }
            
            notesPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        }
        
        // Add other notes section
        if (!unpinnedNotes.isEmpty()) {
            JLabel otherLabel = new JLabel("📄 All Notes");
            otherLabel.setFont(new Font("Arial", Font.BOLD, 16));
            otherLabel.setForeground(TEXT_COLOR);
            otherLabel.setBorder(new EmptyBorder(0, 5, 10, 0));
            otherLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
            notesPanel.add(otherLabel);
            
            for (Note note : unpinnedNotes) {
                notesPanel.add(createNoteCard(note));
                notesPanel.add(Box.createRigidArea(new Dimension(0, 10)));
            }
        }
        
        // Empty state
        if (pinnedNotes.isEmpty() && unpinnedNotes.isEmpty()) {
            JLabel emptyLabel = new JLabel("<html><div style='text-align: center;'>" +
                    "<h2>📝 No notes yet!</h2>" +
                    "<p>Click 'New Note' to create your first note</p></div></html>");
            emptyLabel.setHorizontalAlignment(SwingConstants.CENTER);
            emptyLabel.setFont(new Font("Arial", Font.PLAIN, 16));
            emptyLabel.setForeground(Color.GRAY);
            notesPanel.add(Box.createVerticalGlue());
            notesPanel.add(emptyLabel);
            notesPanel.add(Box.createVerticalGlue());
        }
        
        updateStatusBar();
        notesPanel.revalidate();
        notesPanel.repaint();
    }
    
    private JPanel createNoteCard(Note note) {
        JPanel card = new JPanel();
        card.setLayout(new BorderLayout(10, 10));
        card.setBackground(CARD_COLOR);
        card.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(new Color(189, 195, 199), 1, true),
            new EmptyBorder(15, 15, 15, 15)
        ));
        card.setMaximumSize(new Dimension(Integer.MAX_VALUE, 120));
        card.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        // Left side - Content
        JPanel contentPanel = new JPanel(new BorderLayout(5, 5));
        contentPanel.setOpaque(false);
        
        // Title with pin indicator
        JLabel titleLabel = new JLabel(
            (note.isPinned() ? "📌 " : "") + note.getTitle()
        );
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));
        titleLabel.setForeground(note.isPinned() ? PIN_COLOR : TEXT_COLOR);
        
        // Preview content (truncated)
        String preview = note.getContent().length() > 100 
            ? note.getContent().substring(0, 100) + "..." 
            : note.getContent();
        JLabel contentLabel = new JLabel("<html>" + preview.replace("\n", "<br>") + "</html>");
        contentLabel.setFont(new Font("Arial", Font.PLAIN, 13));
        contentLabel.setForeground(Color.GRAY);
        
        contentPanel.add(titleLabel, BorderLayout.NORTH);
        contentPanel.add(contentLabel, BorderLayout.CENTER);
        
        // Bottom info
        JPanel infoPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        infoPanel.setOpaque(false);
        
        JLabel categoryLabel = new JLabel("🏷️ " + note.getCategory());
        categoryLabel.setFont(new Font("Arial", Font.PLAIN, 11));
        categoryLabel.setForeground(PRIMARY_COLOR);
        
        JLabel dateLabel = new JLabel("🕒 " + note.getFormattedModifiedDate());
        dateLabel.setFont(new Font("Arial", Font.PLAIN, 11));
        dateLabel.setForeground(Color.GRAY);
        
        infoPanel.add(categoryLabel);
        infoPanel.add(dateLabel);
        contentPanel.add(infoPanel, BorderLayout.SOUTH);
        
        // Right side - Action buttons
        JPanel actionPanel = new JPanel();
        actionPanel.setLayout(new BoxLayout(actionPanel, BoxLayout.Y_AXIS));
        actionPanel.setOpaque(false);
        
        JButton viewBtn = createActionButton("👁️", "View");
        JButton editBtn = createActionButton("✏️", "Edit");
        JButton pinBtn = createActionButton(note.isPinned() ? "📌" : "📍", "Pin/Unpin");
        JButton deleteBtn = createActionButton("🗑️", "Delete");
        
        viewBtn.addActionListener(e -> viewNote(note));
        editBtn.addActionListener(e -> showNoteDialog(note));
        pinBtn.addActionListener(e -> {
            noteService.togglePin(note.getId());
            refreshNotesList();
        });
        deleteBtn.addActionListener(e -> deleteNote(note));
        
        actionPanel.add(viewBtn);
        actionPanel.add(Box.createRigidArea(new Dimension(0, 5)));
        actionPanel.add(editBtn);
        actionPanel.add(Box.createRigidArea(new Dimension(0, 5)));
        actionPanel.add(pinBtn);
        actionPanel.add(Box.createRigidArea(new Dimension(0, 5)));
        actionPanel.add(deleteBtn);
        
        card.add(contentPanel, BorderLayout.CENTER);
        card.add(actionPanel, BorderLayout.EAST);
        
        // Click to view
        card.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    viewNote(note);
                }
            }
            
            @Override
            public void mouseEntered(MouseEvent e) {
                card.setBackground(new Color(245, 247, 250));
            }
            
            @Override
            public void mouseExited(MouseEvent e) {
                card.setBackground(CARD_COLOR);
            }
        });
        
        return card;
    }
    
    private JButton createActionButton(String emoji, String tooltip) {
        JButton button = new JButton(emoji);
        button.setFont(new Font("Arial", Font.PLAIN, 16));
        button.setToolTipText(tooltip);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setContentAreaFilled(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(40, 30));
        return button;
    }
    
    private void showNoteDialog(Note existingNote) {
        JDialog dialog = new JDialog(this, 
            existingNote == null ? "Create New Note" : "Edit Note", true);
        dialog.setSize(600, 620);
        dialog.setMinimumSize(new Dimension(500, 500));
        dialog.setLocationRelativeTo(this);
        dialog.setLayout(new BorderLayout(10, 10));
        
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(new EmptyBorder(20, 20, 20, 20));
        formPanel.setBackground(Color.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5, 5, 5, 5);
        
        // Title field
        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0;
        formPanel.add(new JLabel("Title:"), gbc);
        
        JTextField titleField = new JTextField(existingNote != null ? existingNote.getTitle() : "");
        titleField.setFont(new Font("Arial", Font.PLAIN, 14));
        gbc.gridx = 1; gbc.weightx = 1;
        formPanel.add(titleField, gbc);
        
        // Category field
        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0;
        formPanel.add(new JLabel("Category:"), gbc);
        
        JComboBox<String> categoryBox = new JComboBox<>(
            new String[]{"Personal", "Work", "Study", "Ideas", "Todo", "Other"});
        categoryBox.setEditable(true);
        categoryBox.setFont(new Font("Arial", Font.PLAIN, 14));
        if (existingNote != null) {
            categoryBox.setSelectedItem(existingNote.getCategory());
        }
        gbc.gridx = 1; gbc.weightx = 1;
        formPanel.add(categoryBox, gbc);
        
        // Content area
        gbc.gridx = 0; gbc.gridy = 2; gbc.weightx = 0;
        formPanel.add(new JLabel("Content:"), gbc);
        
        JTextArea contentArea = new JTextArea(
            existingNote != null ? existingNote.getContent() : "", 8, 40);
        contentArea.setFont(new Font("Arial", Font.PLAIN, 13));
        contentArea.setLineWrap(true);
        contentArea.setWrapStyleWord(true);
        JScrollPane scrollPane = new JScrollPane(contentArea);
        
        gbc.gridx = 1; gbc.gridy = 2; gbc.weightx = 1; gbc.weighty = 1;
        gbc.fill = GridBagConstraints.BOTH;
        formPanel.add(scrollPane, gbc);

        // Wrap form in scroll pane so button panel is always visible
        JScrollPane formScrollPane = new JScrollPane(formPanel);
        formScrollPane.setBorder(null);
        formScrollPane.getVerticalScrollBar().setUnitIncrement(16);

        // Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 12));
        buttonPanel.setBackground(new Color(245, 245, 245));
        buttonPanel.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, new Color(220, 220, 220)));

        JButton cancelBtn = createStyledButton("✕  Cancel", new Color(149, 165, 166));
        cancelBtn.setPreferredSize(new Dimension(130, 38));
        cancelBtn.setFont(new Font("Arial", Font.PLAIN, 14));

        JButton saveBtn = createStyledButton("💾  Save Note", new Color(39, 174, 96));
        saveBtn.setPreferredSize(new Dimension(150, 38));
        saveBtn.setFont(new Font("Arial", Font.BOLD, 14));

        saveBtn.addActionListener(e -> {
            String title = titleField.getText().trim();
            String content = contentArea.getText().trim();
            String category = categoryBox.getSelectedItem().toString().trim();
            
            if (title.isEmpty()) {
                JOptionPane.showMessageDialog(dialog, 
                    "Title cannot be empty!", "Validation Error", 
                    JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            if (existingNote == null) {
                noteService.createNote(title, content, category);
                showStatus("Note created successfully!");
            } else {
                noteService.updateNote(existingNote.getId(), title, content, category);
                showStatus("Note updated successfully!");
            }
            
            updateCategoryFilter();
            refreshNotesList();
            dialog.dispose();
        });
        
        cancelBtn.addActionListener(e -> dialog.dispose());
        
        buttonPanel.add(cancelBtn);
        buttonPanel.add(saveBtn);
        
        dialog.add(formScrollPane, BorderLayout.CENTER);
        dialog.add(buttonPanel, BorderLayout.SOUTH);
        dialog.setVisible(true);
    }
    
    private void viewNote(Note note) {
        JDialog dialog = new JDialog(this, "View Note", true);
        dialog.setSize(700, 600);
        dialog.setLocationRelativeTo(this);
        dialog.setLayout(new BorderLayout(10, 10));
        
        JPanel contentPanel = new JPanel(new BorderLayout(10, 10));
        contentPanel.setBorder(new EmptyBorder(20, 20, 20, 20));
        contentPanel.setBackground(Color.WHITE);
        
        // Header
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setOpaque(false);
        
        JLabel titleLabel = new JLabel(note.getTitle());
        titleLabel.setFont(new Font("Arial", Font.BOLD, 22));
        titleLabel.setForeground(TEXT_COLOR);
        
        JLabel categoryLabel = new JLabel("🏷️ " + note.getCategory());
        categoryLabel.setFont(new Font("Arial", Font.PLAIN, 13));
        categoryLabel.setForeground(PRIMARY_COLOR);
        
        headerPanel.add(titleLabel, BorderLayout.NORTH);
        headerPanel.add(categoryLabel, BorderLayout.SOUTH);
        
        // Metadata
        JPanel metaPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 5));
        metaPanel.setOpaque(false);
        metaPanel.add(new JLabel("Created: " + note.getFormattedCreatedDate()));
        metaPanel.add(new JLabel("|"));
        metaPanel.add(new JLabel("Modified: " + note.getFormattedModifiedDate()));
        
        // Content
        JTextArea contentArea = new JTextArea(note.getContent());
        contentArea.setFont(new Font("Arial", Font.PLAIN, 14));
        contentArea.setEditable(false);
        contentArea.setLineWrap(true);
        contentArea.setWrapStyleWord(true);
        contentArea.setBackground(Color.WHITE);
        JScrollPane scrollPane = new JScrollPane(contentArea);
        scrollPane.setBorder(new LineBorder(new Color(189, 195, 199), 1));
        
        contentPanel.add(headerPanel, BorderLayout.NORTH);
        contentPanel.add(metaPanel, BorderLayout.CENTER);
        contentPanel.add(scrollPane, BorderLayout.SOUTH);
        
        // Action buttons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));
        buttonPanel.setBackground(Color.WHITE);
        
        JButton editBtn = createStyledButton("Edit", PRIMARY_COLOR);
        JButton closeBtn = createStyledButton("Close", new Color(149, 165, 166));
        
        editBtn.addActionListener(e -> {
            dialog.dispose();
            showNoteDialog(note);
        });
        closeBtn.addActionListener(e -> dialog.dispose());
        
        buttonPanel.add(editBtn);
        buttonPanel.add(closeBtn);
        
        // Adjust layout
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBackground(Color.WHITE);
        mainPanel.add(contentPanel, BorderLayout.NORTH);
        
        JPanel scrollContentPanel = new JPanel(new BorderLayout());
        scrollContentPanel.setBackground(Color.WHITE);
        scrollContentPanel.setBorder(new EmptyBorder(0, 20, 20, 20));
        scrollContentPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(scrollContentPanel, BorderLayout.CENTER);
        
        dialog.add(mainPanel, BorderLayout.CENTER);
        dialog.add(buttonPanel, BorderLayout.SOUTH);
        dialog.setVisible(true);
    }
    
    private void deleteNote(Note note) {
        int result = JOptionPane.showConfirmDialog(this,
            "Are you sure you want to delete this note?\n\"" + note.getTitle() + "\"",
            "Confirm Deletion",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE);
        
        if (result == JOptionPane.YES_OPTION) {
            noteService.deleteNote(note.getId());
            showStatus("Note deleted successfully!");
            updateCategoryFilter();
            refreshNotesList();
        }
    }
    
    private void performSearch() {
        String keyword = searchField.getText().trim();
        notesPanel.removeAll();
        
        if (keyword.isEmpty()) {
            refreshNotesList();
            return;
        }
        
        List<Note> searchResults = noteService.searchNotes(keyword);
        
        if (searchResults.isEmpty()) {
            JLabel emptyLabel = new JLabel("No notes found for: " + keyword);
            emptyLabel.setForeground(Color.GRAY);
            notesPanel.add(emptyLabel);
        } else {
            for (Note note : searchResults) {
                notesPanel.add(createNoteCard(note));
                notesPanel.add(Box.createRigidArea(new Dimension(0, 10)));
            }
            showStatus("Found " + searchResults.size() + " note(s)");
        }
        
        notesPanel.revalidate();
        notesPanel.repaint();
    }
    
    private void filterByCategory() {
        if (notesPanel == null) return;
        String category = (String) categoryFilter.getSelectedItem();
        notesPanel.removeAll();
        
        List<Note> filteredNotes = noteService.filterByCategory(category);
        
        if (filteredNotes.isEmpty()) {
            JLabel emptyLabel = new JLabel("No notes in category: " + category);
            emptyLabel.setForeground(Color.GRAY);
            notesPanel.add(emptyLabel);
        } else {
            for (Note note : filteredNotes) {
                notesPanel.add(createNoteCard(note));
                notesPanel.add(Box.createRigidArea(new Dimension(0, 10)));
            }
            showStatus("Showing " + filteredNotes.size() + " note(s)");
        }
        
        notesPanel.revalidate();
        notesPanel.repaint();
    }
    
    private void updateCategoryFilter() {
        String currentSelection = (String) categoryFilter.getSelectedItem();
        categoryFilter.removeAllItems();
        categoryFilter.addItem("All Categories");
        
        for (String category : noteService.getAllCategories()) {
            categoryFilter.addItem(category);
        }
        
        if (currentSelection != null) {
            categoryFilter.setSelectedItem(currentSelection);
        }
    }
    
    private void exportNotes() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Export Notes");
        fileChooser.setSelectedFile(new java.io.File("my_notes_export.txt"));
        
        int result = fileChooser.showSaveDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            String filePath = fileChooser.getSelectedFile().getAbsolutePath();
            if (noteService.exportToText(filePath)) {
                JOptionPane.showMessageDialog(this,
                    "Notes exported successfully to:\n" + filePath,
                    "Export Success",
                    JOptionPane.INFORMATION_MESSAGE);
                showStatus("Notes exported successfully!");
            } else {
                JOptionPane.showMessageDialog(this,
                    "Failed to export notes!",
                    "Export Error",
                    JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void updateStatusBar() {
        int totalNotes = noteService.getNoteCount();
        int pinnedCount = noteService.getPinnedNotes().size();
        statusLabel.setText(String.format("Total Notes: %d | Pinned: %d", totalNotes, pinnedCount));
    }
    
    private void showStatus(String message) {
        statusLabel.setText(message);
        Timer timer = new Timer(3000, e -> updateStatusBar());
        timer.setRepeats(false);
        timer.start();
    }
    
    public static void main(String[] args) {
        // Set look and feel
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        SwingUtilities.invokeLater(() -> {
            NoteAppGUI app = new NoteAppGUI();
            app.setVisible(true);
        });
    }
}

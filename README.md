# Note-Taking Application 📝

A comprehensive Java-based note-taking application with an intuitive GUI for creating, organizing, and managing digital notes efficiently.

## Features ✨

### Core Functionality
- ✅ **Create & Edit Notes** - Easy note creation with title, content, and category
- ✅ **Organize by Categories** - Categorize notes (Personal, Work, Study, Ideas, Todo, Custom)
- ✅ **Pin Important Notes** - Pin frequently accessed notes to the top
- ✅ **Search Functionality** - Real-time search through titles and content
- ✅ **Category Filter** - Filter notes by category
- ✅ **Persistent Storage** - Automatic saving using Java serialization
- ✅ **Export Notes** - Export all notes to a text file
- ✅ **Date Tracking** - Track creation and modification timestamps

### User Interface
- 🎨 **Modern Design** - Clean, professional interface with color-coded elements
- 📱 **Card-Based Layout** - Each note displayed as an interactive card
- 🖱️ **Quick Actions** - One-click view, edit, pin, and delete operations
- 👁️ **Note Preview** - Preview content directly on the main screen
- 🔄 **Real-time Updates** - Instant UI refresh after any operation

## Project Structure 📁

```
note-taking-app/
├── src/
│   └── main/
│       └── java/
│           └── com/
│               └── noteapp/
│                   ├── model/
│                   │   └── Note.java          # Note data model
│                   ├── service/
│                   │   └── NoteService.java   # Business logic & persistence
│                   └── ui/
│                       └── NoteAppGUI.java    # Main GUI application
├── README.md                                   # This file
└── notes_data.ser                             # Auto-generated data file
```

## Technology Stack 🛠️

- **Java SE 8+** - Core programming language
- **Swing** - GUI framework
- **Java Serialization** - Data persistence
- **MVC Architecture** - Organized code structure

## How to Run 🚀

### Prerequisites
- Java Development Kit (JDK) 8 or higher
- Any Java IDE (Eclipse, IntelliJ IDEA, NetBeans) or command line

### Running the Application

#### Option 1: Using IDE
1. Import the project into your Java IDE
2. Locate `NoteAppGUI.java` in the `ui` package
3. Right-click and select "Run as Java Application"

#### Option 2: Using Command Line
```bash
# Navigate to the src directory
cd note-taking-app/src/main/java

# Compile all Java files
javac com/noteapp/model/Note.java
javac com/noteapp/service/NoteService.java
javac com/noteapp/ui/NoteAppGUI.java

# Run the application
java com.noteapp.ui.NoteAppGUI
```

## User Guide 📖

### Creating a Note
1. Click the **"+ New Note"** button in the top-right corner
2. Fill in the title, select/create a category, and write your content
3. Click **"Create Note"** to save

### Editing a Note
1. Click the **✏️ (Edit)** button on any note card
2. Modify the fields as needed
3. Click **"Save Changes"**

### Viewing a Note
- Click the **👁️ (View)** button, OR
- Double-click on the note card

### Pinning a Note
- Click the **📍/📌** button to pin/unpin a note
- Pinned notes appear at the top with a 📌 indicator

### Searching Notes
- Type keywords in the search box
- Results update in real-time as you type

### Filtering by Category
- Use the category dropdown to filter notes
- Select "All Categories" to view all notes

### Exporting Notes
1. Click the **"📤 Export"** button
2. Choose save location and filename
3. All notes will be exported to a formatted text file

### Deleting a Note
1. Click the **🗑️ (Delete)** button
2. Confirm the deletion in the popup dialog

## Class Overview 📚

### Note.java (Model)
- Represents a single note entity
- Properties: ID, title, content, category, timestamps, pin status
- Includes formatting methods for dates

### NoteService.java (Service Layer)
- Handles all business logic
- CRUD operations (Create, Read, Update, Delete)
- Search and filter functionality
- Data persistence (save/load from file)
- Export functionality

### NoteAppGUI.java (View/Controller)
- Main application window
- User interface components
- Event handling
- Coordinates between UI and service layer

## Features in Detail 🔍

### Data Persistence
- Notes are automatically saved after every operation
- Data stored in `notes_data.ser` file in the application directory
- Uses Java serialization for reliable storage

### Search Algorithm
- Case-insensitive search
- Searches both title and content
- Results sorted by modification date

### Category Management
- Predefined categories: Personal, Work, Study, Ideas, Todo, Other
- Support for custom categories (just type a new name)
- Dynamic category filter updates

### Note Organization
- Pinned notes always appear first
- Notes sorted by last modified date (newest first)
- Visual distinction for pinned notes

## Future Enhancements 🚀

Potential features for future versions:
- Rich text formatting (bold, italic, bullet points)
- Attachments support (images, files)
- Tags system (in addition to categories)
- Dark mode theme
- Cloud synchronization
- Note sharing capabilities
- Trash/Recycle bin for deleted notes
- Note templates
- Reminders and notifications
- Markdown support

## Troubleshooting 🔧

### Common Issues

**Issue**: Application won't start
- **Solution**: Ensure JDK 8+ is installed and JAVA_HOME is set correctly

**Issue**: Notes not saving
- **Solution**: Check write permissions in the application directory

**Issue**: UI looks different
- **Solution**: The app uses system look-and-feel, appearance varies by OS

## License 📄

This project is created for educational purposes as part of a Java Developer Internship task.

## Developer Notes 👨‍💻

### Design Patterns Used
- **MVC (Model-View-Controller)** - Separation of concerns
- **Singleton-like Service** - Centralized note management
- **Observer Pattern** - UI updates on data changes

### Code Quality
- Well-documented with Javadoc comments
- Consistent naming conventions
- Error handling for file operations
- Input validation for user inputs

### Performance Considerations
- Efficient search using Java Streams
- Minimal file I/O operations
- Lazy loading where applicable

---

**Developed with ❤️ for Java Developer Internship Task**

For questions or improvements, feel free to extend and customize this application!

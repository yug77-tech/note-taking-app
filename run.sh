#!/bin/bash

# Note-Taking Application Build and Run Script

echo "=========================================="
echo "   Note-Taking Application Setup"
echo "=========================================="
echo ""

# Create output directory
mkdir -p ../build/classes

echo "📦 Compiling Java source files..."
echo ""

# Compile all Java files
javac -d ../build/classes \
    src/main/java/com/noteapp/model/Note.java \
    src/main/java/com/noteapp/service/NoteService.java \
    src/main/java/com/noteapp/ui/NoteAppGUI.java

if [ $? -eq 0 ]; then
    echo "✅ Compilation successful!"
    echo ""
    echo "🚀 Launching Note-Taking Application..."
    echo ""
    
    # Run the application
    cd ../build/classes
    java com.noteapp.ui.NoteAppGUI
else
    echo "❌ Compilation failed! Please check for errors."
    exit 1
fi

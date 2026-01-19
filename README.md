# Multithreaded File Analyzer

A JavaFX desktop application that scans a user-specified directory to identify the largest file while keeping the user interface responsive using multithreading.

## Features
- Multithreaded directory scanning to prevent UI blocking
- Robust error handling for:
  - Invalid or non-existent directories
  - Empty directories
  - Blank input
- Live UI updates showing:
  - File name
  - Containing directory
  - File size
  - Last modified timestamp
- Progress indicator while scanning directories

## Technologies
- Java
- JavaFX
- Java Concurrency (Service and Task)
- File I/O and NIO (java.nio.file)
- Observer pattern for UI updates
- Exception handling

## Description
This project demonstrates:
- The ability to perform file system operations efficiently using multithreading
- Creating responsive GUIs that handle background tasks without freezing
- Applying object-oriented design principles to manage file metadata and directory traversal
- Implementing design patterns (Observer) to notify the UI of background processing results
- Writing robust code with clear handling of edge cases

## Usage
1. Enter the path of the directory to scan in the input field.
2. Click **Find Largest File**.
3. The UI will update with information about the largest file in the directory.
4. Alerts will guide the user in case of invalid or empty directories.

## Notes
- Created as part of coursework for a Java programming class
- Can be extended to include sorting, filtering, or displaying multiple large files

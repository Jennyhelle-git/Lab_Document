# Lab_Document

## Laboration 2 - Java Text Editor

A simple text editor developed in Java using Swing and the
Model-View-Controller (MVC) design pattern.

The application is based on the UML diagrams created in Laboration 1.

## Features

### File Menu
- New Document
- Open Document
- Save Document
- Save As
- Exit Application

### Edit Menu
- Cut
- Copy
- Paste

### Text Editing
- Write text
- Edit existing text
- Delete text

## File Handling

The application supports creating, opening and saving text documents.

### Save
If the document has not been saved before, the Save As dialog opens.

### Save As
The user can choose a file name and location.

If the selected file already exists, the application asks for
confirmation before overwriting it.

### Unsaved Changes
Before New, Open or Exit, the application checks for unsaved changes.

If changes exist, the user can choose:

- Save
- Don't Save
- Cancel

Cancel keeps the current document open.

## MVC Architecture

The application follows the Model-View-Controller pattern.

### Model - DocumentModel
Responsible for:
- Document content
- File operations
- File path
- Tracking unsaved changes

### View - DocumentView
Responsible for:
- Graphical user interface
- File and Edit menus
- Text editing area
- Dialog windows
- User interaction

### Controller - DocumentController
Responsible for:
- Communication between View and Model
- Document operations
- Forwarding text changes
- Providing document information to View

## Project Structure

    Lab_Document/
    |
    |-- analysis/
    |   |-- Use Case diagram
    |   |-- Analysis class diagram
    |   |-- Analysis sequence diagrams
    |
    |-- design/
    |   |-- MVC class diagram
    |   |-- Design sequence diagrams
    |
    |-- src/
    |   |-- main/
    |   |   |-- Main.java
    |   |
    |   |-- model/
    |   |   |-- DocumentModel.java
    |   |
    |   |-- controller/
    |   |   |-- DocumentController.java
    |   |
    |   |-- view/
    |       |-- DocumentView.java
    |
    |-- README.md

## UML Diagrams

The project includes:

- Use Case diagram
- Analysis class diagram
- Design class diagram
- Nine analysis sequence diagrams
- Nine design sequence diagrams

The diagrams are created using PlantUML.

## Technologies

- Java
- Java Swing
- Eclipse IDE
- PlantUML
- Graphviz
- Git
- GitHub
- Markdown

## Running the Application

1. Open Eclipse IDE.
2. Import or open the Lab_Document project.
3. Make sure a compatible JDK is configured.
4. Open src/main/Main.java.
5. Right-click Main.java.
6. Select Run As > Java Application.

The Document window should open.

## Testing

The following functionality has been manually tested:

- New
- Open
- Save
- Save As
- Exit
- Edit Text
- Cut
- Copy
- Paste
- Unsaved changes
- Overwrite confirmation

## Course

Laboration 2

Object-Oriented Design, Java, UML and MVC.

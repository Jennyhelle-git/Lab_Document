package view;

import controller.DocumentController;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.*;
import java.io.IOException;

public class DocumentView extends JFrame {

    private final DocumentController controller;
    private final JTextArea textArea;
    private boolean updatingText = false;

    public DocumentView(DocumentController controller) {
        this.controller = controller;

        setTitle("Document");
        setSize(800, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);

        textArea = new JTextArea();
        textArea.setFont(new Font("Monospaced", Font.PLAIN, 14));

        add(new JScrollPane(textArea), BorderLayout.CENTER);

        createMenuBar();
        setupTextListener();
        setupWindowListener();
    }

    private void createMenuBar() {

        JMenuBar menuBar = new JMenuBar();

        JMenu fileMenu = new JMenu("File");
        JMenu editMenu = new JMenu("Edit");

        addMenuItem(fileMenu, "New", () -> newDocument());
        addMenuItem(fileMenu, "Open", () -> openDocument());
        addMenuItem(fileMenu, "Save", () -> saveDocument());
        addMenuItem(fileMenu, "Save As", () -> saveDocumentAs());
        addMenuItem(fileMenu, "Exit", () -> exitApplication());

        addMenuItem(editMenu, "Cut", () -> textArea.cut());
        addMenuItem(editMenu, "Copy", () -> textArea.copy());
        addMenuItem(editMenu, "Paste", () -> textArea.paste());

        menuBar.add(fileMenu);
        menuBar.add(editMenu);

        setJMenuBar(menuBar);
    }

    private void addMenuItem(JMenu menu, String name, Runnable action) {
        JMenuItem item = new JMenuItem(name);
        item.addActionListener(e -> action.run());
        menu.add(item);
    }

    private void setupTextListener() {

        textArea.getDocument().addDocumentListener(new DocumentListener() {

            public void insertUpdate(DocumentEvent e) {
                updateModel();
            }

            public void removeUpdate(DocumentEvent e) {
                updateModel();
            }

            public void changedUpdate(DocumentEvent e) {
                updateModel();
            }
        });
    }

    private void updateModel() {
        if (!updatingText) {
            controller.editText(textArea.getText());
        }
    }

    private void displayDocument(String content) {
        updatingText = true;

        try {
            textArea.setText(content);
        } finally {
            updatingText = false;
        }
    }

    private boolean confirmUnsavedChanges() {

        if (!controller.hasUnsavedChanges()) {
            return true;
        }

        int choice = JOptionPane.showConfirmDialog(
            this,
            "Do you want to save your changes?",
            "Unsaved Changes",
            JOptionPane.YES_NO_CANCEL_OPTION
        );

        if (choice == JOptionPane.YES_OPTION) {
            return saveDocument();
        }

        return choice == JOptionPane.NO_OPTION;
    }

    private void newDocument() {

        if (!confirmUnsavedChanges()) {
            return;
        }

        controller.newDocument();
        displayDocument("");
    }

    private void openDocument() {

        if (!confirmUnsavedChanges()) {
            return;
        }

        JFileChooser chooser = new JFileChooser();

        if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {

            try {
                controller.openSelectedFile(
                    chooser.getSelectedFile().getAbsolutePath()
                );

                displayDocument(controller.getContent());

            } catch (IOException e) {
                showError(e);
            }
        }
    }

    private boolean saveDocument() {

        try {
            if (controller.saveDocument()) {
                return true;
            }

            return saveDocumentAs();

        } catch (IOException e) {
            showError(e);
            return false;
        }
    }

    private boolean saveDocumentAs() {

        JFileChooser chooser = new JFileChooser();

        if (chooser.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {

            java.io.File file = chooser.getSelectedFile();

            if (file.exists()) {

                int choice = JOptionPane.showConfirmDialog(
                    this,
                    "File already exists. Do you want to overwrite it?",
                    "Confirm Overwrite",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.WARNING_MESSAGE
                );

                if (choice != JOptionPane.YES_OPTION) {
                    return false;
                }
            }

            try {
                controller.saveDocumentAs(file.getAbsolutePath());
                return true;

            } catch (IOException e) {
                showError(e);
            }
        }

        return false;
    }


    private void exitApplication() {

        if (confirmUnsavedChanges()) {
            dispose();
        }
    }

    private void setupWindowListener() {

        addWindowListener(new java.awt.event.WindowAdapter() {

            @Override
            public void windowClosing(java.awt.event.WindowEvent e) {
                exitApplication();
            }
        });
    }

    private void showError(Exception e) {

        JOptionPane.showMessageDialog(
            this,
            e.getMessage(),
            "Error",
            JOptionPane.ERROR_MESSAGE
        );
    }
}
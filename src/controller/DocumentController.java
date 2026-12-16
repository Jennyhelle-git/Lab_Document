package controller;

import java.io.IOException;
import model.DocumentModel;

public class DocumentController {

    private final DocumentModel model;

    public DocumentController(DocumentModel model) {
        this.model = model;
    }

    public void newDocument() {
        model.createDocument();
    }

    public void openSelectedFile(String filePath) throws IOException {
        model.loadDocument(filePath);
    }

    public boolean saveDocument() throws IOException {

        if (model.hasFilePath()) {
            model.saveDocument();
            return true;
        }

        return false;
    }

    public void saveDocumentAs(String filePath) throws IOException {
        model.saveDocumentAs(filePath);
    }

    public void editText(String newContent) {
        model.editText(newContent);
    }

    public String getContent() {
        return model.getContent();
    }

    public boolean hasUnsavedChanges() {
        return model.hasUnsavedChanges();
    }

    public boolean hasFilePath() {
        return model.hasFilePath();
    }

    public boolean exitApplication() {
        return !model.hasUnsavedChanges();
    }
}
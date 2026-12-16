package model;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class DocumentModel {

    private String content;
    private Path filePath;
    private boolean modified;

    public DocumentModel() {
        createDocument();
    }

    public void createDocument() {
        content = "";
        filePath = null;
        modified = false;
    }

    public void loadDocument(String path) throws IOException {
        String loadedContent = Files.readString(Path.of(path));

        content = loadedContent;
        filePath = Path.of(path);
        modified = false;
    }

    public void saveDocument() throws IOException {

        if (filePath == null) {
            throw new IllegalStateException("Use Save As first.");
        }

        Files.writeString(filePath, content);
        modified = false;
    }

    public void saveDocumentAs(String path) throws IOException {

        Path newPath = Path.of(path);

        Files.writeString(newPath, content);

        filePath = newPath;
        modified = false;
    }

    public void editText(String newContent) {

        if (!content.equals(newContent)) {
            content = newContent;
            modified = true;
        }
    }

    public String getContent() {
        return content;
    }

    public boolean hasFilePath() {
        return filePath != null;
    }

    public boolean hasUnsavedChanges() {
        return modified;
    }

    public String getFilePath() {

        if (filePath == null) {
            return null;
        }

        return filePath.toString();
    }
}
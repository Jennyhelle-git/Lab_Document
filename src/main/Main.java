package main;

import javax.swing.SwingUtilities;

import model.DocumentModel;
import controller.DocumentController;
import view.DocumentView;

public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            DocumentModel model = new DocumentModel();

            DocumentController controller =
                new DocumentController(model);

            DocumentView view =
                new DocumentView(controller);

            view.setVisible(true);
        });
    }
}
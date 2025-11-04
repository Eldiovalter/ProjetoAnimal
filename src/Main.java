import controller.AnimalController;
import dao.AnimalDAO;
import view.AnimalView;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        // Caminho do ficheiro de dados
        String caminho = "animais.dat";

        // Executa GUI na EDT
        SwingUtilities.invokeLater(() -> {
            AnimalView view = new AnimalView();
            AnimalDAO dao = new AnimalDAO(caminho);
            new AnimalController(dao, view);
            view.setVisible(true);
        });
    }
}
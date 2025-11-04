package studyprogresstracker;

import models.*;
import utils.FileHandler;
import javax.swing.*;
import java.awt.*;

public class Main {
    public static void main(String[] args) {
    	UIManager.put("defaultFont", new Font("Segoe UI", Font.PLAIN, 24));

        SwingUtilities.invokeLater(() -> new MainWindow().setVisible(true));
    }
}

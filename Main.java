import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {

        DatabaseManager.initialize();

        SwingUtilities.invokeLater(() -> {
            new MainWindow().setVisible(true);
        });
    }
}
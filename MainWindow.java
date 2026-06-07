import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;

public class MainWindow extends JFrame {

    private JTable table;
    private DefaultTableModel model;

    public MainWindow() {

        setTitle("System Rejestracji Usterki");
        setSize(700, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        initializeComponents();

        loadData();
    }

    private void initializeComponents() {

        model = new DefaultTableModel(
                new Object[]{"ID", "Sprzęt", "Koszt naprawy"},
                0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(model);

        JScrollPane scrollPane =
                new JScrollPane(table);

        JButton addButton =
                new JButton("Dodaj nowe zgłoszenie");

        addButton.addActionListener(e -> openDialog());

        add(scrollPane, BorderLayout.CENTER);
        add(addButton, BorderLayout.SOUTH);
    }

    private void openDialog() {

        RepairDialog dialog =
                new RepairDialog(this);

        dialog.setVisible(true);

        if (dialog.isSaved()) {
            loadData();
        }
    }

    private void loadData() {

        model.setRowCount(0);

        try {

            List<Object[]> repairs =
                    DatabaseManager.getAllRepairs();

            for (Object[] row : repairs) {
                model.addRow(row);
            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Błąd odczytu danych:\n" + e.getMessage()
            );
        }
    }
}
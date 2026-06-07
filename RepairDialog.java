import javax.swing.*;
import java.awt.*;
import java.sql.SQLException;

public class RepairDialog extends JDialog {

    private JTextField equipmentField;
    private JTextField costField;

    private boolean saved = false;

    public RepairDialog(JFrame parent) {

        super(parent, "Nowe zgłoszenie", true);

        setSize(350, 180);
        setLocationRelativeTo(parent);
        setResizable(false);

        initializeComponents();
    }

    private void initializeComponents() {

        JPanel formPanel =
                new JPanel(new GridLayout(2, 2, 5, 5));

        formPanel.add(new JLabel("Nazwa sprzętu:"));

        equipmentField = new JTextField();
        formPanel.add(equipmentField);

        formPanel.add(new JLabel("Koszt naprawy:"));

        costField = new JTextField();
        formPanel.add(costField);

        JButton saveButton =
                new JButton("Zatwierdź");

        JButton cancelButton =
                new JButton("Anuluj");

        saveButton.addActionListener(e -> saveRepair());

        cancelButton.addActionListener(e -> dispose());

        JPanel buttonPanel = new JPanel();

        buttonPanel.add(saveButton);
        buttonPanel.add(cancelButton);

        setLayout(new BorderLayout(10, 10));

        add(formPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
    }

    private void saveRepair() {

        String sprzet =
                equipmentField.getText().trim();

        String kosztText =
                costField.getText().trim();

        if (sprzet.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Podaj nazwę sprzętu."
            );

            return;
        }

        double koszt;

        try {

            koszt = Double.parseDouble(kosztText);

            if (koszt < 0) {
                throw new NumberFormatException();
            }

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Koszt musi być dodatnią liczbą."
            );

            return;
        }

        try {

            DatabaseManager.addRepair(
                    sprzet,
                    koszt
            );

            saved = true;

            dispose();

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Błąd zapisu:\n" + e.getMessage()
            );
        }
    }

    public boolean isSaved() {

        return saved;
    }
}
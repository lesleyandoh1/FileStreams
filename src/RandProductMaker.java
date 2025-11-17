import javax.swing.*;
import java.awt.*;
import java.io.IOException;
import java.io.RandomAccessFile;

public class RandProductMaker extends JFrame {

    private JTextField nameField, descField, idField, costField, countField;
    private JButton addButton;
    private int recordCount = 0;
    private static final String FILE_NAME = "product1.dat";

    public RandProductMaker() {
        setTitle("Random Product Maker");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        JPanel formPanel = new JPanel(new GridLayout(5, 2, 5, 5));

        formPanel.add(new JLabel("Name (max 35):"));
        nameField = new JTextField(20);
        formPanel.add(nameField);

        formPanel.add(new JLabel("Description (max 75):"));
        descField = new JTextField(20);
        formPanel.add(descField);

        formPanel.add(new JLabel("ID (6 chars):"));
        idField = new JTextField(10);
        formPanel.add(idField);

        formPanel.add(new JLabel("Cost:"));
        costField = new JTextField(10);
        formPanel.add(costField);

        formPanel.add(new JLabel("Record Count:"));
        countField = new JTextField("0", 5);
        countField.setEditable(false);
        formPanel.add(countField);

        JPanel buttonPanel = new JPanel();
        addButton = new JButton("Add Record");
        buttonPanel.add(addButton);

        add(formPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        addButton.addActionListener(e -> addRecord());

        pack();
        setLocationRelativeTo(null);
    }

    private void addRecord() {

        String name = nameField.getText();
        String description = descField.getText();
        String id = idField.getText();
        double cost;

        if (name.isEmpty() || description.isEmpty() || id.isEmpty() || costField.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "All fields must be filled.", "Input Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (id.length() != Product.ID_LENGTH) {
            JOptionPane.showMessageDialog(this, "ID must be exactly 6 characters.", "Input Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            cost = Double.parseDouble(costField.getText());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Cost must be a valid number.", "Input Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Product p = new Product(name, description, id, cost);
        try (RandomAccessFile raf = new RandomAccessFile(FILE_NAME, "rw")) {

            raf.seek(raf.length());
            p.write(raf);

            recordCount++;
            countField.setText(String.valueOf(recordCount));
            clearFields();

        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Error writing to file: " + ex.getMessage(), "File Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void clearFields() {
        nameField.setText("");
        descField.setText("");
        idField.setText("");
        costField.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new RandProductMaker().setVisible(true));
    }
}

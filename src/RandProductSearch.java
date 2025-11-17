import javax.swing.*;
import java.awt.*;
import java.io.EOFException;
import java.io.IOException;
import java.io.RandomAccessFile;

public class RandProductSearch extends JFrame {

    private JTextField searchField;
    private JButton searchButton;
    private JTextArea resultsArea;
    private static final String FILE_NAME = "product1.dat";

    public RandProductSearch() {
        setTitle("Random Product Search");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());


        JPanel searchPanel = new JPanel();
        searchPanel.add(new JLabel("Part name search:"));
        searchField = new JTextField(20);
        searchPanel.add(searchField);
        searchButton = new JButton("Search");
        searchPanel.add(searchButton);

        resultsArea = new JTextArea(15, 50);
        resultsArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(resultsArea);

        add(searchPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        searchButton.addActionListener(e -> searchProducts());
        pack();
        setLocationRelativeTo(null);
    }

    private void searchProducts() {
        String searchTerm = searchField.getText().toLowerCase();
        resultsArea.setText("");

        if (searchTerm.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Please enter a search term.",
                    "Input Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        Product p = new Product();
        boolean found = false;

        try (RandomAccessFile raf = new RandomAccessFile(FILE_NAME, "r")) {

            while (raf.getFilePointer() < raf.length()) {
                p.read(raf);

                String productName = p.getName().toLowerCase();

                if (productName.contains(searchTerm)) {
                    resultsArea.append(p.toString() + "\n");
                    found = true;
                }
            }
        } catch (EOFException e) {

        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this,
                    "Error reading file: " + ex.getMessage(),
                    "File Error",
                    JOptionPane.ERROR_MESSAGE);
        }

        if (!found) {
            resultsArea.setText("No products found matching '" + searchField.getText() + "'.");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new RandProductSearch().setVisible(true));
    }


}





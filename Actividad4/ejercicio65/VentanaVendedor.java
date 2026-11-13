package ejercicio65;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import javax.swing.border.EmptyBorder;
import java.awt.event.ActionListener;

public class VentanaVendedor extends JFrame implements ActionListener {
    private JPanel container;
    private JLabel firstName, lastName, age;
    private JTextField firstNameField, lastNameField, ageField;
    private JButton calculateBtn;
    private JTextArea resultArea;

    public VentanaVendedor() {
        start();
        setTitle("Ejercicio 6.5.");
        setSize(350, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
    }

    private void start() {
        container = (JPanel) getContentPane();
        container.setBorder(new EmptyBorder(15, 15, 15, 15));

        JPanel inputPanel = new JPanel(new GridLayout(3, 2, 10, 10));

        firstName = new JLabel("Nombre:");
        firstNameField = new JTextField();
        inputPanel.add(firstName);
        inputPanel.add(firstNameField);

        lastName = new JLabel("Apellido:");
        lastNameField = new JTextField();
        inputPanel.add(lastName);
        inputPanel.add(lastNameField);

        age = new JLabel("Edad:");
        ageField = new JTextField();
        inputPanel.add(age);
        inputPanel.add(ageField);

        container.add(inputPanel, BorderLayout.NORTH);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 5));
        calculateBtn = new JButton("Guardar");
        buttonPanel.add(calculateBtn);
        calculateBtn.addActionListener(this);

        container.add(buttonPanel, BorderLayout.CENTER);

        resultArea = new JTextArea(6, 20);
        resultArea.setEditable(false);
        resultArea.setMargin(new Insets(8, 8, 8, 8));

        container.add(new JScrollPane(resultArea), BorderLayout.SOUTH);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == calculateBtn) {

            try {
                String fName = firstNameField.getText();
                String lName = lastNameField.getText();

                if (fName.isEmpty() || lName.isEmpty() || ageField.getText().trim().isEmpty()) {
                    throw new IllegalArgumentException("Todos los campos deben completarse.");
                }

                Vendedor seller = new Vendedor(fName, lName);
                seller.checkAge(Integer.parseInt(ageField.getText().trim()));

                resultArea.setText(seller.sellerString());

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(VentanaVendedor.this,
                        "La edad debe ser un número válido.",
                        "Error de entrada",
                        JOptionPane.ERROR_MESSAGE);
                resultArea.setText("");
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(VentanaVendedor.this,
                        ex.getMessage(),
                        "Error de validación",
                        JOptionPane.ERROR_MESSAGE);
                resultArea.setText("");
            }
        }
    }
}

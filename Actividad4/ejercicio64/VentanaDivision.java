package ejercicio64;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class VentanaDivision extends JFrame implements ActionListener {
    
    private JTextField txtNumerador;
    private JTextField txtDenominador;
    private JTextField txtResultado;
    private JButton btnCalcular;
    private JButton btnLimpiar;

    public VentanaDivision() {
        setTitle("Ejercicio 6.4.");
        setSize(360, 220);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(4, 2, 8, 8));

        add(new JLabel("  Numerador:"));
        txtNumerador = new JTextField();
        add(txtNumerador);

        add(new JLabel("  Denominador:"));
        txtDenominador = new JTextField();
        add(txtDenominador);

        add(new JLabel("  Resultado:"));
        txtResultado = new JTextField();
        txtResultado.setEditable(false);
        add(txtResultado);

        btnCalcular = new JButton("Calcular");
        btnLimpiar = new JButton("Limpiar");

        btnCalcular.addActionListener(this);
        btnLimpiar.addActionListener(this);

        add(btnCalcular);
        add(btnLimpiar);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnCalcular) {
            try {
                double num = Double.parseDouble(txtNumerador.getText().trim());
                double den = Double.parseDouble(txtDenominador.getText().trim());

                double res = Division.calcularCociente(num, den);
                txtResultado.setText(String.valueOf(res));

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, 
                        "Por favor, ingrese valores numéricos válidos en ambos campos.", 
                        "Error de formato", 
                        JOptionPane.WARNING_MESSAGE);
            } catch (ArithmeticException ex) {
                JOptionPane.showMessageDialog(this, 
                        ex.getMessage(), 
                        "Error Aritmético", 
                        JOptionPane.ERROR_MESSAGE);
                txtResultado.setText("");
            }
        } else if (e.getSource() == btnLimpiar) {
            txtNumerador.setText("");
            txtDenominador.setText("");
            txtResultado.setText("");
            txtNumerador.requestFocus();
        }
    }
}

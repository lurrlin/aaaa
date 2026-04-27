package excalc;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CalculadoraGUI extends JFrame implements ActionListener {
    
    JTextField txtOp1, txtOp2, txtResultado;
    JButton btnSoma, btnSub, btnMult, btnDiv, btnLimpar;

    public CalculadoraGUI() {
        setTitle("Calculadora");
        setSize(250, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        add(new JLabel("Operando 1:"));
        txtOp1 = new JTextField(15);
        add(txtOp1);

        add(new JLabel("Operando 2:"));
        txtOp2 = new JTextField(15);
        add(txtOp2);

        add(new JLabel("Resultado:"));
        txtResultado = new JTextField(15);
        txtResultado.setEditable(false);
        add(txtResultado);

        btnSoma = new JButton("+");
        btnSub = new JButton("-");
        btnMult = new JButton("*");
        btnDiv = new JButton("/");
        btnLimpar = new JButton("Limpar");

        add(btnSoma);
        add(btnSub);
        add(btnMult);
        add(btnDiv);
        add(btnLimpar);

        btnSoma.addActionListener(this);
        btnSub.addActionListener(this);
        btnMult.addActionListener(this);
        btnDiv.addActionListener(this);
        btnLimpar.addActionListener(this);
    }

    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == btnLimpar) {
            txtOp1.setText("");
            txtOp2.setText("");
            txtResultado.setText("");
            return; 
        }

        double v1 = Double.parseDouble(txtOp1.getText());
        double v2 = Double.parseDouble(txtOp2.getText());
        double resultado = 0;

        if (e.getSource() == btnSoma) {
            resultado = v1 + v2;
        }
        if (e.getSource() == btnSub) {
            resultado = v1 - v2;
        }
        if (e.getSource() == btnMult) {
            resultado = v1 * v2;
        }
        if (e.getSource() == btnDiv) {
            resultado = v1 / v2;
        }

        txtResultado.setText(String.valueOf(resultado));
    }
}
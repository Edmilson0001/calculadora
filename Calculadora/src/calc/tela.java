package calc;

import java.awt.EventQueue;

import javax.swing.JFrame;
import java.awt.Color;
import java.awt.Toolkit;
import javax.swing.JTextField;
import java.awt.Font;
import javax.swing.SwingConstants;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class tela {

	private JFrame frmCalculadoraDeEdmilson;
	private JTextField txtField;
	double numero1;
	double numero2;
	double resultado;
    String operacao;
	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					tela window = new tela();
					window.frmCalculadoraDeEdmilson.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public tela() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frmCalculadoraDeEdmilson = new JFrame();
		frmCalculadoraDeEdmilson.setIconImage(Toolkit.getDefaultToolkit().getImage(tela.class.getResource("/imagens/iconcalculadora.png")));
		frmCalculadoraDeEdmilson.setTitle("Calculadora de edmilson");
		frmCalculadoraDeEdmilson.setBackground(new Color(0, 255, 0));
		frmCalculadoraDeEdmilson.getContentPane().setBackground(new Color(0, 255, 0));
		frmCalculadoraDeEdmilson.setBounds(100, 100, 338, 481);
		frmCalculadoraDeEdmilson.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frmCalculadoraDeEdmilson.getContentPane().setLayout(null);
		
		txtField = new JTextField();
		txtField.setHorizontalAlignment(SwingConstants.TRAILING);
		txtField.setFont(new Font("Arial Black", Font.PLAIN, 18));
		txtField.setBounds(10, 38, 294, 52);
		frmCalculadoraDeEdmilson.getContentPane().add(txtField);
		txtField.setColumns(10);
		
		JButton btnc = new JButton("C");
		btnc.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				txtField.setText("");
			}
		});
		btnc.setFont(new Font("Arial Black", Font.PLAIN, 18));
		btnc.setBounds(238, 114, 66, 52);
		frmCalculadoraDeEdmilson.getContentPane().add(btnc);
		
		JButton btn9 = new JButton("9");
		btn9.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String IngressarNumero = txtField.getText() + btn9.getText();
				txtField.setText(IngressarNumero);
			}
		});
		btn9.setFont(new Font("Arial Black", Font.PLAIN, 18));
		btn9.setBounds(162, 177, 66, 52);
		frmCalculadoraDeEdmilson.getContentPane().add(btn9);
		
		JButton btn8 = new JButton("8");
		btn8.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String IngressarNumero = txtField.getText() + btn8.getText();
				txtField.setText(IngressarNumero);
			}
		});
		btn8.setFont(new Font("Arial Black", Font.PLAIN, 18));
		btn8.setBounds(89, 177, 66, 52);
		frmCalculadoraDeEdmilson.getContentPane().add(btn8);
		
		JButton btnsoma = new JButton("+");
		btnsoma.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				numero1 = Double.parseDouble(txtField.getText());
				txtField.setText("");
				operacao = "+";
			}
		});
		btnsoma.setFont(new Font("Arial Black", Font.PLAIN, 18));
		btnsoma.setBounds(238, 177, 66, 52);
		frmCalculadoraDeEdmilson.getContentPane().add(btnsoma);
		
		JButton btn7 = new JButton("7");
		btn7.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String IngressarNumero = txtField.getText() + btn7.getText();
				txtField.setText(IngressarNumero);
			}
		});
		btn7.setFont(new Font("Arial Black", Font.PLAIN, 18));
		btn7.setBounds(10, 177, 66, 52);
		frmCalculadoraDeEdmilson.getContentPane().add(btn7);
		
		JButton btn4 = new JButton("4");
		btn4.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String IngressarNumero = txtField.getText() + btn4.getText();
				txtField.setText(IngressarNumero);
			}
		});
		btn4.setFont(new Font("Arial Black", Font.PLAIN, 18));
		btn4.setBounds(10, 240, 66, 52);
		frmCalculadoraDeEdmilson.getContentPane().add(btn4);
		
		JButton btn5 = new JButton("5");
		btn5.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String IngressarNumero = txtField.getText() + btn5.getText();
				txtField.setText(IngressarNumero);
			}
		});
		btn5.setFont(new Font("Arial Black", Font.PLAIN, 18));
		btn5.setBounds(89, 240, 66, 52);
		frmCalculadoraDeEdmilson.getContentPane().add(btn5);
		
		JButton btn6 = new JButton("6");
		btn6.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String IngressarNumero = txtField.getText() + btn6.getText();
				txtField.setText(IngressarNumero);
			}
		});
		btn6.setFont(new Font("Arial Black", Font.PLAIN, 18));
		btn6.setBounds(162, 240, 66, 52);
		frmCalculadoraDeEdmilson.getContentPane().add(btn6);
		
		JButton btnsub = new JButton("-");
		btnsub.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				numero1 = Double.parseDouble(txtField.getText());
				txtField.setText("");
				operacao = "-";
			}
		});
		btnsub.setFont(new Font("Arial Black", Font.PLAIN, 18));
		btnsub.setBounds(238, 240, 66, 52);
		frmCalculadoraDeEdmilson.getContentPane().add(btnsub);
		
		JButton btn1 = new JButton("1");
		btn1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String IngressarNumero = txtField.getText() + btn1.getText();
				txtField.setText(IngressarNumero);
			}
		});
		btn1.setFont(new Font("Arial Black", Font.PLAIN, 18));
		btn1.setBounds(10, 303, 66, 52);
		frmCalculadoraDeEdmilson.getContentPane().add(btn1);
		
		JButton btn2 = new JButton("2");
		btn2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String IngressarNumero = txtField.getText() + btn2.getText();
				txtField.setText(IngressarNumero);
			}
		});
		btn2.setFont(new Font("Arial Black", Font.PLAIN, 18));
		btn2.setBounds(89, 303, 66, 52);
		frmCalculadoraDeEdmilson.getContentPane().add(btn2);
		
		JButton btn3 = new JButton("3");
		btn3.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String IngressarNumero = txtField.getText() + btn3.getText();
				txtField.setText(IngressarNumero);
			}
		});
		btn3.setFont(new Font("Arial Black", Font.PLAIN, 18));
		btn3.setBounds(162, 303, 66, 52);
		frmCalculadoraDeEdmilson.getContentPane().add(btn3);
		
		JButton btnmulti = new JButton("X");
		btnmulti.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				numero1 = Double.parseDouble(txtField.getText());
				txtField.setText("");
				operacao = "*";
			}
		});
		btnmulti.setFont(new Font("Arial Black", Font.PLAIN, 18));
		btnmulti.setBounds(238, 303, 66, 52);
		frmCalculadoraDeEdmilson.getContentPane().add(btnmulti);
		
		JButton btnvirgula = new JButton(",");
		btnvirgula.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String ponto = ".";
				String IngressarNumero = txtField.getText() + ponto;
				txtField.setText(IngressarNumero);
			}
		});
		btnvirgula.setFont(new Font("Arial Black", Font.PLAIN, 18));
		btnvirgula.setBounds(10, 366, 66, 52);
		frmCalculadoraDeEdmilson.getContentPane().add(btnvirgula);
		
		JButton btn0 = new JButton("0");
		btn0.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String IngressarNumero = txtField.getText() + btn0.getText();
				txtField.setText(IngressarNumero);
			}
		});
		btn0.setFont(new Font("Arial Black", Font.PLAIN, 18));
		btn0.setBounds(89, 366, 66, 52);
		frmCalculadoraDeEdmilson.getContentPane().add(btn0);
		
		JButton btnigual = new JButton("=");
		btnigual.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				numero2 = Double.parseDouble(txtField.getText());
				if(operacao.equals("+")) {
					resultado = numero1+numero2;
					txtField.setText(String.valueOf(resultado));
				}
				else if(operacao.equals("-")) {
					resultado = numero1-numero2;
					txtField.setText(String.valueOf(resultado));
				}
				else if(operacao.equals("*")) {
					resultado = numero1*numero2;
					txtField.setText(String.valueOf(resultado));
			    }
				else if(operacao.equals("/")) {
					resultado = numero1/numero2;
					txtField.setText(String.valueOf(resultado));
		}
			}
			});
		btnigual.setFont(new Font("Arial Black", Font.PLAIN, 18));
		btnigual.setBounds(162, 366, 66, 52);
		frmCalculadoraDeEdmilson.getContentPane().add(btnigual);
		
		JButton btndiv = new JButton("÷");
		btndiv.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				numero1 = Double.parseDouble(txtField.getText());
				txtField.setText("");
				operacao = "/";
			}
		});
		btndiv.setFont(new Font("Arial Black", Font.PLAIN, 18));
		btndiv.setBounds(238, 366, 66, 52);
		frmCalculadoraDeEdmilson.getContentPane().add(btndiv);
	}
}

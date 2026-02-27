package lab07.pb3;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JButton;
import javax.swing.JTextField;
import java.awt.Color;
import java.awt.Font;
import javax.swing.SwingConstants;

public class TestPrb3 extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField textjos;
	private JTextField textsus;

	/**
	 * Declaratii
	 */

	private JButton btnlapatrat = new JButton("x^2");
	private JButton btnprocent = new JButton("%");
	private JButton btnclearall = new JButton("CE");
	private JButton btnfractie = new JButton("1/x");
	private JButton btnclear = new JButton("C");
	private JButton btnsterge = new JButton("str");
	private JButton btnradical = new JButton("rad(x)");
	private JButton btnimpartire = new JButton("/");
	private JButton btn7 = new JButton("7");
	private JButton btn8 = new JButton("8");
	private JButton btn9 = new JButton("9");
	private JButton btninmultire = new JButton("*");
	private JButton btn4 = new JButton("4");
	private JButton btn5 = new JButton("5");
	private JButton btn6 = new JButton("6");
	private JButton btnscadere = new JButton("-");
	private JButton btn1 = new JButton("1");
	private JButton btn2 = new JButton("2");
	private JButton btn3 = new JButton("3");
	private JButton btnadunare = new JButton("+");
	private JButton btnnegare = new JButton("+/-");
	private JButton btn0 = new JButton("0");
	private JButton btnvirgula = new JButton(".");
	private JButton btnegal = new JButton("=");
	
	/**
	 * Create the frame.
	 */
	public TestPrb3() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 340, 476);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		btnlapatrat.setBounds(88, 159, 68, 44);
		contentPane.add(btnlapatrat);
		
		btnprocent.setBounds(10, 104, 68, 44);
		contentPane.add(btnprocent);
		
		btnclearall.setBounds(88, 104, 68, 44);
		contentPane.add(btnclearall);
		
		btnfractie.setBounds(10, 159, 68, 44);
		contentPane.add(btnfractie);
		
		btnclear.setBounds(166, 104, 68, 44);
		contentPane.add(btnclear);
		
		btnsterge.setBounds(244, 104, 68, 44);
		contentPane.add(btnsterge);
		
		btnradical.setBounds(166, 159, 68, 44);
		contentPane.add(btnradical);
		
		btnimpartire.setBounds(244, 159, 68, 44);
		contentPane.add(btnimpartire);
		
		btn7.setBounds(10, 214, 68, 44);
		contentPane.add(btn7);
		
		btn8.setBounds(88, 214, 68, 44);
		contentPane.add(btn8);
		
		btn9.setBounds(166, 214, 68, 44);
		contentPane.add(btn9);
		
		btninmultire.setBounds(244, 214, 68, 44);
		contentPane.add(btninmultire);
		
		btn4.setBounds(10, 269, 68, 44);
		contentPane.add(btn4);
		
		btn5.setBounds(88, 269, 68, 44);
		contentPane.add(btn5);
		
		btn6.setBounds(166, 269, 68, 44);
		contentPane.add(btn6);
		
		btnscadere.setBounds(244, 269, 68, 44);
		contentPane.add(btnscadere);
		
		btn1.setBounds(10, 324, 68, 44);
		contentPane.add(btn1);
		
		btn2.setBounds(88, 324, 68, 44);
		contentPane.add(btn2);
		
		btn3.setBounds(166, 324, 68, 44);
		contentPane.add(btn3);
		
		btnadunare.setBounds(244, 324, 68, 44);
		contentPane.add(btnadunare);
		
		btnnegare.setBounds(10, 379, 68, 44);
		contentPane.add(btnnegare);
		
		btn0.setBounds(88, 379, 68, 44);
		contentPane.add(btn0);
		
		btnvirgula.setBounds(166, 379, 68, 44);
		contentPane.add(btnvirgula);
		
		btnegal.setBounds(244, 379, 68, 44);
		contentPane.add(btnegal);
		
		textjos = new JTextField();
		textjos.setDisabledTextColor(Color.BLACK);
		textjos.setEnabled(false);
		textjos.setHorizontalAlignment(SwingConstants.RIGHT);
		textjos.setFont(new Font("Times New Roman", Font.PLAIN, 36));
		textjos.setBounds(10, 49, 302, 44);
		contentPane.add(textjos);
		textjos.setColumns(10);
		
		textsus = new JTextField();
		textsus.setDisabledTextColor(Color.BLACK);
		textsus.setEnabled(false);
		textsus.setHorizontalAlignment(SwingConstants.RIGHT);
		textsus.setFont(new Font("Times New Roman", Font.PLAIN, 20));
		textsus.setBackground(Color.WHITE);
		textsus.setColumns(10);
		textsus.setBounds(10, 11, 302, 37);
		contentPane.add(textsus);

	}
	
	/**
	 * Gettere pentru toate butoanele si pentru text field-uri
	 */
	
	public JButton getbtn0() {
		return btn0;
	}
	
	public JButton getbtn1() {
		return btn1;
	}
	
	public JButton getbtn2() {
		return btn2;
	}
	
	public JButton getbtn3() {
		return btn3;
	}
	
	public JButton getbtn4() {
		return btn4;
	}
	
	public JButton getbtn5() {
		return btn5;
	}
	
	public JButton getbtn6() {
		return btn6;
	}
	
	public JButton getbtn7() {
		return btn7;
	}
	
	public JButton getbtn8() {
		return btn8;
	}
	
	public JButton getbtn9() {
		return btn9;
	}
	
	public JButton getbtnadunare() {
		return btnadunare;
	}
	
	public JButton getbtnclear() {
		return btnclear;
	}
	
	public JButton getbtnclearall() {
		return btnclearall;
	}
	
	public JButton getbtnegal() {
		return btnegal;
	}
	
	public JButton getbtnfractie() {
		return btnfractie;
	}
	
	public JButton getbtnimpartire() {
		return btnimpartire;
	}
	
	public JButton getbtninmultire() {
		return btninmultire;
	}
	
	public JButton getbtnlapatrat() {
		return btnlapatrat;
	}
	
	public JButton getbtnnegare() {
		return btnnegare;
	}
	
	public JButton getbtnprocent() {
		return btnprocent;
	}
	
	public JButton getbtnradical() {
		return btnradical;
	}
	
	public JButton getbtnscadere() {
		return btnscadere;
	}
	
	public JButton getbtnsterge() {
		return btnsterge;
	}
	
	public JButton getbtnvirgula() {
		return btnvirgula;
	}
	
	public JTextField gettextjos() {
		return textjos;
	}
	
	public JTextField gettextsus() {
		return textsus;
	}
	
}

package lab07.pb3;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.math.BigDecimal;
import java.math.RoundingMode;

public class Control {
	
	private TestPrb3 calc;

	public Control(TestPrb3 calc) {
		this.calc = calc;
		initEvenimente();
	}

	/*
	 * ok contorizeaza daca a fost introdus un nr nou
	 */

	private boolean ok = true;

	/*
	 * ok2 contorizeaza daca este exista deja un calcul sus de forma "nr" si
	 * "operatie" pentru ca in cazul in care avem un numar noi introdus si deja o un
	 * alt numar sus si o operatie si apasam o operatie noua sa o realizeze pe cea
	 * veche inainte apoi sa afiseze rezultatul sus cu noul operand
	 */
	private boolean ok2 = false;

	/*
	 * ok3 contorizeaza daca o exceptie a fost aruncata
	 */

	private boolean ok3 = false;

	/*
	 * ok4 contorizeaza daca a fost apasat egal inainte sau daca trebuie pus egal
	 * sus pentru functionalitatea programului de exemplu daca a fost apasat egal de
	 * doua ori se va repeta actiunea x-y de mai mult ori si x se va actualiza cu
	 * rezultatul urmator, facandu-se operatii repetate
	 */

	private boolean ok4 = false;

	/*
	 * ok5 contor porcent,1/x, radical(x), x^2. Acest contor sterge numarul introdus
	 * nou de dupa operatia speciala selectata in cazul in care dorim sa introducem
	 * un alt numar.
	 */

	private boolean ok5 = false;

	/**
	 * Functie pentru calculele elementare (-, +, /, *)
	 * 
	 * @throws ExceptieImpartire
	 */

	/*
	 * variabila pentru precizia numerelor de tip double
	 */

	private Double calculvechi(double x, char opold, double y) throws ExceptieImpartire {

		Double rez = 0d;

		System.out.println(x + " " + opold + " " + y);

		switch (opold) {
		case '+': {
			rez = x + y;
			break;
		}

		case '-': {
			rez = x - y;
			break;
		}

		case '*': {
			rez = x * y;
			break;
		}

		case '/': {

			rez = x / y;

			if (Double.isInfinite(rez) || Double.isNaN(rez) || Math.abs(y) < 1.e-9) {
				throw new ExceptieImpartire();
			}
			break;
		}

		default: {
			break;
		}

		}

		return rez;

	}

	/*
	 * Functia calcul verifica starea casutelor de tip textfield cu ajutorul
	 * contorilor si efectuaeaza calculele dorite
	 */

	private void calcul(String op) {

		// selectare cazuri operatii
		switch (op) {
		case "-", "+", "*", "/": {

			/*
			 * daca ok5 = true asta inseamna ca sus textul este de forma x+y si codul este
			 * facut pentru forma x+ si jos operandul nou asa ca modifica textul de sus
			 */
			if (ok5) {
				calc.gettextsus().setText(calc.gettextsus().getText().substring(0,
						calc.gettextsus().getText().length() - calc.gettextjos().getText().length()));
				ok5 = false;
			}

			/*
			 * daca ok4 = true atunci a fost apasat egal inainte ceea ce inseamna ca
			 * rezultatul se afla in textul de jos iful muta rezultatul sus si adauga noul
			 * operand
			 */

			if (ok4) {

				calc.gettextsus().setText(calc.gettextjos().getText() + op);
				ok2 = true;
				ok = false;
				ok4 = false;

			} else {

				/*
				 * daca a fost introdus un numar nou si sus este deja unul in asteptare atunci
				 * realizeaza calculul si pune noul rezultat sus cu noul semn de operare
				 */

				if (ok) {
					if (ok2) {

						ok4 = false;

						Double x = Double.valueOf(
								calc.gettextsus().getText().substring(0, calc.gettextsus().getText().length() - 1));
						Double y = Double.valueOf(calc.gettextjos().getText());

						char opold = calc.gettextsus().getText().charAt(calc.gettextsus().getText().length() - 1);

						/*
						 * Calcul prima variabila cu a doua pentru a da rezultatul si a adauga noua
						 * operatie (x + y )
						 */

						double rez = (double) 0;

						try {
							rez = calculvechi(x, opold, y);
						} catch (ExceptieImpartire e) {
							calc.gettextjos().setText("Eroare");
							calc.gettextsus().setText(e.getMessage());
							ok = false;
							ok2 = false;
							ok3 = true;
							return;
						}

						Double parteReala = Math.abs(rez - (int) rez);

						if (parteReala > 1.e-9) {

							BigDecimal prezrez = new BigDecimal(rez).setScale(4, RoundingMode.HALF_UP);
							rez = prezrez.doubleValue();

							calc.gettextjos().setText(Double.toString(rez));
							calc.gettextsus().setText(Double.toString(rez) + op);

						} else {

							calc.gettextjos().setText(Integer.toString((int) rez));
							calc.gettextsus().setText(Integer.toString((int) rez) + op);

						}

						ok = false;

					} else {

						calc.gettextsus().setText(calc.gettextjos().getText() + op);
						ok2 = true;
						ok = false;

					}
				} else {
					if (ok2) {
						if (calc.gettextsus().getText().length() == 2) {
							calc.gettextsus().setText(calc.gettextsus().getText().charAt(0) + op);
						} else {
							calc.gettextsus().setText(
									calc.gettextsus().getText().substring(0, calc.gettextsus().getText().length() - 1)
											+ op);
						}
					}
				}

			}

			break;

		}

		/*
		 * funtie pentru butonul "%" care face procentul de al doilea nr din primul
		 * numar dupa care il pune ca al doilea nr x - (y/100) * x
		 */

		case "%": {
			if (ok2 && ok) {

				ok5 = true;

				int pozop = -1;

				for (int i = 1; i < calc.gettextsus().getText().length(); i++) {
					if (calc.gettextsus().getText().charAt(i) == '+' || calc.gettextsus().getText().charAt(i) == '-'
							|| calc.gettextsus().getText().charAt(i) == '*'
							|| calc.gettextsus().getText().charAt(i) == '/') {
						pozop = i;
						break;
					}
				}

				double x = Double.valueOf(calc.gettextsus().getText().substring(0, pozop));
				double y = x * Double.valueOf(calc.gettextjos().getText()) / 100;

				Double parteReala = Math.abs(y - (int) y);

				if (parteReala > 1.e-9) {

					BigDecimal prezy = new BigDecimal(y).setScale(4, RoundingMode.HALF_UP);
					y = prezy.doubleValue();

					calc.gettextjos().setText(Double.toString(y));
					calc.gettextsus().setText(Double.toString(y) + op);

				} else {

					calc.gettextjos().setText(Integer.toString((int) y));
					calc.gettextsus().setText(Integer.toString((int) y) + op);

				}

			}

			break;

		}

		/*
		 * functie pentru 1/x cand sus textul deste de form "x+" adauga rezultatul
		 * operatiei 1/x unde 'x' aici este noul numar introdus de la butoane si
		 * afiseaza su forma "x + y" in partea de sus
		 */

		case "1/x": {

			if (ok2 && ok) {

				ok5 = true;

				Double x = Double.valueOf(calc.gettextjos().getText());
				double rez = 0;

				try {
					rez = calculvechi(1.0, '/', x);
				} catch (ExceptieImpartire e1) {

					calc.gettextjos().setText("Eroare");
					calc.gettextsus().setText(e1.getMessage());
					ok = false;
					ok2 = false;
					ok3 = true;
					ok4 = false;
					ok5 = false;
					return;

				}

				double partereala = Math.abs(rez - (int) rez);

				if (partereala > 1.e-9) {

					BigDecimal prezrez = new BigDecimal(rez).setScale(4, RoundingMode.HALF_UP);
					rez = prezrez.doubleValue();

					calc.gettextjos().setText(Double.toString(rez));
					calc.gettextsus().setText(calc.gettextsus().getText() + Double.toString(rez));

				} else {

					calc.gettextjos().setText(Integer.toString((int) rez));
					calc.gettextsus().setText(calc.gettextsus().getText() + Integer.toString((int) rez));

				}

				break;

			}

		}

		/*
		 * functie pentru x^2. aceeasi functionalitate ca 1/x
		 */

		case "x^2": {

			if (ok2 && ok) {

				ok5 = true;

				double y = Math.pow(Double.valueOf(calc.gettextjos().getText()), 2);

				Double parteReala = Math.abs(y - (int) y);

				if (parteReala > 1.e-9) {

					BigDecimal prezy = new BigDecimal(y).setScale(4, RoundingMode.HALF_UP);
					y = prezy.doubleValue();

					calc.gettextjos().setText(Double.toString(y));
					calc.gettextsus().setText(Double.toString(y) + op);

				} else {

					calc.gettextjos().setText(Integer.toString((int) y));
					calc.gettextsus().setText(Integer.toString((int) y) + op);

				}

			}

			break;

		}

		/*
		 * functie pentru rad(x). aceeasi functionalitate ca 1/x
		 */

		case "rad(x)": {

			ok5 = true;

			if (ok2 && ok) {

				Double x = Double.valueOf(calc.gettextjos().getText());

				double rez = (double) 0;

				try {
					rez = calculRadical(x);
				} catch (ExceptieRadical e2) {

					calc.gettextjos().setText("Eroare");
					calc.gettextsus().setText(e2.getMessage());
					ok = false;
					ok2 = false;
					ok3 = true;
					ok4 = false;
					ok5 = false;
					return;

				}

				Double parteReala = Math.abs(rez - (int) rez);

				if (parteReala > 1.e-9) {

					BigDecimal prezrez = new BigDecimal(rez).setScale(4, RoundingMode.HALF_UP);
					rez = prezrez.doubleValue();

					calc.gettextjos().setText(Double.toString(rez));
					calc.gettextsus().setText(Double.toString(rez) + op);

				} else {

					calc.gettextjos().setText(Integer.toString((int) rez));
					calc.gettextsus().setText(Integer.toString((int) rez) + op);

				}

			}

			break;

		}

		/*
		 * functie pentru realizarea operatiei si afisearea sub forma: Text sus: x op y
		 * = Text jos: rezultat
		 */

		case "=": {

			if (ok5) {
				calc.gettextsus().setText(calc.gettextsus().getText().substring(0,
						calc.gettextsus().getText().length() - calc.gettextjos().getText().length()));
				ok5 = false;
			}

			if (ok4) {

				int pozop = -1;

				for (int i = 1; i < calc.gettextsus().getText().length(); i++) {
					if (calc.gettextsus().getText().charAt(i) == '+' || calc.gettextsus().getText().charAt(i) == '-'
							|| calc.gettextsus().getText().charAt(i) == '*'
							|| calc.gettextsus().getText().charAt(i) == '/') {
						pozop = i;
						break;
					}
				}

				double x = Double.valueOf(calc.gettextjos().getText());
				double y = Double.valueOf(
						calc.gettextsus().getText().substring(pozop + 1, calc.gettextsus().getText().indexOf("=")));

				char opcurent = calc.gettextsus().getText().charAt(pozop);

				double rez = (double) 0;

				try {
					rez = calculvechi(x, opcurent, y);
				} catch (ExceptieImpartire e) {

					calc.gettextjos().setText("Eroare");
					calc.gettextsus().setText(e.getMessage());
					ok = false;
					ok2 = false;
					ok3 = true;
					ok4 = false;
					ok5 = false;

					return;

				}

				Double parteRealaRez = Math.abs(rez - (int) rez);
				Double parteRealaX = Math.abs(x - (int) x);
				Double parteRealaY = Math.abs(y - (int) y);

				if (parteRealaRez > 1.e-9) {

					BigDecimal prezrez = new BigDecimal(rez).setScale(4, RoundingMode.HALF_UP);
					rez = prezrez.doubleValue();

					calc.gettextjos().setText(Double.toString(rez));

				} else {
					calc.gettextjos().setText(Integer.toString((int) rez));
				}

				if (parteRealaX > 1.e-9) {

					BigDecimal prezx = new BigDecimal(x).setScale(4, RoundingMode.HALF_UP);
					x = prezx.doubleValue();

					calc.gettextsus().setText(Double.toString(x) + opcurent);

				} else {
					calc.gettextsus().setText(Integer.toString((int) x) + opcurent);
				}

				if (parteRealaY > 1.e-9) {

					BigDecimal prezy = new BigDecimal(y).setScale(4, RoundingMode.HALF_UP);
					y = prezy.doubleValue();

					calc.gettextsus().setText(calc.gettextsus().getText() + Double.toString(y) + "=");

				} else {
					calc.gettextsus().setText(calc.gettextsus().getText() + Integer.toString((int) y) + "=");
				}

			} else {

				if (ok) {
					if (ok2) {

						double x = Double.valueOf(
								calc.gettextsus().getText().substring(0, calc.gettextsus().getText().length() - 1));
						double y = Double.valueOf(calc.gettextjos().getText());

						char opold = calc.gettextsus().getText().charAt(calc.gettextsus().getText().length() - 1);

						/*
						 * Calcul prima variabila cu a doua pentru a da rezultatul si a adauga noua
						 * operatie (x +-/* y )
						 */

						double rez = 0;

						try {
							rez = calculvechi(x, opold, y);
						} catch (ExceptieImpartire e) {
							calc.gettextjos().setText("Eroare");
							calc.gettextsus().setText(e.getMessage());
							ok = false;
							ok2 = false;
							ok3 = true;
							ok4 = false;
							return;
						}

						Double parteRealaRez = Math.abs(rez - (int) rez);
						Double parteRealaX = Math.abs(x - (int) x);
						Double parteRealaY = Math.abs(y - (int) y);

						if (parteRealaRez > 1.e-9) {

							BigDecimal prezrez = new BigDecimal(rez).setScale(4, RoundingMode.HALF_UP);
							rez = prezrez.doubleValue();

							calc.gettextjos().setText(Double.toString(rez));

						} else {
							calc.gettextjos().setText(Integer.toString((int) rez));
						}

						if (parteRealaX > 1.e-9) {

							BigDecimal prezx = new BigDecimal(x).setScale(4, RoundingMode.HALF_UP);
							x = prezx.doubleValue();

							calc.gettextsus().setText(Double.toString(x) + opold);

						} else {
							calc.gettextsus().setText(Integer.toString((int) x) + opold);
						}

						if (parteRealaY > 1.e-9) {

							BigDecimal prezy = new BigDecimal(y).setScale(4, RoundingMode.HALF_UP);
							y = prezy.doubleValue();

							calc.gettextsus().setText(calc.gettextsus().getText() + Double.toString(y) + "=");

						} else {
							calc.gettextsus().setText(calc.gettextsus().getText() + Integer.toString((int) y) + "=");
						}

						ok4 = true;
						ok = false;
					} else {

						calc.gettextsus().setText(calc.gettextjos().getText() + op);
						ok2 = true;
						ok = false;
					}
				} else {
					if (ok2) {
						if (calc.gettextsus().getText().length() == 2) {
							calc.gettextsus().setText(calc.gettextsus().getText().charAt(0) + op);
						} else {
							calc.gettextsus().setText(
									calc.gettextsus().getText().substring(0, calc.gettextsus().getText().length() - 1)
											+ op);
						}
					}
				}

			}

			break;

		}

		default: {
			break;
		}

		}

	}

	/*
	 * functie care verifica exceptie pentru radical si o arunca
	 */

	private Double calculRadical(Double x) throws ExceptieRadical {

		Double rez = (double) 0;

		if (x < 0) {
			throw new ExceptieRadical();
		}

		rez = Math.sqrt(x);

		return rez;

	}

	private void initEvenimente() {

		calc.gettextjos().setText("0");
		calc.gettextsus().setText("");

		/*
		 * Ascultator pentru toate evenimentele
		 */

		ActionListener action = new ActionListener() {

			public void actionPerformed(ActionEvent e) {

				String val = e.getActionCommand().toString();

				switch (val) {

				/*
				 * negarea noului numar introdus (x * (-1))
				 */

				case "+/-": {
					if (calc.gettextjos().getText().equals("0")) {
						break;
					} else {
						double var = Double.valueOf(calc.gettextjos().getText()) * (-1);

						double parteReala = Math.abs(var - (int) var);

						if (parteReala > 1.e-9) {

							BigDecimal prezvar = new BigDecimal(var).setScale(4, RoundingMode.HALF_UP);
							var = prezvar.doubleValue();

							calc.gettextjos().setText(Double.toString(var));

						} else {

							calc.gettextjos().setText(Integer.toString((int) var));

						}

						break;

					}
				}

				/*
				 * cazul pentru scriere de numere
				 */

				case "1", "2", "3", "4", "5", "6", "7", "8", "9", "0": {

					/*
					 * conditie pentru a pastra precizia de 4 zecimale la valorile introduse
					 */

					if (calc.gettextjos().getText().substring(calc.gettextjos().getText().indexOf(".") + 1,
							calc.gettextjos().getText().length()).length() == 4 && ok) {

						break;

					}


					/*
					 * caz pentru a sterge in cazul in care s-a introdus un numar nou si sus nu este
					 * niciun calcul in asteptare (ok2 = false) si apoi a fost apasat un operator
					 * special. Daca numarul nu este cel dorit atunci prins apasare cele doua
					 * campuri text se reseteaza
					 */

					if (calc.gettextjos().getText().equals(calc.gettextsus().getText())) {
						calc.gettextsus().setText("");
						calc.gettextjos().setText(val);
						ok = true;
						ok2 = false;
						break;
					}

					/*
					 * aceeasi functionalitate doar ca cazul in care este deja o operatie sus in
					 * asteptare si al doilea numar pe care l-am introdus cu operatie speciala nu
					 * este cel dorit
					 */

					if (ok5) {

						calc.gettextsus().setText(calc.gettextsus().getText().substring(0,
								calc.gettextsus().getText().length() - calc.gettextjos().getText().length()));
						calc.gettextjos().setText(val);
						ok = true;
						ok2 = true;
						ok5 = false;
						break;
					}

					/*
					 * resetarea campurilor de text in cazul in care a fost aruncata o exceptie sau
					 * dupa ce s-a apasat egal
					 */

					if (ok3 || ok4) {
						calc.gettextjos().setText(val);
						calc.gettextsus().setText("");
						ok4 = false;
						ok3 = false;
						ok2 = false;
						ok = true;
						break;
					}

					if (calc.gettextjos().getText().equals("0") || !ok) {
						calc.gettextjos().setText(val);
						ok = true;
						break;
					} else {
						calc.gettextjos().setText(calc.gettextjos().getText() + val);
						break;
					}

				}

				case "+", "-", "*", "/": {
					if (ok || ok2) {
						calcul(val);
						break;
					}
					break;
				}

				case "=": {

					calcul(val);

					break;
				}

				/*
				 * caz buton stergere
				 */

				case "str": {

					if (ok5) {

						calc.gettextsus().setText(calc.gettextsus().getText().substring(0,
								calc.gettextsus().getText().length() - calc.gettextjos().getText().length()));
						calc.gettextjos().setText(val);
						ok = true;
						ok2 = true;
						ok5 = false;
						break;
					}

					if (ok4) {
						calc.gettextsus().setText("");
						ok4 = false;
						break;
					}
					if (ok) {
						if (calc.gettextjos().getText().length() == 1 && calc.gettextjos().getText() != "0") {
							calc.gettextjos().setText("0");
						} else {
							calc.gettextjos().setText(
									calc.gettextjos().getText().substring(0, calc.gettextjos().getText().length() - 1));
						}
						break;
					}
					if (ok3) {
						calc.gettextjos().setText("0");
						calc.gettextsus().setText("");
						ok = true;
						ok2 = false;
						ok3 = false;
						break;
					}

					break;

				}

				case "C": {
					calc.gettextjos().setText("0");
					calc.gettextsus().setText("");
					ok = true;
					ok2 = false;
					ok3 = false;
					break;
				}

				case "CE": {
					if (ok3 || ok4) {

						calc.gettextjos().setText("0");
						calc.gettextsus().setText("");
						ok = true;
						ok2 = false;
						ok3 = false;
						ok4 = false;
						break;

					} else {
						if (ok) {
							calc.gettextjos().setText("0");
							ok = true;
							break;
						}
					}
					break;
				}

				case "%": {
					if (!ok2) {
						calc.gettextjos().setText("0");
						calc.gettextsus().setText("");
						ok = true;
						ok2 = false;
						break;
					} else {
						calcul(val);
						break;
					}
				}

				case "1/x": {
					if (!ok2 || ok4) {
						Double var = Double.valueOf(calc.gettextjos().getText());
						double rez = 0;

						try {
							rez = calculvechi(1.0, '/', var);
						} catch (ExceptieImpartire e1) {

							calc.gettextjos().setText("Eroare");
							calc.gettextsus().setText(e1.getMessage());
							ok = false;
							ok2 = false;
							ok3 = true;
							ok4 = false;
							ok5 = false;
							return;

						}

						double parteReala = Math.abs(rez - (int) rez);

						if (parteReala > 1.e-9) {

							BigDecimal prezrez = new BigDecimal(rez).setScale(4, RoundingMode.HALF_UP);
							rez = prezrez.doubleValue();

							calc.gettextjos().setText(Double.toString(rez));
							calc.gettextsus().setText(Double.toString(rez));

						} else {

							calc.gettextjos().setText(Integer.toString((int) rez));
							calc.gettextsus().setText(Integer.toString((int) rez));

						}

						ok = true;
						ok2 = false;
						ok4 = true;
						break;

					} else {
						calcul(val);
						break;
					}
				}

				case "x^2": {
					if (!ok2 || ok4) {
						double rez = Math.pow(Double.valueOf(calc.gettextjos().getText()), 2);

						double parteReala = Math.abs(rez - (int) rez);

						if (parteReala > 1.e-9) {

							BigDecimal prezrez = new BigDecimal(rez).setScale(4, RoundingMode.HALF_UP);
							rez = prezrez.doubleValue();

							calc.gettextjos().setText(Double.toString(rez));
							calc.gettextsus().setText(Double.toString(rez));

						} else {

							calc.gettextjos().setText(Integer.toString((int) rez));
							calc.gettextsus().setText(Integer.toString((int) rez));

						}

						ok = true;
						ok2 = false;
						ok4 = true;
						break;

					} else {
						calcul(val);
						break;
					}
				}

				case "rad(x)": {
					// cannot calculate the square root of a negative value

					if (!ok2 || ok4) {
						Double x = Double.valueOf(calc.gettextjos().getText());

						double rez = 0;

						try {
							rez = calculRadical(x);
						} catch (ExceptieRadical e2) {

							calc.gettextjos().setText("Eroare");
							calc.gettextsus().setText(e2.getMessage());
							ok = false;
							ok2 = false;
							ok3 = true;
							ok4 = false;
							ok5 = false;
							return;

						}

						double parteReala = Math.abs(rez - (int)rez);
						
						if (parteReala > 1.e-9) {

							BigDecimal prezrez = new BigDecimal(rez).setScale(4, RoundingMode.HALF_UP);
							rez = prezrez.doubleValue();

							calc.gettextjos().setText(Double.toString(rez));
							calc.gettextsus().setText(Double.toString(rez));

						} else {

							calc.gettextjos().setText(Integer.toString((int) rez));
							calc.gettextsus().setText(Integer.toString((int) rez));

						}

						ok = true;
						ok2 = false;
						ok4 = true;
						break;
					} else {
						calcul(val);
						break;
					}
				}

				default: {

					if (calc.gettextjos().getText().contains(val)) {
						break;
					} else {
						calc.gettextjos().setText(calc.gettextjos().getText() + val);
					}

					break;
				}

				}

			}

		};

		calc.getbtn0().addActionListener(action);
		calc.getbtn1().addActionListener(action);
		calc.getbtn2().addActionListener(action);
		calc.getbtn3().addActionListener(action);
		calc.getbtn4().addActionListener(action);
		calc.getbtn5().addActionListener(action);
		calc.getbtn6().addActionListener(action);
		calc.getbtn7().addActionListener(action);
		calc.getbtn8().addActionListener(action);
		calc.getbtn9().addActionListener(action);

		calc.getbtnadunare().addActionListener(action);
		calc.getbtnscadere().addActionListener(action);
		calc.getbtninmultire().addActionListener(action);
		calc.getbtnimpartire().addActionListener(action);

		calc.getbtnvirgula().addActionListener(action);
		calc.getbtnnegare().addActionListener(action);

		calc.getbtnclear().addActionListener(action);
		calc.getbtnclearall().addActionListener(action);
		calc.getbtnsterge().addActionListener(action);

		calc.getbtnlapatrat().addActionListener(action);
		calc.getbtnradical().addActionListener(action);
		calc.getbtnfractie().addActionListener(action);
		calc.getbtnprocent().addActionListener(action);

		calc.getbtnegal().addActionListener(action);

	}

}
package lab07.pb3;

public class ExceptieImpartire extends Exception{

	private static final long serialVersionUID = 1L;
	
	public ExceptieImpartire() {
		super("Cannot divide by zero");
	}
	
}

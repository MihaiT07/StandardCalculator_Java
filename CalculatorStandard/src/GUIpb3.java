package lab07.pb3;

import java.awt.EventQueue;

public class GUIpb3 {
	
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					
					TestPrb3 frame = new TestPrb3();
					frame.setVisible(true);
					Control control = new Control(frame);
					
				} 
				
				catch (Exception e) {
					e.printStackTrace();
				}
				
			}
			
		});		
		
	}
	
}

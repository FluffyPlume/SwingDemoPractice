package jswinglivedemo;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;
import javax.swing.WindowConstants;

public class Main {

	public static void main(String[] args) {
		SwingUtilities.invokeLater(() -> {
			var appFrame = new JFrame("Buy Iphone 17 Pro");
			appFrame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
		
			appFrame.add(new PhonePurchaseForm());

			appFrame.pack();
			appFrame.setLocationRelativeTo(null);
			appFrame.setVisible(true);
		
		});
	}

}

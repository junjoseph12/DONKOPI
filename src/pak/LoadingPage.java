package pak;

import java.awt.Color;
import java.awt.Image;
import java.awt.Toolkit;

import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import javax.swing.WindowConstants;
import javax.swing.border.BevelBorder;

public class LoadingPage {

	private JFrame frmWelcome;
	JProgressBar progressBar = new JProgressBar();

	LoadingPage() {

		frmWelcome = new JFrame();
		frmWelcome.setIconImage(Toolkit.getDefaultToolkit().getImage(getClass().getResource("/resources/logo1.png")));
		frmWelcome.setResizable(false);
		frmWelcome.setVisible(true);
		frmWelcome.getContentPane().setBackground(new Color(0, 0, 0));
		frmWelcome.getContentPane().setLayout(null);


		JPanel panel = new JPanel();
		panel.setBorder(new BevelBorder(BevelBorder.RAISED, null, null, null, null));
		panel.setBackground(new Color(102, 51, 0));
		panel.setBounds(0, 0, 422, 262);
		frmWelcome.getContentPane().add(panel);
		panel.setLayout(null);

		ImageIcon logo = new ImageIcon(getClass().getResource("/resources/logo.png"));
		Image img = logo.getImage();
        Image resizedImage = img.getScaledInstance(330, 320, Image.SCALE_SMOOTH); // Set the desired size (width, height)
        ImageIcon resizedIcon = new ImageIcon(resizedImage);

		JLabel logoPic = new JLabel(resizedIcon);
		logoPic.setBounds(83, 11, 256, 240);
		panel.add(logoPic);
		progressBar.setBackground(new Color(153, 51, 0));
		progressBar.setForeground(new Color(204, 102, 0));
		progressBar.setBounds(0, 261, 422, 16);
		frmWelcome.getContentPane().add(progressBar);

		progressBar.setValue(0);
		progressBar.setStringPainted(true);
		frmWelcome.setBounds(100, 100, 438, 316);
		frmWelcome.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
		frmWelcome.setLocationRelativeTo(null);
		fill();

		new LandingPage();

		frmWelcome.dispose();
	}


	public void fill() {

		int counter = 0;

		while(counter <= 100) {

			progressBar.setValue(counter);
			try {
				Thread.sleep(20);
			}catch(InterruptedException e){
		        e.printStackTrace();
		}
			counter += 1;
	}

}
}

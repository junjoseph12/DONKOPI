package pak;

import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.WindowConstants;
import javax.swing.border.BevelBorder;

public class LandingPage {

	private JFrame frmWelcome;

	LandingPage() {

		frmWelcome = new JFrame();
		frmWelcome.setIconImage(Toolkit.getDefaultToolkit().getImage(getClass().getResource("/resources/logo1.png")));
		frmWelcome.setTitle("WELCOME");
		frmWelcome.setResizable(false);
		frmWelcome.setVisible(true);
		frmWelcome.getContentPane().setBackground(new Color(0, 0, 0));
		frmWelcome.getContentPane().setLayout(null);


		JPanel panel = new JPanel();
		panel.setBorder(new BevelBorder(BevelBorder.RAISED, null, null, null, null));
		panel.setBackground(new Color(102, 51, 0));
		panel.setBounds(0, 0, 568, 260);
		frmWelcome.getContentPane().add(panel);
		panel.setLayout(null);

		JLabel CompanyName = new JLabel("DON KOPI");
		CompanyName.setForeground(new Color(0, 0, 0));
		CompanyName.setFont(new Font("Arial Black", Font.BOLD, 50));
		CompanyName.setBounds(257, 149, 290, 65);
		panel.add(CompanyName);

		JLabel WelcomeLable = new JLabel("WELCOME");
		WelcomeLable.setFont(new Font("Arial Black", Font.BOLD, 35));
		WelcomeLable.setForeground(new Color(0, 0, 0));
		WelcomeLable.setBounds(296, 41, 208, 35);
		panel.add(WelcomeLable);

		JLabel ToLabel = new JLabel("to");
		ToLabel.setForeground(new Color(0, 0, 0));
		ToLabel.setFont(new Font("ScriptC", Font.BOLD, 50));
		ToLabel.setBounds(378, 95, 52, 56);
		panel.add(ToLabel);

		ImageIcon logo = new ImageIcon(getClass().getResource("/resources/logo.png"));
		Image img = logo.getImage();
        Image resizedImage = img.getScaledInstance(330, 320, Image.SCALE_SMOOTH); // Set the desired size (width, height)
        ImageIcon resizedIcon = new ImageIcon(resizedImage);

		JLabel logoPic = new JLabel(resizedIcon);
		logoPic.setBounds(10, 9, 237, 240);
		panel.add(logoPic);
		
		JLabel lblNewLabel = new JLabel("\"Rise and Shine, it's coffee time!\"");
		lblNewLabel.setForeground(new Color(0, 0, 0));
		lblNewLabel.setFont(new Font("Segoe Script", Font.BOLD, 15));
		lblNewLabel.setBounds(267, 214, 268, 35);
		panel.add(lblNewLabel);

		JButton ContinueLabel = new JButton("CLICK HERE TO CONTINUE");
		ContinueLabel.setForeground(new Color(0, 0, 0));
		ContinueLabel.setFont(new Font("Arial Black", Font.BOLD, 15));
		ContinueLabel.setBackground(new Color(153, 102, 0));
		ContinueLabel.setFocusable(false);
		ContinueLabel.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {

				new OrderMenu();

				frmWelcome.dispose();

			}
		});
		ContinueLabel.setBounds(0, 260, 568, 50);
		frmWelcome.getContentPane().add(ContinueLabel);
		frmWelcome.setBounds(100, 100, 584, 350);
		frmWelcome.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
		frmWelcome.setLocationRelativeTo(null);
	}
}

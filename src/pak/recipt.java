package pak;

import java.awt.Font;
import java.io.FileWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.WindowConstants;
import javax.swing.border.EmptyBorder;

public class recipt extends JFrame {

	private JPanel ReciptPanel;

	public recipt(List<Object[]> orderDetails, double totalAmount) {
		setResizable(false);
		setTitle("RECEIPT");

		setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 374, 594);
		ReciptPanel = new JPanel();
		ReciptPanel.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(ReciptPanel);
		ReciptPanel.setLayout(null);

		JLabel CompNameLabel = new JLabel("DON KOPI SA CTU");
		CompNameLabel.setFont(new Font("Monospaced", Font.PLAIN, 10));
		CompNameLabel.setBounds(128, 11, 101, 20);
		ReciptPanel.add(CompNameLabel);

		JLabel CorpLabel = new JLabel("KBJ COFFEE CORP.");
		CorpLabel.setFont(new Font("Monospaced", Font.PLAIN, 10));
		CorpLabel.setBounds(128, 27, 101, 20);
		ReciptPanel.add(CorpLabel);

		JLabel AddressLabel = new JLabel("POGI STREET RIGHT GATE GWAPO HWY CEBU");
		AddressLabel.setFont(new Font("Monospaced", Font.PLAIN, 10));
		AddressLabel.setBounds(64, 42, 229, 20);
		ReciptPanel.add(AddressLabel);

		JLabel LineLabel_1 = new JLabel("=====================================");
		LineLabel_1.setFont(new Font("Arial", Font.PLAIN, 14));
		LineLabel_1.setBounds(31, 73, 296, 14);
		ReciptPanel.add(LineLabel_1);

		JLabel LineLabel_2 = new JLabel("=====================================");
		LineLabel_2.setFont(new Font("Arial", Font.PLAIN, 14));
		LineLabel_2.setBounds(31, 108, 296, 14);
		ReciptPanel.add(LineLabel_2);

		LocalDateTime currentDateTime = LocalDateTime.now();
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy HH:mm:ss");
	    String date = formatter.format(currentDateTime);


		JLabel DateLabel = new JLabel(date);
		DateLabel.setFont(new Font("Monospaced", Font.PLAIN, 12));
		DateLabel.setBounds(31, 88, 163, 20);
		ReciptPanel.add(DateLabel);

		JLabel ItemlLabel = new JLabel("ITEM");
		ItemlLabel.setFont(new Font("Monospaced", Font.PLAIN, 11));
		ItemlLabel.setBounds(31, 126, 46, 14);
		ReciptPanel.add(ItemlLabel);

		JLabel QtyLabel = new JLabel("QTY");
		QtyLabel.setFont(new Font("Monospaced", Font.PLAIN, 11));
		QtyLabel.setBounds(199, 126, 30, 14);
		ReciptPanel.add(QtyLabel);

		JLabel PriceLabel = new JLabel("PRICE");
		PriceLabel.setFont(new Font("Monospaced", Font.PLAIN, 11));
		PriceLabel.setBounds(286, 126, 41, 14);
		ReciptPanel.add(PriceLabel);

		JLabel LineLabel_3 = new JLabel("----------------------------------------------------------\r\n\r\n");
		LineLabel_3.setFont(new Font("Arial", Font.PLAIN, 15));
		LineLabel_3.setBounds(31, 144, 296, 14);
		ReciptPanel.add(LineLabel_3);

		 int yPosition = 160;
	        for (Object[] row : orderDetails) {

	            JLabel itemName = new JLabel(row[1].toString());
	            itemName.setFont(new Font("Monospaced", Font.PLAIN, 10));
	            itemName.setBounds(31, yPosition, 150, 14);
	            ReciptPanel.add(itemName);

	            JLabel itemSize= new JLabel(row[2].toString());
	            itemSize.setFont(new Font("Monospaced", Font.PLAIN, 10));
	            itemSize.setBounds(144, yPosition, 30, 14);
	            ReciptPanel.add(itemSize);

	            JLabel itemQty = new JLabel(row[3].toString());
	            itemQty.setFont(new Font("Monospaced", Font.PLAIN, 10));
	            itemQty.setBounds(199, yPosition, 30, 14);
	            ReciptPanel.add(itemQty);

	            JLabel itemPrice = new JLabel(row[4].toString());
	            itemPrice.setFont(new Font("Monospaced", Font.PLAIN, 10));
	            itemPrice.setBounds(286, yPosition, 41, 14);
	            ReciptPanel.add(itemPrice);

	            try {
		            FileWriter writer = new FileWriter("sold.txt", true);
		            writer.write(row[1]+ ", " +row[2]+ ", " +row[3]+ ", " +row[4]+ ", " +date);
		            writer.write(System.getProperty("line.separator"));
		            writer.close();
		            System.out.println("Save Recipt Complete!");
		        } catch (Exception ex) {
		            ex.printStackTrace();
		        }

	            yPosition += 20;
	        }

	        JLabel LineLabel_4 = new JLabel("----------------------------------------------------------\r\n\r\n");
	        LineLabel_4.setFont(new Font("Arial", Font.PLAIN, 15));
	        LineLabel_4.setBounds(31, yPosition, 296, 14);
	        ReciptPanel.add(LineLabel_4);

	        JLabel TotalLabel = new JLabel("Total: ₱" + String.format("%.2f", totalAmount));
	        TotalLabel.setFont(new Font("Monospaced", Font.PLAIN, 12));
	        TotalLabel.setBounds(199, yPosition + 20, 128, 20);
	        ReciptPanel.add(TotalLabel);

	        JLabel SizeLabel = new JLabel("SIZE");
	        SizeLabel.setFont(new Font("Monospaced", Font.PLAIN, 11));
	        SizeLabel.setBounds(144, 126, 30, 14);
	        ReciptPanel.add(SizeLabel);

	}
}

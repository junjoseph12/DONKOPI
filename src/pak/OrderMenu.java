package pak;

import java.awt.Color;
import java.awt.Component;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Image;
import java.awt.SystemColor;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.ScrollPaneConstants;
import javax.swing.WindowConstants;
import javax.swing.border.BevelBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

public class OrderMenu extends JFrame {

	private JPanel MainPanel;
	private JTable table = new JTable();
	private JTextField AmountTxt;
    private JLabel TotalLabel;
    private OrderMenu orderMen;
    private JLabel ChangeLabel;
    JPanel panel_2 = new JPanel();

	public OrderMenu() {
		//gui
		setIconImage(Toolkit.getDefaultToolkit().getImage(getClass().getResource("/resources/logo1.png")));
		setTitle("KBJCoffeeCorp.");
		setVisible(true);
		setResizable(false);
		setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
		setBounds(100, 100, 1182, 708);
		MainPanel = new JPanel();
		MainPanel.setBackground(new Color(51, 0, 0));
		MainPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		setLocationRelativeTo(null);

		setContentPane(MainPanel);
		MainPanel.setLayout(null);

		//Display panel para sa Products
		JPanel DisplayCoffee = new JPanel();
		DisplayCoffee.setBackground(new Color(102, 51, 0));
		DisplayCoffee.setForeground(Color.BLACK);
		DisplayCoffee.setBorder(new BevelBorder(BevelBorder.RAISED, null, null, null, null));
		DisplayCoffee.setBounds(10, 75, 790, 583);
		MainPanel.add(DisplayCoffee);
		DisplayCoffee.setLayout(null);

		//scroll for display coffee
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(10, 11, 770, 561);
		DisplayCoffee.add(scrollPane);
		scrollPane.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
		scrollPane.getViewport().setOpaque(false);
		scrollPane.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 3, true));

		//display product
		JPanel panel = new JPanel();
		panel.setBackground(new Color(204, 102, 0));
		scrollPane.setViewportView(panel);
		panel.setBorder(BorderFactory.createEmptyBorder(4, 4, 4, 4));
		panel.setLayout(new WarpLayout(FlowLayout.LEADING));
		WarpLayout layout = new WarpLayout(FlowLayout.LEFT, 17, 10);
		panel.setLayout(layout);

		//order summary
		JPanel OrderPanel = new JPanel();
		OrderPanel.setBorder(new BevelBorder(BevelBorder.RAISED, null, null, null, null));
		OrderPanel.setBackground(new Color(102, 51, 0));
		OrderPanel.setBounds(810, 11, 347, 647);
		MainPanel.add(OrderPanel);
		OrderPanel.setLayout(null);

		//scroll for the table summary
		JScrollPane ScrollSummary = new JScrollPane();
		ScrollSummary.setBounds(10, 54, 327, 317);
		OrderPanel.add(ScrollSummary);

		//table for order summary
		table.setSelectionForeground(new Color(255, 255, 255));
		table.setSelectionBackground(new Color(64, 0, 0));
		table.getTableHeader().setOpaque(false);
		table.getTableHeader().setBackground(new Color(169,64,7));
		table.getTableHeader().setForeground(new Color(255, 255, 255));
		table.setGridColor(new Color(0, 0, 0));
		table.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
		table.setColumnSelectionAllowed(false);
		table.setRowSelectionAllowed(true);
		table.setModel(new DefaultTableModel(
			new Object[][] {
			},
			new String[] {
				"No", "Name", "Type", "Quantity", "Price"
			}
		));
		//cells size
		table.getColumnModel().getColumn(0).setPreferredWidth(30);
		table.getColumnModel().getColumn(0).setMinWidth(30);
		table.getColumnModel().getColumn(0).setMaxWidth(30);
		table.getColumnModel().getColumn(2).setPreferredWidth(40);
		table.getColumnModel().getColumn(2).setMinWidth(40);
		table.getColumnModel().getColumn(2).setMaxWidth(40);
		ScrollSummary.setViewportView(table);

		//custome color for our table
		CustomColorTable CustomColor = new CustomColorTable();
	    for (int i = 0; i < table.getColumnCount(); i++) {
	        table.getColumnModel().getColumn(i).setCellRenderer(CustomColor);
	    }

		CoffeeLayout Coffee = new CoffeeLayout(table, (DefaultTableModel)table.getModel(), this);

		//total label
	    TotalLabel = new JLabel("Total: ");
	    TotalLabel.setForeground(SystemColor.controlHighlight);
	    TotalLabel.setFont(new Font("Arial", Font.BOLD, 20));
	    TotalLabel.setBounds(51, 382, 211, 27);
	    OrderPanel.add(TotalLabel);

	    //amount label
	    JLabel AmountLabel = new JLabel("Amount:");
	    AmountLabel.setForeground(SystemColor.controlHighlight);
	    AmountLabel.setFont(new Font("Arial", Font.BOLD, 20));
	    AmountLabel.setBounds(31, 420, 103, 27);
	    OrderPanel.add(AmountLabel);

	    //change label
	    ChangeLabel = new JLabel("Change:");
	    ChangeLabel.setForeground(SystemColor.controlHighlight);
	    ChangeLabel.setFont(new Font("Arial", Font.BOLD, 20));
	    ChangeLabel.setBounds(31, 458, 201, 27);
	    OrderPanel.add(ChangeLabel);

	    //amount textfield
	    AmountTxt = new JTextField();
	    AmountTxt.setForeground(new Color(0, 0, 0));
	    AmountTxt.setBackground(new Color(204, 153, 0));
	    AmountTxt.addActionListener(new ActionListener() {
	        @Override
	        public void actionPerformed(ActionEvent e) {
	            try {
	                // Get the total amount and the amount entered by the user
	                double totalAmount = getTotalAmount();
	                double enteredAmount = Double.parseDouble(AmountTxt.getText());
	                // Calculate change
	                double change = enteredAmount - totalAmount;
	                // Update the change label
	                ChangeLabel.setText("Change: ₱" + String.format("%.2f", change));
	            } catch (NumberFormatException ex) {
	                JOptionPane.showMessageDialog(null, "Invalid input. Please enter a valid amount.");
	            }
	        }
	    });
	    AmountTxt.setFont(new Font("Tahoma", Font.PLAIN, 20));
	    AmountTxt.setBounds(113, 420, 188, 27);
	    OrderPanel.add(AmountTxt);

	    //pay button
	    JButton PayBtn = new JButton("PLACE ORDER");
	    PayBtn.setForeground(Color.BLACK);
	    PayBtn.setBackground(new Color(204, 153, 0));
	    PayBtn.setFocusable(false);
	    PayBtn.addActionListener(new ActionListener() {
	    	@Override
			public void actionPerformed(ActionEvent e) {

	    		 JOptionPane.showMessageDialog(null, "Order Complete!");
	    		  DefaultTableModel model = (DefaultTableModel) table.getModel();
	                List<Object[]> orderDetails = new ArrayList<>();
	                for (int i = 0; i < model.getRowCount(); i++) {
	                    Object[] row = new Object[model.getColumnCount()];
	                    for (int j = 0; j < model.getColumnCount(); j++) {
	                        row[j] = model.getValueAt(i, j);
	                    }
	                    orderDetails.add(row);
	                }
	                // Get the total amount
	                double totalAmount = getTotalAmount();

	                int rowCount = model.getRowCount();
	                for (int i = rowCount - 1; i >= 0; i--) {
	                    String productName = model.getValueAt(i, 1).toString(); // Assuming product name is at index 1
	                    int quantity = Integer.parseInt(model.getValueAt(i, 3).toString()); // Assuming quantity is at index 3

	                    updateQuantity(productName, quantity);
	                }
	                model.setRowCount(0); // Clear the table
	                updateTotal(); // Update total after clearing the table
	                ChangeLabel.setText("Change:");
	                AmountTxt.setText("");

	                // Open the receipt window
	                recipt receipt = new recipt(orderDetails, totalAmount);
	                receipt.setVisible(true);

	    	}
	    });
	    PayBtn.setFont(new Font("Arial Black", Font.BOLD, 20));
	    PayBtn.setBounds(51, 496, 250, 68);
	    OrderPanel.add(PayBtn);

	    //delete button
	    JButton DeleteBtn = new JButton("DELETE");
	    DeleteBtn.setBackground(new Color(204, 153, 0));
	    DeleteBtn.setForeground(new Color(0, 0, 0));
	    DeleteBtn.setFocusable(false);
	    DeleteBtn.addActionListener(new ActionListener() {
	    	@Override
			public void actionPerformed(ActionEvent e) {
	    		int[] selectedRows = table.getSelectedRows();
                if (selectedRows.length > 0) {
                    DefaultTableModel model = (DefaultTableModel) table.getModel();

                        for (int i = selectedRows.length - 1; i >= 0; i--) {
                            int modelIndex = selectedRows[i];
                            model.removeRow(modelIndex);
                        }
                        JOptionPane.showMessageDialog(null, "Selected rows deleted successfully.");
                        updateTotal();
                } else {
                    JOptionPane.showMessageDialog(null, "No rows selected for deletion.");
                }
	        }
	    });
	    DeleteBtn.setFont(new Font("Arial Black", Font.PLAIN, 15));
	    DeleteBtn.setBounds(31, 581, 129, 44);
	    OrderPanel.add(DeleteBtn);

	    //cancel buttom
	    JButton CancelBtn = new JButton("CLEAR");
	    CancelBtn.setBackground(new Color(204, 153, 0));
	    CancelBtn.setForeground(new Color(0, 0, 0));
	    CancelBtn.setFocusable(false);
	    CancelBtn.addActionListener(new ActionListener() {
	    	@Override
			public void actionPerformed(ActionEvent e) {
	    		  DefaultTableModel model = (DefaultTableModel) table.getModel();
	    		   int rowCount = model.getRowCount();
	    		   for (int i = rowCount - 1; i >= 0; i--) {
	    		            model.removeRow(i);
	    		   }
	    		   JOptionPane.showMessageDialog(null, "All products deleted successfully.");
	    		   updateTotal();
	    	}
	    });
	    CancelBtn.setFont(new Font("Arial Black", Font.PLAIN, 15));
	    CancelBtn.setBounds(184, 581, 129, 44);
	    OrderPanel.add(CancelBtn);

	    //order panel
	    JLabel OrdersLabel = new JLabel("Orders");
	    OrdersLabel.setForeground(new Color(255, 255, 255));
	    OrdersLabel.setFont(new Font("Arial Black", Font.BOLD, 23));
	    OrdersLabel.setBounds(129, 11, 103, 32);
	    OrderPanel.add(OrdersLabel);

       for (Component comp : Coffee.getComponents()) {
           panel.add(comp);
        }

        //menu panel
		JPanel MenuPanel = new JPanel();
		MenuPanel.setBorder(new BevelBorder(BevelBorder.RAISED, new Color(192, 192, 192), null, null, null));
		MenuPanel.setBackground(new Color(102, 51, 0));
		MenuPanel.setBounds(10, 11, 790, 53);
		MenuPanel.setLayout(null);
		MainPanel.add(MenuPanel);

		//admin button
		JButton AdminBtn = new JButton("ADMIN");
		ImageIcon logo = new ImageIcon(getClass().getResource("/resources/Admin1.png"));
		Image img = logo.getImage();
        Image resizedImage = img.getScaledInstance(20, 20, Image.SCALE_SMOOTH); // Set the desired size (width, height)
        ImageIcon resizedIcon = new ImageIcon(resizedImage);
        AdminBtn.setIcon(new ImageIcon(resizedImage));
		AdminBtn.setForeground(new Color(0, 0, 0));
		AdminBtn.setBackground(new Color(204, 153, 0));
		AdminBtn.setFont(new Font("Arial Black", Font.BOLD, 11));
		AdminBtn.setBounds(650, 11, 130, 29);
		AdminBtn.setFocusable(false);
		AdminBtn.setFocusable(false);
		MenuPanel.add(AdminBtn);

		//add button
		AdminBtn.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				 Admin admin = new Admin();
	                boolean isAdmin = admin.Admin();
	                if (isAdmin) {
	                    CoffeeMenu CM = new CoffeeMenu();
	                    OrderMenu.this.dispose();
	                    CM.setVisible(true);
	                }
			}
		});

		//coffee label
		JLabel CoffeeLabel = new JLabel("DON KOPI");
		CoffeeLabel.setForeground(Color.WHITE);
		CoffeeLabel.setFont(new Font("Arial Black", Font.BOLD, 25));
		CoffeeLabel.setBounds(62, 10, 179, 30);
		MenuPanel.add(CoffeeLabel);

		//logo
		ImageIcon logo1 = new ImageIcon(getClass().getResource("/resources/logo.png"));
		Image img1 = logo1.getImage();
        Image resizedImage1 = img1.getScaledInstance(52, 52, Image.SCALE_SMOOTH); // Set the desired size (width, height)
        ImageIcon resizedIcon1 = new ImageIcon(resizedImage1);

		JLabel logoLabel = new JLabel(resizedIcon1);
		logoLabel.setBounds(0, 0, 61, 53);
		MenuPanel.add(logoLabel);

	        updateTotal();
	}

	//method to update the quantity
	private void updateQuantity(String productName, int quantity) {
	    try {
	        File file = new File("food.txt");
	        File tempFile = new File("temp.txt");
	        BufferedReader reader = new BufferedReader(new FileReader(file));
	        BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile));

	        String line;
	        boolean stockAvailable = false; // Flag to check if stock is available
	        while ((line = reader.readLine()) != null) {
	            String[] data = line.split(",");
	            if (data.length >= 6 && data[0].trim().equals(productName)) {
	                int currentQuantity = Integer.parseInt(data[3].trim());
	                int updatedQuantity = currentQuantity - quantity;
	                if (updatedQuantity < 0) {
	                    // If quantity is less than or equal to 0, set the quantity to 0
	                    updatedQuantity = 0;
	                }
	                // Update the quantity
	                data[3] = String.valueOf(updatedQuantity);
	                line = String.join(",", data);
	                System.out.println("Updated quantity for " + productName + ": " + updatedQuantity); // Updated quantity
	                stockAvailable = true;
	            }
	            writer.write(line + System.getProperty("line.separator"));
	        }

	        reader.close();
	        writer.close();

	        // Delete the original file only if stock is available
	        if (stockAvailable) {
	            if (!file.delete()) {
	                throw new IOException("Could not delete original file");
	            }

	            // Rename the temporary file to the original file
	            if (!tempFile.renameTo(file)) {
	                throw new IOException("Could not rename temp file to original file");
	            }
	        } else {
	            // If stock is not available, delete the temporary file
	            tempFile.delete();
	        }
	    } catch (IOException e) {
	        e.printStackTrace();
	    }
	}

	//method for update the tota;
	public void updateTotal() {
	        double total = 0.0;
	        for (int i = 0; i < table.getRowCount(); i++) {
	            double price = (double) table.getValueAt(i, 4); // Assuming price is at column index 4
	            total += price;
	        }
	        TotalLabel.setText("Total: ₱" + String.format("%.2f", total)); // Update TotalLabel
	    }

	//method for calculating the amont
	 private double getTotalAmount() {
		    String totalText = TotalLabel.getText();
		    String totalAmountStr = totalText.split(": ")[1].replace("₱", "").trim();
		    return Double.parseDouble(totalAmountStr);
		}


}

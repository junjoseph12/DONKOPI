package pak;

import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.WindowConstants;
import javax.swing.border.BevelBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.table.DefaultTableModel;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.ScrollPaneConstants;

public class CoffeeMenu extends JFrame {

	private JPanel ManagePanel;
	private JTextField nametxt;
	private JTextField Rpricetxt;
	private JTextField Lpricetxt;
	private JTextField quantiTxt;
	private JLabel ImageVIew;
	private JTable ProductTable;
    private String imagePath;
    private JTable SalesTable;
    JLabel TotalSalesLabel;

	public CoffeeMenu() {
		setIconImage(Toolkit.getDefaultToolkit().getImage(getClass().getResource("/resources/logo1.png")));
		//gui
		setTitle("MANAGE");
		setVisible(true);
		setResizable(false);
		setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
		setBounds(100, 100, 1164, 699);
		ManagePanel = new JPanel();
		ManagePanel.setBackground(new Color(51, 0, 0));
		ManagePanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		setLocationRelativeTo(null);

		setContentPane(ManagePanel);
		ManagePanel.setLayout(null);

		//menu panel
		JPanel menupanel = new JPanel();
		menupanel.setBorder(new BevelBorder(BevelBorder.RAISED, null, null, null, null));
		menupanel.setBackground(new Color(204, 102, 0));
		menupanel.setBounds(10, 11, 162, 638);
		ManagePanel.add(menupanel);
		menupanel.setLayout(null);

		//back button
		JButton BackBtn = new JButton("BACK");
		BackBtn.setBackground(new Color(204, 153, 0));
		BackBtn.setForeground(new Color(0, 0, 0));
		BackBtn.setFont(new Font("Arial Black", Font.BOLD, 11));
		BackBtn.setFocusable(false);
		BackBtn.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				OrderMenu main = new OrderMenu();
				CoffeeMenu.this.dispose();
				main.setVisible(true);
			}
		});
		BackBtn.setBounds(10, 590, 142, 37);
		menupanel.add(BackBtn);

		//display panel
		JPanel displayPanel = new JPanel();
		displayPanel.setBorder(new BevelBorder(BevelBorder.RAISED, null, null, null, null));
		displayPanel.setBackground(new Color(255, 255, 255));
		displayPanel.setBounds(180, 11, 958, 638);
		ManagePanel.add(displayPanel);
		displayPanel.setLayout(new CardLayout(0, 0));

		//product panel
		JPanel productPanel = new JPanel();
		productPanel.setForeground(new Color(0, 0, 0));
		productPanel.setBackground(new Color(204, 102, 0));
		displayPanel.add(productPanel, "product");
		productPanel.setLayout(null);

		//scroll for product panel
		JScrollPane ProductScrollPane = new JScrollPane();
		ProductScrollPane.setBounds(10, 96, 934, 335);
		productPanel.add(ProductScrollPane);

		//table for product
		ProductTable = new JTable();
		ProductTable.setSelectionForeground(new Color(255, 255, 255));
		ProductTable.setSelectionBackground(new Color(64, 0, 0));
		ProductTable.getTableHeader().setOpaque(false);
		ProductTable.getTableHeader().setBackground(new Color(210, 105, 30));
		ProductTable.getTableHeader().setForeground(new Color(74, 4, 4));
		ProductTable.setForeground(new Color(0, 0, 0));
		ProductTable.setBorder(new BevelBorder(BevelBorder.RAISED, null, null, null, null));
		ProductTable.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
		ProductTable.setColumnSelectionAllowed(false);
		ProductTable.setRowSelectionAllowed(true);
		ProductTable.setModel(new DefaultTableModel(
			new Object[][] {
				{null, null, null, null, null, null, null},
			},
			new String[] {
				"no", "Name", "Reg Price", "Large Price", "Quantity", "Date", "File Path"
			}
		));
		//resize cells
		ProductTable.getColumnModel().getColumn(0).setPreferredWidth(30);
		ProductTable.getColumnModel().getColumn(0).setMinWidth(30);
		ProductTable.getColumnModel().getColumn(0).setMaxWidth(30);
		ProductTable.getColumnModel().getColumn(1).setPreferredWidth(200);
		ProductTable.getColumnModel().getColumn(1).setMinWidth(150);
		ProductTable.getColumnModel().getColumn(2).setPreferredWidth(60);
		ProductTable.getColumnModel().getColumn(2).setMaxWidth(60);
		ProductTable.getColumnModel().getColumn(3).setPreferredWidth(70);
		ProductTable.getColumnModel().getColumn(3).setMaxWidth(70);
		ProductTable.getColumnModel().getColumn(4).setPreferredWidth(70);
		ProductTable.getColumnModel().getColumn(4).setMaxWidth(70);
		ProductTable.getColumnModel().getColumn(5).setPreferredWidth(70);
		ProductTable.getColumnModel().getColumn(5).setMinWidth(70);
		ProductTable.getColumnModel().getColumn(5).setMaxWidth(70);
		ProductTable.getColumnModel().getColumn(6).setPreferredWidth(143);
		ProductScrollPane.setViewportView(ProductTable);

		//custom color for product table
		CustomColorTable PTable = new CustomColorTable();
		    for (int i = 0; i < ProductTable.getColumnCount(); i++) {
		        ProductTable.getColumnModel().getColumn(i).setCellRenderer(PTable);
		    }

		//call to load the data in the file and display it in the table
		loadDataFromFile();

		//action for selecting all row
		ProductTable.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
		    @Override
			public void valueChanged(ListSelectionEvent event) {
		        if (!event.getValueIsAdjusting() && ProductTable.getSelectedRow() != -1) {
		            int selectedRow = ProductTable.getSelectedRow();
		            nametxt.setText(ProductTable.getValueAt(selectedRow, 1).toString());
		            Rpricetxt.setText(ProductTable.getValueAt(selectedRow, 2).toString());
		        	Lpricetxt.setText(ProductTable.getValueAt(selectedRow, 3).toString());
		        	quantiTxt.setText(ProductTable.getValueAt(selectedRow, 4).toString());
		            imagePath = ProductTable.getValueAt(selectedRow, 6).toString();
		            if (imagePath != null && !imagePath.isEmpty()) {
		                ImageIcon imageIcon = new ImageIcon(imagePath);
		                Image image = imageIcon.getImage().getScaledInstance(ImageVIew.getWidth(), ImageVIew.getHeight(), Image.SCALE_SMOOTH);
		                ImageVIew.setIcon(new ImageIcon(image));
		            } else {
		                ImageVIew.setIcon(null);

		            }
		        }
		    }
		});

		//add button
		JButton addbtn = new JButton("ADD");
		addbtn.setBackground(new Color(204, 153, 0));
		addbtn.setForeground(new Color(0, 0, 0));
		addbtn.setFont(new Font("Arial Black", Font.PLAIN, 11));
		addbtn.setFocusable(false);
		addbtn.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {

				String name = nametxt.getText();
				String Rprice = Rpricetxt.getText();
				String Lprice = Lpricetxt.getText();
				String quantity = quantiTxt.getText();
				LocalDate currentDate = LocalDate.now();
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");
                String date = currentDate.format(formatter);

                //adding in the text file
				try {
		            FileWriter writer = new FileWriter("food.txt", true);
		            writer.write(name+ "," +Rprice+ "," +Lprice+ "," +quantity+ "," +date+"," +imagePath);
		            writer.write(System.getProperty("line.separator"));
		            writer.close();
		            JOptionPane.showMessageDialog(null, "Success");
		            nametxt.setText("");
		            Rpricetxt.setText("");
					Lpricetxt.setText("");
					quantiTxt.setText("");
					ImageVIew.setIcon(null);
	                imagePath = null;
		            loadDataFromFile();
		        } catch (Exception ex) {
		            ex.printStackTrace();
		        }

			}
		});
		addbtn.setBounds(71, 592, 89, 31);
		productPanel.add(addbtn);

		//delete button
		JButton deleteBtn = new JButton("DELETE");
		deleteBtn.setForeground(new Color(0, 0, 0));
		deleteBtn.setFocusable(false);
		deleteBtn.setBackground(new Color(204, 153, 0));
		deleteBtn.setFont(new Font("Arial Black", Font.PLAIN, 11));
		 deleteBtn.addActionListener(new ActionListener() {
	            @Override
				public void actionPerformed(ActionEvent e) {

	            	int[] selectedRows = ProductTable.getSelectedRows();
	                if (selectedRows.length > 0) {
	                    DefaultTableModel model = (DefaultTableModel) ProductTable.getModel();
	                    // Read all lines from the file
	                    try (BufferedReader br = new BufferedReader(new FileReader("food.txt"))) {
	                        List<String> lines = new ArrayList<>();
	                        String line;
	                        while ((line = br.readLine()) != null) {
	                            lines.add(line);
	                        }

	                        // Remove selected rows from the table and lines from the list
	                        for (int i = selectedRows.length - 1; i >= 0; i--) {
	                            int modelIndex = selectedRows[i];
	                            model.removeRow(modelIndex);
	                            lines.remove(modelIndex);
	                        }

	                        // Write remaining lines back to the file
	                        try (BufferedWriter bw = new BufferedWriter(new FileWriter("food.txt"))) {
	                            for (String remainingLine : lines) {
	                                bw.write(remainingLine);
	                                bw.newLine();
	                            }
	                        }
	                        JOptionPane.showMessageDialog(null, "Selected rows deleted successfully.");
	                        nametxt.setText("");
	                        Rpricetxt.setText("");
	        				Lpricetxt.setText("");
	        				quantiTxt.setText("");
	        				ImageVIew.setIcon(null);
	                        imagePath = null;
	                    } catch (IOException ex) {
	                        ex.printStackTrace();
	                    }
	                } else {
	                    JOptionPane.showMessageDialog(null, "No rows selected for deletion.");
	                }
	            }
	        });
		deleteBtn.setBounds(170, 592, 89, 31);
		productPanel.add(deleteBtn);

		//clear button
		JButton clearBtn = new JButton("CLEAR");
		clearBtn.setForeground(new Color(0, 0, 0));
		clearBtn.setBackground(new Color(204, 153, 0));
		clearBtn.setFocusable(false);
		clearBtn.setFont(new Font("Arial Black", Font.PLAIN, 11));
		clearBtn.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				nametxt.setText("");
				Rpricetxt.setText("");
				Lpricetxt.setText("");
				quantiTxt.setText("");
				ImageVIew.setIcon(null);
                imagePath = null;
			}
		});
		clearBtn.setBounds(269, 592, 89, 31);
		productPanel.add(clearBtn);

		//update button
		JButton updateBtn = new JButton("UPDATE");
		updateBtn.setForeground(new Color(0, 0, 0));
		updateBtn.setBackground(new Color(204, 153, 0));
		updateBtn.setFont(new Font("Arial Black", Font.PLAIN, 11));
		updateBtn.setFocusable(false);
		updateBtn.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				 int selectedRow = ProductTable.getSelectedRow();
			        if (selectedRow != -1) { // Check if a row is selected
			            DefaultTableModel model = (DefaultTableModel) ProductTable.getModel();
			            String name = nametxt.getText();
			            String Rprice = Rpricetxt.getText();
			            String Lprice = Lpricetxt.getText();
			            String quantity = quantiTxt.getText();
			            String ImagePath = imagePath;

			            // Update the table model
			            model.setValueAt(name, selectedRow, 1); // Name
			            model.setValueAt(Rprice, selectedRow, 2); // Regular Price
			            model.setValueAt(Lprice, selectedRow, 3); // Large Price
			            model.setValueAt(quantity, selectedRow, 4); // Quantity
			            model.setValueAt(LocalDate.now().format(DateTimeFormatter.ofPattern("MM/dd/yyyy")), selectedRow, 5); // Date
			            model.setValueAt(imagePath, selectedRow, 6); // Image path

			            // Update the data in the text file
			            try (BufferedWriter writer = new BufferedWriter(new FileWriter("food.txt"))) {
			                for (int i = 0; i < model.getRowCount(); i++) {
			                    String row = model.getValueAt(i, 1) + "," +
			                                 model.getValueAt(i, 2) + "," +
			                                 model.getValueAt(i, 3) + "," +
			                                 model.getValueAt(i, 4) + "," +
			                                 model.getValueAt(i, 5) + "," +
			                                 model.getValueAt(i, 6);
			                    writer.write(row);
			                    writer.newLine();
			                }
			                JOptionPane.showMessageDialog(null, "Row updated successfully.");
			            } catch (IOException ex) {
			                ex.printStackTrace();
			            }
			        } else {
			            JOptionPane.showMessageDialog(null, "Please select a row to update.");
			        }
			    }
		});
		updateBtn.setBounds(368, 592, 89, 31);
		productPanel.add(updateBtn);

		//name text field
		nametxt = new JTextField();
		nametxt.setBounds(176, 467, 281, 20);
		productPanel.add(nametxt);
		nametxt.setColumns(10);

		//large price text field
		Lpricetxt = new JTextField();
		Lpricetxt.setBounds(176, 530, 281, 20);
		productPanel.add(Lpricetxt);
		Lpricetxt.setColumns(10);

		//quantity text field
		quantiTxt = new JTextField();
		quantiTxt.setBounds(176, 561, 281, 20);
		productPanel.add(quantiTxt);
		quantiTxt.setColumns(10);

		//name label
		JLabel nameLabel = new JLabel("Name:");
		nameLabel.setForeground(new Color(0, 0, 0));
		nameLabel.setFont(new Font("Arial Black", Font.BOLD, 13));
		nameLabel.setBounds(117, 468, 58, 19);
		productPanel.add(nameLabel);

		//large price label
		JLabel LpriceLabel = new JLabel("Large Price:");
		LpriceLabel.setForeground(new Color(0, 0, 0));
		LpriceLabel.setFont(new Font("Arial Black", Font.BOLD, 12));
		LpriceLabel.setBounds(86, 530, 89, 20);
		productPanel.add(LpriceLabel);

		//quantity label
		JLabel quantLabel = new JLabel("Quantity:");
		quantLabel.setForeground(new Color(0, 0, 0));
		quantLabel.setFont(new Font("Arial Black", Font.BOLD, 12));
		quantLabel.setBounds(107, 561, 68, 20);
		productPanel.add(quantLabel);

		//improt image button
		JButton importBtn = new JButton("IMPORT");
		importBtn.setForeground(new Color(0, 0, 0));
		importBtn.setBackground(new Color(204, 153, 0));
		importBtn.setFont(new Font("Arial Black", Font.BOLD, 12));
		importBtn.setFocusable(false);
		importBtn.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				//declare for file choosing so we can pick an image
				JFileChooser fileChooser = new JFileChooser();
                fileChooser.setFileSelectionMode(JFileChooser.FILES_ONLY);
                FileNameExtensionFilter filter = new FileNameExtensionFilter("Image files", "jpeg", "jpg", "png");
                fileChooser.setFileFilter(filter);

                int result = fileChooser.showOpenDialog(null);

                if (result == JFileChooser.APPROVE_OPTION) {
                    File selectedFile = fileChooser.getSelectedFile();
                    imagePath = selectedFile.getAbsolutePath();
                    ImageIcon imageIcon = new ImageIcon(imagePath);
                    Image image = imageIcon.getImage().getScaledInstance(ImageVIew.getWidth(), ImageVIew.getHeight(), Image.SCALE_SMOOTH);
                    ImageVIew.setIcon(new ImageIcon(image));
                }
			}
		});
		importBtn.setBounds(680, 587, 143, 36);
		productPanel.add(importBtn);

		//regular price label
		JLabel RpriceLabel = new JLabel("Regular Price:");
		RpriceLabel.setForeground(new Color(0, 0, 0));
		RpriceLabel.setFont(new Font("Arial Black", Font.BOLD, 12));
		RpriceLabel.setBounds(71, 499, 104, 20);
		productPanel.add(RpriceLabel);

		//regular textfield
		Rpricetxt = new JTextField();
		Rpricetxt.setColumns(10);
		Rpricetxt.setBounds(176, 499, 281, 20);
		productPanel.add(Rpricetxt);

		//image panel
		JPanel ImagePanel = new JPanel();
		ImagePanel.setBackground(new Color(210, 105, 30));
		ImagePanel.setBorder(new BevelBorder(BevelBorder.RAISED, null, null, null, null));
	    ImagePanel.setBounds(680, 454, 143, 127);
		productPanel.add(ImagePanel);
	    ImagePanel.setLayout(null);

	    //image view
	    ImageVIew = new JLabel("");
	    ImageVIew.setBounds(0, 0, 143, 127);
	    ImagePanel.add(ImageVIew);

	    //picture label
	    JLabel PicLabel = new JLabel("Import picture of the Product");
	    PicLabel.setForeground(new Color(0, 0, 0));
	    PicLabel.setBounds(669, 431, 170, 23);
	    productPanel.add(PicLabel);

	    //product label
	    JLabel ProductLabel = new JLabel("PRODUCTS");
	    ProductLabel.setForeground(new Color(0, 0, 0));
	    ProductLabel.setFont(new Font("Arial Black", Font.BOLD, 40));
	    ProductLabel.setBounds(348, 11, 265, 74);
	    productPanel.add(ProductLabel);

	    //sales label
	    JPanel SalesPanel = new JPanel();
	    SalesPanel.setBackground(new Color(204,102,0));
	    displayPanel.add(SalesPanel, "sales");
	    SalesPanel.setLayout(null);

	    //scroll for sales table
	    JScrollPane SalesScrollPane = new JScrollPane();
	    SalesScrollPane.setBounds(10, 68, 934, 412);
	    SalesPanel.add(SalesScrollPane);

	    //sales table
	    SalesTable = new JTable();
	    SalesTable.setSelectionForeground(new Color(255, 255, 255));
	    SalesTable.setSelectionBackground(new Color(64, 0, 0));
	    SalesTable.getTableHeader().setBackground(new Color(210, 105, 30));
		SalesTable.getTableHeader().setForeground(new Color(74, 4, 4));
	    SalesTable.setModel(new DefaultTableModel(
	    	new Object[][] {
	    		{null, null, null, null, null, null},
	    	},
	    	new String[] {
	    		"no", "Name", "Size", "Quantity", "Price", "Date"
	    	}
	    ));
	    //table cells size
	    SalesTable.getColumnModel().getColumn(0).setPreferredWidth(25);
	    SalesTable.getColumnModel().getColumn(0).setMaxWidth(25);
	    SalesTable.getColumnModel().getColumn(1).setPreferredWidth(300);
	    SalesTable.getColumnModel().getColumn(1).setMinWidth(300);
	    SalesTable.getColumnModel().getColumn(2).setPreferredWidth(35);
	    SalesTable.getColumnModel().getColumn(2).setMinWidth(35);
	    SalesTable.getColumnModel().getColumn(3).setPreferredWidth(55);
	    SalesTable.getColumnModel().getColumn(3).setMaxWidth(55);
	    SalesTable.getColumnModel().getColumn(4).setPreferredWidth(70);
	    SalesTable.getColumnModel().getColumn(4).setMaxWidth(70);
	    SalesScrollPane.setViewportView(SalesTable);

	    //custom color for sales table
	    CustomColorTable STable = new CustomColorTable();
	    for (int i = 0; i < SalesTable.getColumnCount(); i++) {
	    	SalesTable.getColumnModel().getColumn(i).setCellRenderer(STable);
	    }

	    //total sales label
	    TotalSalesLabel = new JLabel("TOTAL SALES: ");
	    TotalSalesLabel.setForeground(new Color(0, 0, 0));
	    TotalSalesLabel.setFont(new Font("Arial Black", Font.BOLD, 30));
	    TotalSalesLabel.setBounds(21, 543, 553, 47);
	    SalesPanel.add(TotalSalesLabel);

	    //sales label
	    JLabel SalesLabel = new JLabel("SALES ");
	    SalesLabel.setForeground(new Color(0, 0, 0));
	    SalesLabel.setFont(new Font("Arial Black", Font.BOLD, 30));
	    SalesLabel.setBounds(420, 11, 124, 46);
	    SalesPanel.add(SalesLabel);

	    //call for read the data in the sales file then display it in the table
	    SalesDataFromFile();

	    //product button
	    JButton ProductBtn = new JButton("View Product");
	    //sales button
	  	JButton SalesBtn = new JButton("View Sales");
	   
	    ProductBtn.setForeground(new Color(0, 0, 0));
	    ProductBtn.setBackground(Color.WHITE);
	    ProductBtn.setFont(new Font("Arial Black", Font.BOLD, 12));
	    ProductBtn.setFocusable(false);
		ProductBtn.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				SalesBtn.setBackground(new Color(204, 153, 0));
				ProductBtn.setBackground(Color.WHITE);
				productPanel.setVisible(true);
				SalesPanel.setVisible(false);
			}
		});
		ProductBtn.setBounds(10, 494, 142, 37);
		menupanel.add(ProductBtn);

		
		SalesBtn.setForeground(new Color(0, 0, 0));
		SalesBtn.setBackground(new Color(204, 153, 0));
		SalesBtn.setFocusable(false);
		SalesBtn.setFont(new Font("Arial Black", Font.BOLD, 12));
		SalesBtn.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				ProductBtn.setBackground(new Color(204, 153, 0));
				SalesBtn.setBackground(Color.WHITE);
				productPanel.setVisible(false);
				SalesPanel.setVisible(true);
			}
		});
		SalesBtn.setBounds(10, 542, 142, 37);
		menupanel.add(SalesBtn);

		//logo for admin resizeng
		ImageIcon logo = new ImageIcon(getClass().getResource("/resources/Admin1.png"));
		Image img = logo.getImage();
        Image resizedImage = img.getScaledInstance(142, 134, Image.SCALE_SMOOTH); // Set the desired size (width, height)
        ImageIcon resizedIcon = new ImageIcon(resizedImage);

		JLabel AdminImage = new JLabel(resizedIcon);
		AdminImage.setBounds(10, 358, 142, 125);
		menupanel.add(AdminImage);

		//admin label
		JLabel AdminLabel = new JLabel("Admin");
		AdminLabel.setForeground(new Color(0, 0, 0));
		AdminLabel.setFont(new Font("Arial Black", Font.BOLD, 20));
		AdminLabel.setBounds(43, 457, 77, 37);
		menupanel.add(AdminLabel);


		ImageIcon logo1 = new ImageIcon(getClass().getResource("/resources/logo.png"));
		Image img1 = logo1.getImage();
        Image resizedImage1 = img1.getScaledInstance(200, 200, Image.SCALE_SMOOTH); // Set the desired size (width, height)
        ImageIcon resizedIcon1 = new ImageIcon(resizedImage1);

		JLabel lblNewLabel = new JLabel(resizedIcon1);
		lblNewLabel.setBounds(10, 11, 142, 144);
		menupanel.add(lblNewLabel);

		//call for updfating
		loadDataFromFile();
		SalesDataFromFile();
		calculateTotalSales();
	}

	//reading product
	 private void loadDataFromFile() {
		 DefaultTableModel model = (DefaultTableModel) ProductTable.getModel();
		    model.setRowCount(0);  // Clear existing data

		    try (BufferedReader br = new BufferedReader(new FileReader("food.txt"))) {
		        String line;
		        int no = 1;
		        while ((line = br.readLine()) != null) {
		            String[] data = line.split(",");
	              if (data.length == 6) {
		                model.addRow(new Object[] { no++, data[0], data[1], data[2], data[3], data[4], data[5]});
		            }
		        }
		    } catch (Exception e) {
		        e.printStackTrace();
		    }
	    }

	 ///reading sales
	 private void SalesDataFromFile() {
		 DefaultTableModel model = (DefaultTableModel) SalesTable.getModel();
		    model.setRowCount(0);  // Clear existing data

		    try (BufferedReader br = new BufferedReader(new FileReader("sold.txt"))) {
		        String line;
		        int no = 1;
		        while ((line = br.readLine()) != null) {
		            String[] data = line.split(",");
	              if (data.length == 5) {
		                model.addRow(new Object[] { no++, data[0], data[1], data[2], data[3], data[4]});
		            }
		        }
		    } catch (Exception e) {
		        e.printStackTrace();
		    }
	    }

	 //calculate price in the sales file
	 private void calculateTotalSales() {
		    double totalSales = 0.0;

		    try (BufferedReader br = new BufferedReader(new FileReader("sold.txt"))) {
		        String line;
		        while ((line = br.readLine()) != null) {
		            String[] data = line.split(",");
		            if (data.length == 5) {
		                double price = Double.parseDouble(data[3]);
		                totalSales += price;
		            }
		        }
		    } catch (IOException e) {
		        e.printStackTrace();
		    }

		    TotalSalesLabel.setText("Total Sales: " + totalSales);
		}

	 //update the quantity for our product
	 private void updateQuantity(String productName, int quantity) {
		    try {
		        File file = new File("food.txt");
		        File tempFile = new File("temp.txt");
		        BufferedReader reader = new BufferedReader(new FileReader(file));
		        BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile));

		        String line;
		        while ((line = reader.readLine()) != null) {
		            String[] data = line.split(",");
		            if (data.length >= 4 && data[0].equals(productName)) {
		                int currentQuantity = Integer.parseInt(data[3]);
		                int updatedQuantity = currentQuantity + quantity;
		                data[3] = String.valueOf(updatedQuantity);
		                line = String.join(",", data);
		            }
		            writer.write(line + System.getProperty("line.separator"));
		        }

		        reader.close();
		        writer.close();
		        boolean successful = tempFile.renameTo(file);
		        if (!successful) {
		            throw new IOException("Could not rename temp file to original file");
		        }
		    } catch (IOException e) {
		        e.printStackTrace();
		    }
	 }
}

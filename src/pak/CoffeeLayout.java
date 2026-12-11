package pak;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import javax.imageio.ImageIO;
import javax.swing.*;
import javax.swing.border.BevelBorder;
import javax.swing.table.DefaultTableModel;

public class CoffeeLayout extends JPanel {

	private JTable table;
    private DefaultTableModel tableModel;
    private OrderMenu orderMen;

	public CoffeeLayout(JTable table, DefaultTableModel model, OrderMenu orderMen) {
		setForeground(new Color(204, 153, 0));
		this.table = table;
	    this.tableModel = model;
	    this.orderMen = orderMen;

        setLayout(new GridLayout(3, 2, 10, 10));
        setBackground(new Color(204, 153, 0));

        try (BufferedReader br = new BufferedReader(new FileReader("food.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] components = line.split(",");
                if (components.length >= 5) {
                	
                    String name = components[0];
                    String regularPrice = components[1];
                    String largePrice = components[2];
                    String imagePath = components[5];
           
                    // Log the image path for debugging
                    System.out.println("Processing image: " + imagePath);

                    //panel for our item
                    JPanel itemPanel = new JPanel();
                    itemPanel.setLayout(new BorderLayout());
                    itemPanel.setBackground(new Color(204, 102, 0));

                    //display for image
                    JLabel imagelabel = new JLabel();
                    imagelabel.setHorizontalAlignment(SwingConstants.CENTER);
                    imagelabel.setPreferredSize(new Dimension(121, 140));
                    Image image = scaleImage(imagePath, 165, 140);

                    //checking if theres an image
                    if (image != null) {
                        ImageIcon imageIcon = new ImageIcon(image);
                        imagelabel.setIcon(imageIcon);
                    } else {
                        imagelabel.setText("Image not found");
                        imagelabel.setHorizontalAlignment(SwingConstants.CENTER);
                        imagelabel.setPreferredSize(new Dimension(121, 140));
                    }
                    itemPanel.add(imagelabel, BorderLayout.CENTER);

                    //panel for product info
                    JPanel infoPanel = new JPanel(new GridLayout(2, 1));
                    infoPanel.setBackground(new Color(204, 102, 0));

                    //name for our product
                    JLabel nameLabel = new JLabel(name);
                    nameLabel.setHorizontalAlignment(SwingConstants.CENTER);
                    nameLabel.setForeground(Color.BLACK);
                    nameLabel.setFont(new Font("Arial Black", Font.PLAIN, 13));
                    infoPanel.add(nameLabel);

                    //panel for our product price
                    JPanel pricePanel = new JPanel(new GridLayout(1, 2));
                    pricePanel.setBackground(new Color(204, 102, 0));

                    //regular price for our product
                    JLabel regularPriceLabel = new JLabel("Regular: " + regularPrice);
                    regularPriceLabel.setHorizontalAlignment(SwingConstants.CENTER);
                    regularPriceLabel.setForeground(Color.BLACK);
                    regularPriceLabel.setFont(new Font("Arial Black", Font.PLAIN, 13));
                    pricePanel.add(regularPriceLabel);

                    //large price for our product
                    JLabel largePriceLabel = new JLabel("Large: " + largePrice);
                    largePriceLabel.setHorizontalAlignment(SwingConstants.CENTER);
                    largePriceLabel.setForeground(Color.BLACK);
                    largePriceLabel.setFont(new Font("Arial Black", Font.PLAIN, 13));
                    pricePanel.add(largePriceLabel);

                    infoPanel.add(pricePanel);
                    itemPanel.add(infoPanel, BorderLayout.NORTH);
                    
                    //add button
                    JButton addButton = new JButton("ADD");
                    addButton.setHorizontalAlignment(SwingConstants.CENTER);
                    addButton.setFont(new Font("Arial Black", Font.BOLD, 15));
                    addButton.setForeground(Color.white);
                    addButton.setBackground(new Color(102, 51, 0));
                    addButton.setFocusable(false);
                    addButton.addActionListener(new ActionListener() {
                        @Override
						public void actionPerformed(ActionEvent e) {

                        	 String selectedName = nameLabel.getText();
                        	 String selectedRegularPrice = regularPriceLabel.getText().split(": ")[1];
                             String selectedLargePrice = largePriceLabel.getText().split(": ")[1];

                             JRadioButton RegularButton = new JRadioButton("Regular");
                             JRadioButton LargeButton = new JRadioButton("Large");
                             ButtonGroup buttonGroup = new ButtonGroup();
                             buttonGroup.add(RegularButton);
                             buttonGroup.add(LargeButton);

                             //spinner for quantity
                             SpinnerNumberModel spinnerModel = new SpinnerNumberModel(1, 1, Integer.MAX_VALUE, 1);
                             JSpinner spinner = new JSpinner(new SpinnerNumberModel(1, 1, 40, 1));

                             // Create a JPanel to hold the spinner
                             JPanel spinnerPanel = new JPanel();
                             JLabel img = new JLabel();
                             
                             JPanel imgPanel = new JPanel();
                             imgPanel.setLayout(new BorderLayout(0, 0));
                             imgPanel.setBorder(new BevelBorder(BevelBorder.RAISED, null, null, null, null));
                             imgPanel.setPreferredSize(new Dimension(70, 70));

                             //image display for purchase
                             Image imagedis = scaleImage(imagePath, 70, 70);
                             if (imagedis != null) {
                                 ImageIcon ImageIconDisplay = new ImageIcon(imagedis);
                                 img.setIcon(ImageIconDisplay);
                             } else {
                            	 img.setText("Image not found");
                            	 img.setHorizontalAlignment(SwingConstants.CENTER);
                                 img.setPreferredSize(new Dimension(70, 70));
                                 img.setFont(new Font("Arial", Font.PLAIN, 8));
                             }

                             //add to the designated panel
                             imgPanel.add(img, BorderLayout.CENTER);
                             spinnerPanel.add(imgPanel);
                             spinnerPanel.add(new JLabel("Quantity:"));
                             spinnerPanel.add(spinner);
                             spinnerPanel.add(RegularButton);
                             spinnerPanel.add(LargeButton);

                             //check if product is available or not
                             boolean stockAvailable = checkStockAvailability(selectedName);
                             if (stockAvailable) {
                            	 //if available
                            	    int result = JOptionPane.showConfirmDialog(null, spinnerPanel, "Select Quantity", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
                            	    if (result == JOptionPane.OK_OPTION) {
                            	        int quantity = (int) spinner.getValue();

                            	        //set to size to oly display L or R
                            	        String selectedSize = "";
                            	        String selectedPrice = "";
                            	        if (LargeButton.isSelected()) {
                            	            selectedSize = "L";
                            	            selectedPrice = selectedLargePrice;
                            	        } else if (RegularButton.isSelected()) {
                            	            selectedSize = "R";
                            	            selectedPrice = selectedRegularPrice;
                            	        }

                            	        //calculate price
                            	        double pricePerUnit = Double.parseDouble(selectedPrice);
                            	        double totalP = pricePerUnit * quantity;

                            	        //count for displaying in the table
                            	        int rowCount = tableModel.getRowCount();
                            	        int nextNo = rowCount + 1;

                            	        //passing for displayinh
                            	        Object[] rowData = {nextNo, selectedName, selectedSize, quantity, totalP};
                            	        tableModel.addRow(rowData);

                            	        //update
                            	        orderMen.updateTotal();
                            	    }
                            	} else {
                            	    // Stock is not available, display message
                            	    JOptionPane.showMessageDialog(null, "No stocks available for " + selectedName);
                            	    addButton.setText("SOLD OUT");
                            	}
                        }
                    });
                    itemPanel.add(addButton, BorderLayout.SOUTH);

                    add(itemPanel);
                 //if
                } else {
                    System.err.println("Invalid line format: " + line);
                }
                //
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
	}

	//check method for available or not
	private boolean checkStockAvailability(String productName) {
	    try (BufferedReader br = new BufferedReader(new FileReader("food.txt"))) {
	        String line;
	        while ((line = br.readLine()) != null) {
	            String[] components = line.split(",");
	            if (components.length >= 5) {
	                String name = components[0].trim();
	                int quantity = Integer.parseInt(components[3].trim());
	                if (name.equals(productName) && quantity > 0) {
	                    return true; // Stock is available
	                }
	            }
	        }
	    } catch (IOException e) {
	        e.printStackTrace();
	    }
	    return false; // Stock is not available
	}

	//resize image
	private Image scaleImage(String imagePath, int width, int height) {
        try {
            BufferedImage img = ImageIO.read(new File(imagePath));
            if (img != null) {
                return img.getScaledInstance(width, height, Image.SCALE_SMOOTH);
            } else {
                System.err.println("Image not found: " + imagePath);
                return null;
            }
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

     //pass method to add the item in the table
	 private void addItemToTable(Object[] rowData) {
	        tableModel.addRow(rowData); // Add the item to the table
	        orderMen.updateTotal(); // Notify OrderMen to update total
	    }
}

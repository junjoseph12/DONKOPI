package pak;

import java.awt.Color;
import java.awt.Component;

import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;

class CustomColorTable extends DefaultTableCellRenderer {
	public CustomColorTable() {
	}
    @Override
    public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
        Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);

        // Check the value in the "no" column (index 0)
        if (table.getValueAt(row, 0) != null) {
            int no = Integer.parseInt(table.getValueAt(row, 0).toString());
            // Set the background color based on the "no" column value
            if (no % 2 == 0) { // For example, color even numbered rows differently
                c.setBackground(new Color(255, 228, 196)); // Bisque
            } else {
                c.setBackground(new Color(210, 105, 30)); // Chocolate
            }
        } else {
            c.setBackground(new Color(210, 105, 30)); // Default background color
        }

        // Preserve selection and focus coloring
        if (isSelected) {
            c.setBackground(table.getSelectionBackground());
        }
        if (hasFocus) {
            c.setBackground(table.getSelectionBackground());
        }

        return c;
    }
}


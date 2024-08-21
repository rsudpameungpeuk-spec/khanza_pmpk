/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package fungsi;

import java.awt.Color;
import java.awt.Component;
import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 *
 * @author Owner
 */
public class WarnaTableKalibrasi extends DefaultTableCellRenderer {



    public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
        Component component = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
        String tanggalString = table.getValueAt(0, 11).toString();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        LocalDate tanggalDariTabel = LocalDate.parse(tanggalString, formatter);
        
        LocalDate hariIni = LocalDate.now();

        if(table.getValueAt(row,12).toString().equals("Belum Kadaluarsa")){
                component.setBackground(Color.GREEN);
                component.setForeground(Color.BLUE);
            }else if(table.getValueAt(row,12).toString().equals("Belum di Kalibrasi")){
                component.setBackground(Color.YELLOW);
                component.setForeground(Color.BLUE);
            }else if(table.getValueAt(row,12).toString().equals("Kadaluarsa")){
                component.setBackground(Color.RED);
                component.setForeground(Color.WHITE);
            }

        return component;
    }

}

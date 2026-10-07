package events;

import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.io.*;
import java.awt.*;


import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

import util.miCaja;
//C:\Users\mario\OneDrive\Escritorio\workspace\AccesoDatos\ProyFacturas\Acceso-a-Datos-facturas\files\factu_def.txt
public class export implements ActionListener {
	
	private miCaja ventana;
	
	public export (miCaja ventana) {
		this.ventana = ventana;
	}


	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		String path ="";
		
		JTextField txtPath = new JTextField(path);
		
		JPanel panelPath = new JPanel(new GridLayout(1,2));
		panelPath.add(new JLabel("Ruta donde guardar datos: "));
		panelPath.add(txtPath);
		
        int resultado = JOptionPane.showConfirmDialog(ventana, panelPath, 
                "Expportando facturas ", JOptionPane.OK_CANCEL_OPTION);
        
        if (resultado == JOptionPane.OK_OPTION) {
        	
        	path = txtPath.getText();
        	
        	if (path == null || path.trim().isEmpty()) {
    			return;
    		}
        	
        	
        	ArrayList<String> facturasDef = new ArrayList<>(ventana.facturas);
        	
        	try {
        		
        		FileWriter fw = new FileWriter(path);
        		BufferedWriter bw = new BufferedWriter(fw);       		
        		
        		for(String linea : facturasDef) {
        			if(linea.trim().isEmpty() || linea.length() < 49) {
        				continue;
        			}
        			
        			bw.write(linea);
        			bw.newLine();
        		}
        		
        		bw.close();
        		
        		JOptionPane.showMessageDialog(ventana, "¡Archivo exportado con éxito en la ruta indicada!");
        	} catch (StringIndexOutOfBoundsException exc) {
        		JOptionPane.showMessageDialog(ventana, "Archivo dañado, no se pueden rescribir las fcaturas.");
        	} catch (IOException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
        }
	}

}

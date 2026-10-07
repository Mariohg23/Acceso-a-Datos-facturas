package events;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;
import java.awt.*;
import util.miCaja;
import java.io.*;


public class cargar implements ActionListener {
	
	private miCaja ventana;
	
	public cargar(miCaja ventana) {
		this.ventana = ventana;
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub

		
			String path = ventana.fichero.getText();
			
			if (!path.isEmpty()) {
				JOptionPane.showMessageDialog(ventana, "Archivo encontrado, cargando...");
				
				try {
		            FileReader fr = new FileReader(path);
		            
		            BufferedReader br = new BufferedReader(fr);
		            //C:\Users\mario\OneDrive\Escritorio\workspace\AccesoDatos\ProyFacturas\Acceso-a-Datos-facturas\files\facturas_originales.txt
		            // C:\Users\alumnofp\workspace\accesoDatos\ejercicioFacturas\files\facturas_originales.txt
		            String linea;
		            		            
		            while ((linea = br.readLine()) != null) {
		            	
		            	try {
		            		
		            		ventana.facturas.add(linea);

		            	} catch (StringIndexOutOfBoundsException exc) {
		            		JOptionPane.showMessageDialog(ventana, "Archivo dañado, no se pueden leer las fcaturas.");
		            	}
		                
		            }
		            
		            ventana.actualizarPantalla();
		            
		            br.close();
		            
		            ventana.add.setEnabled(true);
		            System.out.println("Añadiendo botones");
		            ventana.modify.setEnabled(true);
		            ventana.upload.setEnabled(true);
		            System.out.println(linea);
		            
		        } catch (IOException ex) {
		            System.out.println("Error al intentar leer el archivo: " + ex.getMessage());
		        }
				
				return;
			} else {
				JOptionPane.showMessageDialog(ventana, "Archivo encontrado, cargando...");
				return;
			}
			

			
			
	}

}

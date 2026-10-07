package events;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;
import java.awt.*;
import util.miCaja;
import java.io.*;


public class modify implements ActionListener {
	
	private miCaja ventana;
	
	public modify(miCaja ventana) {
		this.ventana = ventana;
	}
	
	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
			
		String idBuscado = JOptionPane.showInputDialog(ventana, "Introduce Id de factura(5 caracteres");
		
		if (idBuscado == null || idBuscado.trim().isEmpty()) {
			return;
		}
		
		int indiceEncontrado = -1;
		String lineaOriginal = "";
		
		for (int i = 0; i < ventana.facturas.size(); i++) {
			if (ventana.facturas.get(i).startsWith(idBuscado)) {
				indiceEncontrado = i;
				lineaOriginal = ventana.facturas.get(i);
				break;
			}
		}
		if (indiceEncontrado == -1) {
			JOptionPane.showMessageDialog(ventana, "No se encontró ningun id");
			return;
		}
		
		String id = lineaOriginal.substring(0, 5);
        String cif = lineaOriginal.substring(5, 14);
        String nombre = lineaOriginal.substring(14, 34).trim();
        String importe = lineaOriginal.substring(34, 41);
        String fecha = lineaOriginal.substring(41, 49);
        
        JTextField txtNombre = new JTextField(nombre);
        JTextField txtCif = new JTextField(cif);
        JTextField txtImporte = new JTextField(importe);
        JTextField txtFecha = new JTextField(fecha);      
        
        JPanel panelFormulario = new JPanel(new GridLayout(4, 2));
        panelFormulario.add(new JLabel("Nombre Cliente (Max 20):"));
        panelFormulario.add(txtNombre);
        panelFormulario.add(new JLabel("CIF/DNI (Max 9):"));
        panelFormulario.add(txtCif);
        panelFormulario.add(new JLabel("Importe (Max 7):"));
        panelFormulario.add(txtImporte);
        panelFormulario.add(new JLabel("Fecha (Max 8):"));
        panelFormulario.add(txtFecha);
        
        int resultado = JOptionPane.showConfirmDialog(ventana, panelFormulario, 
                "Modificando Factura " + id, JOptionPane.OK_CANCEL_OPTION);
		
        if (resultado == JOptionPane.OK_OPTION) {
            
            String nuevoNombre = String.format("%-20s", txtNombre.getText());
            
            String nuevaLinea = id + txtCif.getText() + nuevoNombre + txtImporte.getText() + txtFecha.getText();
            
            ventana.facturas.set(indiceEncontrado, nuevaLinea);
            
            JOptionPane.showMessageDialog(ventana, "Factura modificada correctamente en memoria.");
            
            ventana.actualizarPantalla();
        }
	}

}

package events;

import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

import util.miCaja;

public class addFile implements ActionListener {
	
	private miCaja ventana;
	
	public addFile (miCaja ventana) {
		this.ventana = ventana;
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		
		String id="";
		
		if (ventana.facturas.isEmpty()) {
			id ="11111";
		} else {
			String lastLine = ventana.facturas.get(ventana.facturas.size() - 1);
			
			try {
				String lastId = lastLine.substring(0, 5);
				
				int lastIdNumber = Integer.parseInt(lastId);
				lastIdNumber = lastIdNumber + 1;
				
				id = String.format("%05d", lastIdNumber);
			} catch (NumberFormatException ex) {
				JOptionPane.showMessageDialog(ventana, "Error al autogenerar el ID. El último ID no es un número válido.");
		        return;				
			}
		}
		
        String cif="";
        String nombre=""; 
        String importe="";
        String fecha="";
        JTextField txtNombre = new JTextField(nombre);
        JTextField txtCif = new JTextField(cif);
        JTextField txtImporte = new JTextField(importe);
        JTextField txtFecha = new JTextField(fecha);      
        
        JPanel panelFormulario = new JPanel(new GridLayout(6, 2));
        panelFormulario.add(new JLabel("ID: " + id + "   "));
        panelFormulario.add(new JLabel("   "));
        panelFormulario.add(new JLabel("Nombre Cliente (Max 20):"));
        panelFormulario.add(txtNombre);
        panelFormulario.add(new JLabel("CIF/DNI (Max 9):"));
        panelFormulario.add(txtCif);
        panelFormulario.add(new JLabel("Importe (Max 7):"));
        panelFormulario.add(txtImporte);
        panelFormulario.add(new JLabel("Fecha (Max 8):"));
        panelFormulario.add(txtFecha);
        
        int resultado = JOptionPane.showConfirmDialog(ventana, panelFormulario, 
                "Añadiendo Factura " + id, JOptionPane.OK_CANCEL_OPTION);
        if (resultado == JOptionPane.OK_OPTION) {
            
            nombre = String.format("%-20s", txtNombre.getText());
            cif = String.format("%-9d", txtCif.getText());
            importe = String.format("%-7d", txtImporte.getText());
            fecha = String.format("%-8s", txtFecha.getText());
            
            String nuevaLinea = id + cif + nombre + importe + fecha;
            
            ventana.facturas.add(nuevaLinea);
            
            JOptionPane.showMessageDialog(ventana, "Factura modificada correctamente en memoria.");
            
            ventana.actualizarPantalla();
        }
        
	}

}

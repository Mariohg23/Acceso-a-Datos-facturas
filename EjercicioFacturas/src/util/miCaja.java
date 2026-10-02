package util;

import javax.swing.*;

import events.cargar;

import java.awt.*;

public class miCaja extends JFrame {
	
	public JLabel h1;
	public JButton download;
	public JButton add;
	public JButton modify;
	public JButton upload;
	public JPanel panel;
	public JTextField fichero;
	public JLabel textFichero;
	public JTextField resume;
	public JTextArea areaText;
	
	public miCaja() {
		super();
		
		this.setTitle("Gestion Facturas");
		this.setLayout(null);
		
		h1 = new JLabel("Bienvenido al programa de gestión de facturas");
		this.add(h1);
		h1.setBounds(250, 20, 200, 20);
		
		download = new JButton("Cargar archivos");
		this.add(download);
		download.setBounds(510, 75, 100, 50);
		download.addActionListener(new cargar(this));
		
		fichero = new JTextField("Cargar archivos");
		this.add(fichero);
		fichero.setBounds(210, 75, 300, 50);
		
		textFichero = new JLabel("Introduce ruta al archivo TXT");
		this.add(textFichero);
		textFichero.setBounds(10, 75, 200, 50);
		
		panel = new JPanel(new FlowLayout());
		panel.setBounds(50, 650, 800, 100);
		this.add(panel);
		
		areaText = new JTextArea();
		areaText.setEditable(false);
		
		JScrollPane scroll = new JScrollPane(areaText);
		scroll.setBounds(50, 200, 800, 400);
		this.add(scroll);
		
		add = new JButton("Añadir facturas");
		add.setEnabled(false);
		panel.add(add);
		add.setBounds(50, 750, 100, 50);
		
		modify = new JButton("Modificar facturas");
		modify.setEnabled(false);
		panel.add(modify);
		modify.setBounds(150, 750, 100, 50);
		
		upload = new JButton("Exportar archivos");
		upload.setEnabled(false);
		panel.add(upload);
		upload.setBounds(300, 750, 100, 50);
		
	}
}

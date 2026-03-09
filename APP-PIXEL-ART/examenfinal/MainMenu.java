package P4;


import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.Border;
import javax.swing.border.LineBorder;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;


public class MainMenu extends JFrame implements ActionListener , MouseListener , ChangeListener  {
	JButton loadButton,newButton,exitButton;
	JPanel contentPanel;
	JLabel c,back,w;
	Border border;
	
	int width, height;
	
	public MainMenu() {
		width = 1420;
		height = 720;
		
		setTitle("Main Menu");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // al cerrar la ventana se detiene el programa
		setSize(width,height);							// tamaño de la ventana
		setLocationRelativeTo(null);					// centra la ventana
		//setLayout(null);								// elimina plantillas
		setResizable(false);							// no permite modificar el tamaño de la ventana
		setVisible(true);								// muestra la ventana
		createFrame();

		
	}
	
	private void createFrame() {
		w = new JLabel("PIXEL ART");
		contentPanel = new JPanel();
		exitButton = new JButton("Exit");
		loadButton = new JButton("Load");
		newButton = new JButton("Create New");
		border = new LineBorder(Color.BLACK,2);
		c = new JLabel("POO");
		contentPanel.setLayout(null);			// se asigna un laout nulo
		contentPanel.setBackground(Color.gray);
		contentPanel.setBounds(0,0,width,height);//*/
		
		w.setBounds(430, 0, 600, 180);
		w.setHorizontalAlignment(SwingConstants.CENTER);
		w.setForeground(Color.black);
		w.setFont(new Font("Times New Roman",Font.PLAIN,60));
		
		c.setOpaque(true);
		c.setBounds(0, 650, 500, 50);
		c.setHorizontalAlignment(SwingConstants.CENTER);
		c.setForeground(Color.black);
		c.setFont(new Font("Times New Roman",Font.PLAIN,20));
		c.setBackground(Color.GRAY);
		
		
		exitButton.setBounds(450,250,300,100);
		exitButton.setFont(new Font("Times New Roman",Font.BOLD,30));
		exitButton.addActionListener(this);
		
		loadButton.setBounds(760,250,300,100);
		loadButton.setFont(new Font("Times New Roman",Font.BOLD,30));
		loadButton.addActionListener(this);
		
		newButton.setBounds(590,400,300,100);
		newButton.setFont(new Font("Times New Roman",Font.BOLD,30));
		newButton.addActionListener(this);
		
		contentPanel.add(w);
		contentPanel.add(c);
		contentPanel.add(exitButton);
		contentPanel.add(newButton);
		contentPanel.add(loadButton);
		add(c);
		add(contentPanel);
		
	}
	
	
	@Override
	public void stateChanged(ChangeEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void mouseClicked(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void mousePressed(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void mouseReleased(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void mouseEntered(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void mouseExited(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void actionPerformed(ActionEvent event) {
		JButton temp = (JButton) event.getSource();
		String name = temp.getText();
		
		switch(name) {
		case "Create New":
				dispose();
				AppWindow pixel = new AppWindow(1420,1000);
				break;
		case "Exit":
			dispose();
			System.exit(0);
			break;
		
		case "Load":
			// Lógica para cargar la imagen desde un archivo usando JFileChooser
		    JFileChooser fileChooser = new JFileChooser();
		    int returnValue = fileChooser.showOpenDialog(null);
		    
		    if (returnValue == JFileChooser.APPROVE_OPTION) {
		        File selectedFile = fileChooser.getSelectedFile();
		        try {
		            // Lee la imagen desde el archivo seleccionado
		            BufferedImage loadedImage = ImageIO.read(selectedFile);

		            // Crea una nueva instancia de AppWindow con la imagen cargada
		            dispose(); // Cierra el MainMenu actual
		            AppWindow newAppWindow = new AppWindow(1420, 1000);
		            newAppWindow.canvas.setImage(loadedImage); // Suponiendo que tienes un método en AppWindow para cargar la imagen en el canvas
		            newAppWindow.canvas.updateImage(loadedImage);
		        } catch (IOException e) {
		            e.printStackTrace();
		            // Manejo de errores al cargar la imagen
		        }
		    }
		    break;
			
		}
		
	}

}

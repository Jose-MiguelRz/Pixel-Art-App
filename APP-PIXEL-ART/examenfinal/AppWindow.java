package P4;


import javax.swing.JPanel;
import javax.swing.JSlider;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.Border;
import javax.swing.border.LineBorder;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import java.awt.Color;
import java.awt.Dialog;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;
import javax.imageio.ImageIO;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class AppWindow extends JFrame implements ActionListener , MouseListener , ChangeListener,MouseMotionListener {
	Color col,actualc,modified;
	JButton saveButton,black,blue,cyan,dGray,gray,green,lGray,rPurple,orange,pink,red,white,yellow,custom;
	JButton purple,brown,lavanda,lGreen;
	Color purp,bro,lav,lG;
	JButton eraser,mainM,tools,closeT,PNG,JPG,fastSave,darkMode,lightMode;
	JTextField inputName;
	JPanel contentPane;
	Canvas canvas;
	JLabel lbl,rLbl,bLbl,gLbl,actual,welcome,menu,instruction;
	JSlider sliderR,sliderB,sliderG;
	Border labelBorder;
	static Graphics g;	
	static BufferedImage img;
	boolean flag,eraserM,isDrawing,dMode,lMode;
	int R,G,B;
	int width, height, x, y;
	private boolean miniMPresent;
	private int lastX,lastY;
	private Graphics gfx;
	
	public AppWindow(int width, int height) {
	
		this.width = width;
		this.height = height;				
		
		
		
		components();		
		setTitle("Pixel Art");		
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // al cerrar la ventana se detiene el programa
		setSize(width,height);							// tamaño de la ventana
		setLocationRelativeTo(null);					// centra la ventana
		setLayout(null);								// elimina plantillas
		setResizable(false);							// no permite modificar el tamaño de la ventana
		setVisible(true);								// muestra la ventana	
	}
	public void clearCanvas() {
	    canvas.getGraphic().setColor(canvas.getBackground());
	    canvas.getGraphic().fillRect(0, 0, canvas.getWidth(), canvas.getHeight());
	    canvas.repaint();
	}

			
	private void components()
	{
		darkMode	= new JButton("Dark Mode");
		lightMode	= new JButton("Light Mode");
		lG			= new Color(117,250,141);
		lGreen		= new JButton("LG");
		lav 		= new Color(234,63,247);
		lavanda 	= new JButton("Lavander");
		bro 		= new Color(120,67,21);
		brown 		= new JButton("Brown");
		purp 		= new Color(63,72,204);
		purple 		= new JButton("Purple");
		fastSave 	= new JButton("Fast Save");
		closeT 		= new JButton("Close ToolBox");
		menu 		= new JLabel("Options");
		welcome		= new JLabel("Escoge un color y empieza a pintar :)");
		eraser 		= new JButton("Eraser");
		actual 		= new JLabel("Actual Color");
		custom 		= new JButton("");
		black 		= new JButton("Black");
		blue 		= new JButton("Blue");
		cyan		= new JButton("Cyan");
		dGray 		= new JButton("Dgray");
		gray 		= new JButton("Gray");
		green 		= new JButton("Green");
		lGray 		= new JButton("Lgray");
		rPurple 	= new JButton("Rpurple");
		orange 		= new JButton("Orange");
		pink 		= new JButton("Pink");
		red 		= new JButton("Red");
		white		= new JButton("White");
		yellow		= new JButton("Yellow");
		custom		= new JButton("Custom");
		contentPane = new JPanel(); 			// se declara un panel
		saveButton 	= new JButton("Save");		// se declara un boton
		tools		= new JButton("Save / Main menu");
		mainM		= new JButton("Main Menu");
		lbl 		= new JLabel("");			// se declara un 
		rLbl 		= new JLabel("RED");
		bLbl		= new JLabel("BLUE");
		gLbl		= new JLabel("Green");
		canvas 		= new Canvas();				// se declara el canvas a utilizar para el pintado
		sliderR		= new JSlider(0, 255);		// se declara el slider con un valor de 0-255
		sliderB 	= new JSlider(0,255);
		sliderG 	= new JSlider(0,255);
		sliderR.setName("sliderR");
		sliderB.setName("sliderB");
		sliderG.setName("sliderG");
		labelBorder = new LineBorder(Color.BLACK,2);
		contentPane.setLayout(null);			// se asigna un laout nulo
		contentPane.setBackground(Color.gray);
		contentPane.setBounds(0,0,width,height);//*/
		// En el método components() donde añades otros botones
		JButton clearButton = new JButton("borrar lienzo");
		clearButton.addActionListener(new ActionListener() {
		    @Override
		    public void actionPerformed(ActionEvent e) {
		        clearCanvas();
		    }
		});
		clearButton.setBounds(1150, 200, 200, 50);
		contentPane.add(clearButton);

		welcome.setBounds(1100,0,300,150);
		welcome.setHorizontalAlignment(SwingConstants.CENTER);
		welcome.setFont(new Font("Times New Roman",Font.BOLD,20));
		
		actual.setOpaque(true);
		actual.setBounds(55, 300, 200, 100);
		actual.setHorizontalAlignment(SwingConstants.CENTER);
		actual.setBorder(labelBorder);
		actual.setFont(new Font("Serif",Font.PLAIN,20));
		
		lbl.setBounds(65,460, 200,100);
		lbl.setForeground(Color.white);
		lbl.setFont(new Font("Serif", Font.PLAIN, 20));
		lbl.setVisible(true);
		
		fastSave.setBounds(1150,200,200,50);
		fastSave.setBorder(labelBorder);
		fastSave.addActionListener(this);
		
		darkMode.setBounds(1150,150,200,50);
		darkMode.setBorder(labelBorder);
		
		lightMode.setBounds(1150,100,200,50);
		lightMode.setBorder(labelBorder);
		
		eraser.setBounds(95, 420, 100, 40);
		eraser.setBackground(Color.white);
		eraser.addActionListener(this);
		eraser.setFont(new Font("Times New Roman",Font.BOLD,20));
		eraser.setBorder(labelBorder);
		
		rLbl.setOpaque(true);
		rLbl.setBounds(30, 730, 100, 26);
		rLbl.setHorizontalAlignment(SwingConstants.CENTER);
		rLbl.setForeground(Color.black);
		rLbl.setBorder(labelBorder);
		rLbl.setFont(new Font("Times New Roman",Font.PLAIN,20));
		rLbl.setBackground(Color.GRAY);
			
		sliderR.setBounds(0, 760, 150, 40);
		sliderR.setMajorTickSpacing(255);
		sliderR.setMinorTickSpacing(15);
		sliderR.setPaintTicks(true);
		sliderR.setPaintLabels(true);
		sliderR.setBorder(labelBorder);
		sliderR.addChangeListener(this); //AGREGAR SLIDER ROJO
		
		sliderB.setBounds(155, 760,150, 40);
		sliderB.addChangeListener(this); 
		sliderB.setMajorTickSpacing(255);
		sliderB.setMinorTickSpacing(15);
		sliderB.setPaintTicks(true);
		sliderB.setPaintLabels(true);
		sliderB.setBorder(labelBorder);
		sliderB.addChangeListener(this); //AGREGAR SLIDER AZUL
		
		bLbl.setOpaque(true);
		bLbl.setBounds(180, 730, 100, 26);
		bLbl.setHorizontalAlignment(SwingConstants.CENTER);
		bLbl.setForeground(Color.black);
		bLbl.setBorder(labelBorder);
		bLbl.setFont(new Font("Times New Roman",Font.PLAIN,20));
		bLbl.setBackground(Color.GRAY);
		
		sliderG.setBounds(70, 580, 150, 40);
		sliderG.addChangeListener(this); //AGREGAR SLIDER VERDE
		sliderG.setMajorTickSpacing(255);
		sliderG.setMinorTickSpacing(15);
		sliderG.setPaintTicks(true);
		sliderG.setPaintLabels(true);
		sliderG.setBorder(labelBorder);
		sliderG.addChangeListener(this);
		
		gLbl.setOpaque(true);
		gLbl.setBounds(95, 550, 100, 26);
		gLbl.setHorizontalAlignment(SwingConstants.CENTER);
		gLbl.setForeground(Color.black);
		gLbl.setBorder(labelBorder);
		gLbl.setFont(new Font("Times New Roman",Font.PLAIN,20));
		gLbl.setBackground(Color.GRAY);
		
		
		saveButton.addActionListener(this);	//AGREGAR BOTON
		tools.addActionListener(this);
		mainM.addActionListener(this);
		closeT.addActionListener(this);
		darkMode.addActionListener(this);
		lightMode.addActionListener(this);
		
		tools.setBounds(1150,300,200,50);
		tools.setBorder(labelBorder);
		
		
		lGreen.addActionListener(this);
		lavanda.addActionListener(this);
		brown.addActionListener(this);
		purple.addActionListener(this);
		black.addActionListener(this);
		blue.addActionListener(this);
		cyan.addActionListener(this);
		dGray.addActionListener(this);
		gray.addActionListener(this);
		green.addActionListener(this);
		lGray.addActionListener(this);
		orange.addActionListener(this);
		pink.addActionListener(this);
		red.addActionListener(this);
		white.addActionListener(this);
		yellow.addActionListener(this);
		custom.addActionListener(this);
		
		lGreen.setBackground(lG);
		lavanda.setBackground(lav);
		brown.setBackground(bro);
		purple.setBackground(purp);
		black.setBackground(Color.BLACK);
		blue.setBackground(Color.BLUE);
		cyan.setBackground(Color.CYAN);
		dGray.setBackground(Color.DARK_GRAY);
		gray.setBackground(Color.GRAY);
		green.setBackground(Color.GREEN);
		lGray.setBackground(Color.LIGHT_GRAY);
		orange.setBackground(Color.ORANGE);
		pink.setBackground(Color.PINK);
		red.setBackground(Color.RED);
		white.setBackground(Color.WHITE);
		yellow.setBackground(Color.YELLOW);
		
		lGreen.setForeground(lG);
		lavanda.setForeground(lav);
		brown.setForeground(bro);
		purple.setForeground(purp);
		black.setForeground(Color.BLACK);
		blue.setForeground(Color.BLUE);
		cyan.setForeground(Color.CYAN);
		dGray.setForeground(Color.DARK_GRAY);
		gray.setForeground(Color.GRAY);
		green.setForeground(Color.GREEN);
		lGray.setForeground(Color.LIGHT_GRAY);
		orange.setForeground(Color.ORANGE);
		pink.setForeground(Color.PINK);
		red.setForeground(Color.RED);
		white.setForeground(Color.WHITE);
		yellow.setForeground(Color.YELLOW);
		
		lGreen.setBorder(labelBorder);
		lavanda.setBorder(labelBorder);
		brown.setBorder(labelBorder);
		purple.setBorder(labelBorder);
		black.setBorder(labelBorder);
		blue.setBorder(labelBorder);
		cyan.setBorder(labelBorder);
		dGray.setBorder(labelBorder);
		gray.setBorder(labelBorder);
		green.setBorder(labelBorder);
		lGray.setBorder(labelBorder);
		orange.setBorder(labelBorder);
		pink.setBorder(labelBorder);
		red.setBorder(labelBorder);
		white.setBorder(labelBorder);
		yellow.setBorder(labelBorder);
		custom.setBorder(labelBorder);
		
		black.setBounds(40, 100, 50, 50);
		blue.setBounds(90, 100, 50, 50);
		cyan.setBounds(140, 100, 50, 50);
		dGray.setBounds(190, 100, 50, 50);
		gray.setBounds(240, 100, 50, 50);
		green.setBounds(40, 150, 50, 50);
		lGray.setBounds(90, 150, 50, 50);
		orange.setBounds(140, 150, 50, 50);
		pink.setBounds(190, 150, 50, 50);
		red.setBounds(240, 150, 50, 50);
		white.setBounds(40, 200, 50, 50);
		yellow.setBounds(90, 200, 50, 50);
		purple.setBounds(140,200,50,50);
		brown.setBounds(190, 200, 50, 50);
		lavanda.setBounds(240,200,50,50);
		lGreen.setBounds(140,250,50,50);
		custom.setBounds(85,635,110,70);
				
		canvas.setBounds((width/2 )- 400, (height/2) - 500,800,800);//---	
		canvas.addMouseListener(this);
		
		contentPane.add(lightMode);
		contentPane.add(darkMode);
		contentPane.add(lGreen);
		contentPane.add(lavanda);
		contentPane.add(brown);
		contentPane.add(purple);
		//contentPane.add(fastSave);
		contentPane.add(tools);
		contentPane.add(eraser);
		contentPane.add(actual);
		contentPane.add(black);
		contentPane.add(blue);
		contentPane.add(cyan);
		contentPane.add(dGray);
		contentPane.add(gray);
		contentPane.add(green);
		contentPane.add(lGray);
		contentPane.add(orange);
		contentPane.add(pink);
		contentPane.add(red);
		contentPane.add(white);
		contentPane.add(yellow);
		contentPane.add(custom);
		
		contentPane.add(sliderB);
		contentPane.add(bLbl);
		contentPane.add(gLbl);
		contentPane.add(sliderG);
		contentPane.add(rLbl);
		contentPane.add(sliderR);
		contentPane.add(canvas);
		contentPane.add(lbl);
		//contentPane.add(saveButton);
		contentPane.add(welcome);
		add(contentPane);
	}
	
	public void actionPerformed(ActionEvent event) {
		JButton temp = (JButton) event.getSource();
		String name = temp.getText();
		int r=0;
		int b = 0;
		int g = 0;
		Color buttonColor = temp.getBackground();
		String red,blue,green;
		switch(name) {
		case "Save":
	        System.out.println("Saving");

			JDialog saveM = new JDialog(this, "Save Menu", Dialog.ModalityType.APPLICATION_MODAL);
			setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
			saveM.setLayout(new GridLayout(4,1));
			instruction = new JLabel("Insert Name: ");
			inputName = new JTextField(20);
			PNG = new JButton("PNG");
			JPG = new JButton("JPG");
			instruction.setBounds(20, 0, 160, 30);
			PNG.setBounds(20, 40, 160, 30); // Ajustar límites para mainM
	        JPG.setBounds(20, 80, 160, 30); // Ajustar límites para saveButton
	        PNG.addActionListener(this);
	        JPG.addActionListener(this);
	        saveM.add(instruction);
	        saveM.add(inputName);
			saveM.add(PNG);
			saveM.add(JPG);
			saveM.setSize(200,200);
			saveM.setLocation(1150, 300); // Ajustar posición del miniMenu
	        saveM.setVisible(true);
			/*
		try {
				ImageIO.write(canvas.getImage(), "PNG", new File("imagen.png"));
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}	*/
		break;
		
		case "Dark Mode":
			dMode = !dMode;
			canvas.dM = dMode;
			
			canvas.setBackground(Color.BLACK);
			canvas.repaint();
			break;
		
		case "Light Mode":
			lMode = !lMode;
			canvas.lM = lMode;
			canvas.setBackground(Color.WHITE);
			canvas.repaint();
			break;
		
		case "LG":
			r = buttonColor.getRed();
			b = buttonColor.getBlue();
			g = buttonColor.getGreen();
			red = String.valueOf(r);
			blue = String.valueOf(b);
			green = String.valueOf(g);
			setColor(r,g,b);
			actual.setBackground(buttonColor);
			//lbl.setText(red+" "+green+" "+blue);
			flag = true;
			break;
		
		case "Lavander":
			r = buttonColor.getRed();
			b = buttonColor.getBlue();
			g = buttonColor.getGreen();
			red = String.valueOf(r);
			blue = String.valueOf(b);
			green = String.valueOf(g);
			setColor(r,g,b);
			actual.setBackground(buttonColor);
			//lbl.setText(red+" "+green+" "+blue);
			flag = true;
			break;
		
		case "Brown":
			r = buttonColor.getRed();
			b = buttonColor.getBlue();
			g = buttonColor.getGreen();
			red = String.valueOf(r);
			blue = String.valueOf(b);
			green = String.valueOf(g);
			setColor(r,g,b);
			actual.setBackground(buttonColor);
			//lbl.setText(red+" "+green+" "+blue);
			flag = true;
			break;
		
		case "Purple":
			r = buttonColor.getRed();
			b = buttonColor.getBlue();
			g = buttonColor.getGreen();
			red = String.valueOf(r);
			blue = String.valueOf(b);
			green = String.valueOf(g);
			setColor(r,g,b);
			actual.setBackground(buttonColor);
			//lbl.setText(red+" "+green+" "+blue);
			flag = true;
			break;
		
		case "Black":
			r = buttonColor.getRed();
			b = buttonColor.getBlue();
			g = buttonColor.getGreen();
			red = String.valueOf(r);
			blue = String.valueOf(b);
			green = String.valueOf(g);
			setColor(r,g,b);
			actual.setBackground(buttonColor);
			//lbl.setText(red+" "+green+" "+blue);
			flag = true;
			break;
			
		case "Blue":
			r = buttonColor.getRed();
			g = buttonColor.getGreen();
			b = buttonColor.getBlue();
			red = String.valueOf(r);
			blue = String.valueOf(b);
			green = String.valueOf(g);
			setColor(r,g,b);
			actual.setBackground(buttonColor);
			//lbl.setText(red+" "+green+" "+blue);
			flag = true;
			break;
			
		case "Cyan":
			r = buttonColor.getRed();
			b = buttonColor.getBlue();
			g = buttonColor.getGreen();
			red = String.valueOf(r);
			blue = String.valueOf(b);
			green = String.valueOf(g);
			setColor(r,g,b);
			actual.setBackground(buttonColor);
			//lbl.setText(red+" "+green+" "+blue);

			flag = true;
			break;
			
		case "Dgray":
			r = buttonColor.getRed();
			b = buttonColor.getBlue();
			g = buttonColor.getGreen();
			red = String.valueOf(r);
			blue = String.valueOf(b);
			green = String.valueOf(g);
			setColor(r,g,b);
			actual.setBackground(buttonColor);
			//lbl.setText(red+" "+green+" "+blue);

			flag = true;
			break;
			
		case "Gray":
			r = buttonColor.getRed();
			b = buttonColor.getBlue();
			g = buttonColor.getGreen();
			red = String.valueOf(r);
			blue = String.valueOf(b);
			green = String.valueOf(g);
			setColor(r,g,b);
			actual.setBackground(buttonColor);
			//lbl.setText(red+" "+green+" "+blue);

			flag = true;
			break;
			
		case "Green":
			r = buttonColor.getRed();
			b = buttonColor.getBlue();
			g = buttonColor.getGreen();
			red = String.valueOf(r);
			blue = String.valueOf(b);
			green = String.valueOf(g);
			setColor(r,g,b);
			actual.setBackground(buttonColor);
			//lbl.setText(red+" "+green+" "+blue);

			flag = true;
			break;
			
		case "Lgray":
			r = buttonColor.getRed();
			b = buttonColor.getBlue();
			g = buttonColor.getGreen();
			red = String.valueOf(r);
			blue = String.valueOf(b);
			green = String.valueOf(g);
			setColor(r,g,b);
			actual.setBackground(buttonColor);
			//lbl.setText(red+" "+green+" "+blue);

			flag = true;
			break;
		
		case "Orange":
			r = buttonColor.getRed();
			b = buttonColor.getBlue();
			g = buttonColor.getGreen();
			red = String.valueOf(r);
			blue = String.valueOf(b);
			green = String.valueOf(g);
			setColor(r,g,b);
			actual.setBackground(buttonColor);
			//lbl.setText(red+" "+green+" "+blue);

			flag = true;
			break;
			
		case "Pink":
			r = buttonColor.getRed();
			b = buttonColor.getBlue();
			g = buttonColor.getGreen();
			red = String.valueOf(r);
			blue = String.valueOf(b);
			green = String.valueOf(g);
			setColor(r,g,b);
			actual.setBackground(buttonColor);
			//lbl.setText(red+" "+green+" "+blue);

			flag = true;
			break;
			
		case "Red":
			r = buttonColor.getRed();
			b = buttonColor.getBlue();
			g = buttonColor.getGreen();
			red = String.valueOf(r);
			blue = String.valueOf(b);
			green = String.valueOf(g);
			setColor(r,g,b);
			actual.setBackground(buttonColor);
			//lbl.setText(red+" "+green+" "+blue);

			flag = true;
			break;
			
		case "White":
			r = buttonColor.getRed();
			b = buttonColor.getBlue();
			g = buttonColor.getGreen();
			red = String.valueOf(r);
			blue = String.valueOf(b);
			green = String.valueOf(g);
			setColor(r,g,b);
			actual.setBackground(buttonColor);
			//lbl.setText(red+" "+green+" "+blue);

			flag = true;
			break;
		
		case "Yellow":
			r = buttonColor.getRed();
			b = buttonColor.getBlue();
			g = buttonColor.getGreen();
			red = String.valueOf(r);
			blue = String.valueOf(b);
			green = String.valueOf(g);
			setColor(r,g,b);
			actual.setBackground(buttonColor);
			//lbl.setText(red+" "+green+" "+blue);

			flag = true;
			break;
		case "Custom":
			r = buttonColor.getRed();
			b = buttonColor.getBlue();
			g = buttonColor.getGreen();
			red = String.valueOf(r);
			blue = String.valueOf(b);
			green = String.valueOf(g);
			setColor(r,g,b);
			actual.setBackground(buttonColor);
			//lbl.setText(red+" "+green+" "+blue);
			flag = true;
			break;
		
		case "Eraser":
			eraserM = !eraserM;
			canvas.eraserM = eraserM;
			if(eraserM) {
				eraser.setBackground(Color.GREEN);
			}else {
				eraser.setBackground(Color.white);
			}
			flag = true;
			break;
		
		case "Save / Main menu":
			if(!miniMPresent) {
				JPanel miniMenu = new JPanel(new GridLayout(3,1));
			setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
			mainM.setBounds(1150, 350, 200, 50);
			saveButton.setBounds(1150,250,200,50);
			closeT.setBounds(1150,400,200,50);
			mainM.setBorder(labelBorder);
			saveButton.setBorder(labelBorder);
			closeT.setBorder(labelBorder);
			miniMenu.add(closeT);
			miniMenu.add(saveButton);
			miniMenu.add(mainM);
			miniMenu.setBounds(1150, 400, 200, 300);
			contentPane.add(miniMenu);
			miniMenu.setVisible(true);
			contentPane.revalidate();
			closeT.addActionListener(new ActionListener() {
		        public void actionPerformed(ActionEvent e) {
		            miniMenu.setVisible(false); // Oculta el miniMenu al presionar el botón closeT
		        }
		    });
			}
			break;
		case"PNG":
			System.out.println("PNG SAVING");
			BufferedImage toSave = canvas.getImage();
			savePNG(inputName.getText(), "PNG", toSave);
			break;
		case"JPG":
			System.out.println("JPEG Saving");
			BufferedImage toSave1 = canvas.getOpaqueImage();
			saveJPG(inputName.getText(), "JPG", toSave1);
			break;
		case "Main Menu":
			this.dispose();
			MainMenu starter = new MainMenu();
			starter.setVisible(true);
			break;
		
		}
		
		
		
	}

	@Override
	public void mouseClicked(MouseEvent e) {
		welcome.setVisible(false);
		//isDrawing = true;
		paintSquare(e);
	}

	@Override
	public void mousePressed(MouseEvent e) {
		isDrawing = true;;
		gfx = canvas.getGraphics();
		lastX = e.getX();
		lastY = e.getY();
		/*if(isDrawing) {
			System.out.println("Y");
		}
		lastX = e.getX();
		lastY = e.getY();*/
		paintSquare(e);
	}

	@Override
	public void mouseReleased(MouseEvent e) {
		
		
	}

	@Override
	public void mouseEntered(MouseEvent e) {}

	@Override
	public void mouseExited(MouseEvent e) {	}
	
	public void mouseDragged(MouseEvent e) {
		
	   
	}
	
	
	
	private void paintSquare(MouseEvent e) {
	    int value = 15;
	    int size = 20;

	    x = e.getX() / size; // Get the x and y coordinates of the click, calculate the column number
	    y = e.getY() / size; // Calculate the row number
	    
	    drawGrid(canvas.getGraphic(),size);
	    if(!flag) {
	    actual.setBackground(Color.black);
	    actual.setForeground(Color.white);
	    canvas.getGraphic().setColor(Color.BLACK);
	    canvas.getGraphic().fillRect(size * x , size * y , size, size);
	    canvas.getGraphic().setColor(Color.BLACK);
	    canvas.getGraphic().drawRect(size * x , size * y , size, size);	
	    }else if(eraserM) {
	    	canvas.getGraphic().setColor(canvas.getBackground());
	    	canvas.getGraphic().fillRect(size*x, size*y, size, size);
	    }
	    else {
	    	actual.setForeground(Color.black);
	    	canvas.getGraphic().setColor(col);
		    canvas.getGraphic().fillRect(size * x , size * y , size, size);
	    }
	   
	    
		    canvas.getGraphic().setColor(Color.BLACK);
		    canvas.getGraphic().drawRect(size * x , size * y , size, size);
	    
	    

	    //lbl.setText(x + " " + y);
	}

	@Override
	public void stateChanged(ChangeEvent e) { //Controlling events from sliders
		  if (e.getSource() instanceof JSlider) {
		        int red = sliderR.getValue();
		        int green = sliderG.getValue();
		        int blue = sliderB.getValue();
		        lbl.setText("R: "+red+" G: "+green+" B: "+blue);
		        setRed(red);
		        setGreen(green);
		        setBlue(blue);
		        setNewRGB(); // Update the modified color based on the slider values
		    }
		}
		
		
	
	
	private void drawGrid(Graphics g, int size) {
		if(lMode) {
			g.setColor(Color.BLACK);
		}else if(dMode) {
			g.setColor(Color.LIGHT_GRAY);
		}
		
	   

	    // Draw vertical lines
	    for (int x = 0; x <= canvas.getWidth(); x += size) {
	        g.drawLine(x, 0, x, canvas.getHeight());
	    }

	    // Draw horizontal lines
	    for (int y = 0; y <= canvas.getHeight(); y += size) {
	        g.drawLine(0, y, canvas.getWidth(), y);
	    }
	}
	
	public Color setColor(int r , int b, int g) {
		
		Color color = new Color(r,b,g);
		canvas.setColor(color);
		return col = color;
		
	}
	
	public Color getColor() {
		return col;
	}
	
	public void setRed(int red) {
		R = red;
	}
	
	public void setGreen(int green) {
		G = green;
	}
	
	public void setBlue(int blue) {
		B = blue;
	}
	
	public void setNewRGB() {
		modifyColor(R,G,B);
		custom.setBackground(modified);
	}
	
	public Color modifyColor(int r,int g, int b) {
		int red = r;
		int green = g;
		int blue = b;
		Color modified = new Color(red,green,blue);
		return  this.modified = modified;
	}
	
	public void savePNG(String name, String extension, BufferedImage image) {
		String cleanedName = name.replaceAll("[^a-zA-Z0-9-_\\.]", "_");
		try {
	        BufferedImage toSave = new BufferedImage(image.getWidth(),image.getHeight(),BufferedImage.TYPE_4BYTE_ABGR);
	        Graphics2D g2d = toSave.createGraphics();
	        g2d.drawImage(image,0,0,null);
	        g2d.dispose();
	        
	        int size = 20;
	        g2d.setColor(Color.BLACK);
	        
	        for (int x = 0; x <= toSave.getWidth(); x += size) {
	            g2d.drawLine(x, 0, x, toSave.getHeight());
	        }

	        // Draw horizontal lines
	        for (int y = 0; y <= toSave.getHeight(); y += size) {
	            g2d.drawLine(0, y, toSave.getWidth(), y);
	        }

	        g2d.dispose();
	        
	        for (int x = 0; x < toSave.getWidth(); x++) {
	            for (int y = 0; y < toSave.getHeight(); y++) {
	                // Si el píxel está en blanco (color RGB igual a blanco)
	            	
	                if (toSave.getRGB(x, y) == Color.WHITE.getRGB() /*|| toSave.getRGB(x, y) == Color.BLACK.getRGB()*/) {
	                    // Establece como transparente (ARGB: 0x00 para alfa)
	                    toSave.setRGB(x, y, 0x00FFFFFF & toSave.getRGB(x, y));
	                }
	            }
	        }
	        File outputFile = new File(cleanedName + "." + extension);
	        ImageIO.write(toSave, extension, outputFile);
	    } catch (IOException e) {
	        e.printStackTrace();
	        System.out.println("NO se pudo guardar la imagen en formato JPG");
	    }
	}
	
	public void saveJPG(String name,String extension, BufferedImage image) {
		String cleanedName = name.replaceAll("[^a-zA-Z0-9-_\\.]", "_"); //Evita que salga excepcion con caracteres especiales
		 try {
		        File outputFile = new File(cleanedName + "." + extension);
		        ImageIO.write(image, extension, outputFile);
		    } catch (IOException e) {
		        e.printStackTrace();
		        System.out.println("No se pudo guardar la imagen en formato JPG");
		    }
	}

	@Override
	public void mouseMoved(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}
	
	
}

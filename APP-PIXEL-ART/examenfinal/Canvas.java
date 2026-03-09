package P4;


import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;
import java.awt.image.BufferedImage;

import javax.swing.JLabel;
import javax.swing.JPanel;

public class Canvas extends JPanel  implements MouseMotionListener{
		
	private int x,y;
	private int prevX,prevY;
	static BufferedImage img;
	static Graphics gfx;	
	Color color;
	MouseEvent drag;
	Color back;
	boolean eraserM,lM,dM;
	public Canvas() {		
		addMouseMotionListener(this);//ESCUCHA
		setBackground(Color.white);
		img = new BufferedImage(800, 800, BufferedImage.TYPE_4BYTE_ABGR);
		gfx = img.createGraphics();
	}
	 
	public void paintComponent(Graphics g) {
		super.paintComponent(g);
			  
		g.drawImage(img, 0, 0, null);// CAPA 1
		
	    
	    
	}
	
	

	public void setImage(BufferedImage image) {
		img = image;
		repaint();
	}
	
	public BufferedImage getImage() {
		int width = this.getWidth();
		int height = this.getHeight();
		BufferedImage saveImage = new BufferedImage(width,height,BufferedImage.TYPE_INT_ARGB);
		Graphics2D g2d = saveImage.createGraphics();
		this.paint(g2d);
		g2d.dispose();
		return saveImage;
	}
	
	public BufferedImage getOpaqueImage() {
		int width = this.getWidth();
		int heigth = this.getHeight();
		BufferedImage opaque = new BufferedImage(width,heigth,BufferedImage.TYPE_3BYTE_BGR);
		Graphics2D g2d = opaque.createGraphics();
		this.paint(g2d);
		g2d.dispose();
		return opaque;
	}
	
	@Override
	public void mouseDragged(MouseEvent e) {
		
		 int size = 20;
		int currentX = e.getX() / size;
	        int currentY = e.getY() / size;
	        drawGrid();
	        if(eraserM) {
	        	// Dibuja una línea desde la posición anterior hasta la posición actual
	        gfx.setColor(Color.WHITE); // Color del trazo
	        gfx.fillRect(prevX*size, prevY*size, size, size);

	        // Actualiza las coordenadas previas con las actuales para el próximo trazo
	        prevX = currentX;
	        prevY = currentY;
	        }else {
	        	// Dibuja una línea desde la posición anterior hasta la posición actual
		        gfx.setColor(color); // Color del trazo
		        gfx.fillRect(prevX*size, prevY*size, size, size);

		        // Actualiza las coordenadas previas con las actuales para el próximo trazo
		        prevX = currentX;
		        prevY = currentY;
	        }
	        

	        repaint(); // Actualiza el lienzo
	}

	@Override
	public void mouseMoved(MouseEvent e) {
		x = e.getX(); //get the x and y coordinates of
		y = e.getY(); //the mouse click point
		
		repaint();
	}
	
	public Graphics getGraphic() {
		return gfx;
	}
	
	public void updateImage(BufferedImage image) {
		img = image;
	    gfx = img.createGraphics();
	    repaint();
	}
	
	public void setBackGround(Color color) {
		back = color;
	}
	
	public MouseEvent getDrag() {
		return drag;
	}
	
	public void setColor(Color col) {
		color = col;
	}
	
	 public void drawGrid() {
	        int size = 20; // Tamaño de cada celda de la cuadrícula
	        
	        if(lM) {
	        	// Establece el color de la cuadrícula en negro
	        gfx.setColor(Color.BLACK);
	        }else if(dM) {
	        	gfx.setColor(Color.LIGHT_GRAY);
	        }else {
	        	gfx.setColor(Color.BLACK);
	        }
	        

	        // Dibuja las líneas horizontales
	        for (int i = 0; i <= img.getHeight(); i += size) {
	            gfx.drawLine(0, i, img.getWidth(), i);
	        }

	        // Dibuja las líneas verticales
	        for (int i = 0; i <= img.getWidth(); i += size) {
	            gfx.drawLine(i, 0, i, img.getHeight());
	        }

	        repaint(); // Actualiza el lienzo para mostrar la cuadrícula
	    }
}

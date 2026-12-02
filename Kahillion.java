
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.util.ArrayList;

public class Kahillion extends JPanel implements MouseListener, MouseMotionListener{
   ArrayList<Question>questions;
	private int xClick=-9999;
	private int yClick=-9999;
    public Kahillion(ArrayList<Question>questions) {
        JFrame myFrame = new JFrame();      
        myFrame.setSize (1000,1000 );
        myFrame.add (this);
        myFrame.setVisible (true);
        this.questions = questions;     
        addMouseListener (this);
		addMouseMotionListener(this);
    }
    public void paintComponent(Graphics g){
		Graphics2D g2d = (Graphics2D) g;
		g.setColor(Color.yellow);
			g.fillRect(0,250,250,250);
			g.setColor(Color.green);
			g.fillRect(250,250,250,250);
			g.setColor(Color.red);
			g.fillRect(0,0,250,250);
			g.setColor(Color.blue);
			g.fillRect(250,0,250,250);
			g.drawString(null, xClick, yClick);
	}
	public void mouseDragged( MouseEvent event){
	}
	public void mouseMoved(MouseEvent event){
		xClick = event.getX();
		yClick = event.getY();
		repaint();
	}
    public void mouseClicked (MouseEvent event) {
		
		xClick = event.getX();
		yClick = event.getY();
		repaint();
	}

	
	public void mouseReleased (MouseEvent event) {
	}
	
	public void mousePressed (MouseEvent event) {
	}
	
	public void mouseEntered (MouseEvent event) {
	}
	
	public void mouseExited (MouseEvent event) {
	}
}
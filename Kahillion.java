
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.util.ArrayList;

public class Kahillion extends JPanel implements MouseListener, MouseMotionListener{
   ArrayList<Question>questions;
	private int xClick=-9999;
	private int yClick=-9999;
	private int questioncounter;
	private int TotalPoints;
    public Kahillion(ArrayList<Question>questions) {
        JFrame myFrame = new JFrame();      
        myFrame.setSize (500,500 );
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
			Question current = this.questions.get(questioncounter);
			
			g.setColor(Color.black);
			
			g.drawString(current.Answers.get(0), 125,125 );
			g.drawString(current.Answers.get(1), 375,125 );
			g.drawString(current.Answers.get(2), 125,375 );
			
			g.drawString(current.Answers.get(3), 375,375 );
			g.drawString("Total Points:" +TotalPoints+"", 20, 20);

		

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
		questioncounter++;
		response();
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

	public int response;

	public void response() {
		Question current = this.questions.get(questioncounter);
		int x = -1;
		if(xClick<250 && yClick<250)
			x=0;
		if(xClick>250 && xClick< 500&& yClick<250)
			x=1;
		if(xClick>250 && xClick< 500&& yClick>250 && yClick<500)
			x= 3;
		if(xClick<250 && yClick>250 && yClick<500)
			x= 2;
		int pt = current.Points.get(x);
		TotalPoints += pt;
		

	}

	

	}


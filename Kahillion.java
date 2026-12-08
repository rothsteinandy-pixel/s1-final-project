
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.util.ArrayList;

public class Kahillion extends JPanel implements MouseListener, MouseMotionListener{
   ArrayList<Question>questions;
	private int xClick=-9999;
	private int yClick=-9999;
	private int showQuestion = 0;
	private int questioncounter;
	private int TotalPoints;
    public Kahillion(ArrayList<Question>questions) {
        JFrame myFrame = new JFrame();      
        myFrame.setSize (550,550 );
        myFrame.add (this);
		this.questions = questions;  
        myFrame.setVisible (true);
		waitABeat();
           
        addMouseListener (this);
		addMouseMotionListener(this);
    }
    public void paintComponent(Graphics g){
		Graphics2D g2d = (Graphics2D) g;
		Question current = this.questions.get(questioncounter);
		if(showQuestion == 0){
		g.setColor(Color.BLACK);
		g.drawString(current.Answers.get(4), 200, 240);
		showQuestion=1;
		}
		
else if(showQuestion==1){
		g.setColor(Color.yellow);
		

		g.fillRect(0,300,250,250);
		g.setColor(Color.green);
		g.fillRect(250,300,250,250);
		g.setColor(Color.red);
		g.fillRect(0,50,250,250);
		g.setColor(Color.blue);
		g.fillRect(250,50,250,250);
			
		g.setColor(Color.black);
			
			g.drawString(current.Answers.get(0), 125,175 );
			g.drawString(current.Answers.get(1), 375,175 );
			g.drawString(current.Answers.get(2), 125,425 );
			
			g.drawString(current.Answers.get(3), 375,425 );
			g.drawString("Total Points:" +TotalPoints+"", 20, 40);
}

		

	}
	public void mouseDragged( MouseEvent event){
	}
	public void mouseMoved(MouseEvent event){
		xClick = event.getX();
		yClick = event.getY();
		
	}
    public void mouseClicked (MouseEvent event) {
		
		xClick = event.getX();
		yClick = event.getY();
		
		response();
		questioncounter++;
		if(showQuestion==0)
			showQuestion= 1;
		if (showQuestion == 1)
		showQuestion =1;
		waitABeat();
		if(showQuestion==0)
			showQuestion= 1;
		if (showQuestion == 1)
			showQuestion= 1;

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
		if(xClick<250 && yClick<300)
			x=0;
		if(xClick>250 && xClick< 550&& yClick<300)
			x=1;
		if(xClick>250 && xClick< 500&& yClick>300 && yClick<550)
			x= 3;
		if(xClick<250 && yClick>300 && yClick<550)
			x= 2;
		int pt = current.Points.get(x);
		TotalPoints += pt;
		

	}
	 public void waitABeat(){
        try {
            Thread.sleep(1500); //milliseconds
			repaint();
        } catch(Exception e){
        
        }
    }

	

	}


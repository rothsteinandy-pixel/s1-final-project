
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
	private boolean gameOver;
    public Kahillion(ArrayList<Question>questions) {
        JFrame myFrame = new JFrame();      
        myFrame.setSize (550,550 );
        myFrame.add (this);
		this.questions = questions;  
        myFrame.setVisible (true);
		Timer revealAnswers = new Timer(1500, e -> {
    showQuestion = 1;
    repaint();
});
revealAnswers.setRepeats(false);
revealAnswers.start();
           
        addMouseListener (this);
		addMouseMotionListener(this);
    }
  
public void paintComponent(Graphics g) {
    super.paintComponent(g);

    if (gameOver) {
        g.setColor(Color.WHITE);
        g.fillRect(0, 0, getWidth(), getHeight());
        g.setColor(Color.BLACK);
        g.drawString("Game over! Total Points: " + TotalPoints, 160, 275);
        return;
    }

    Question current = this.questions.get(questioncounter);

    if (showQuestion == 0) {
        g.setColor(Color.BLACK);
        drawCentered(g, current.Answers.get(4), 0, 0, getWidth(), getHeight());
    } else if (showQuestion == 1) {
        g.setColor(Color.YELLOW);
        g.fillRect(0, 300, 250, 250);

        g.setColor(Color.GREEN);
        g.fillRect(250, 300, 250, 250);

        g.setColor(Color.RED);
        g.fillRect(0, 50, 250, 250);

        g.setColor(Color.BLUE);
        g.fillRect(250, 50, 250, 250);

        g.setColor(Color.BLACK);
        drawCentered(g, current.Answers.get(0), 0, 50, 250, 250);
		drawCentered(g, current.Answers.get(1), 250, 50, 250, 250);
		drawCentered(g, current.Answers.get(2), 0, 300, 250, 250);
		drawCentered(g, current.Answers.get(3), 250, 300, 250, 250);
        g.drawString("Total Points: " + TotalPoints, 20, 40);
    }
}
private void drawCentered(Graphics g, String text, int boxX, int boxY,
                          int boxWidth, int boxHeight) {
    FontMetrics metrics = g.getFontMetrics();
    int x = boxX + (boxWidth - metrics.stringWidth(text)) / 2;
    int y = boxY + (boxHeight - metrics.getHeight()) / 2
            + metrics.getAscent();

    g.drawString(text, x, y);
}

	
	public void mouseDragged( MouseEvent event){
	}
	public void mouseMoved(MouseEvent event){
		xClick = event.getX();
		yClick = event.getY();
		
	}
    public void mouseClicked (MouseEvent event) {
		    if (showQuestion == 0 || gameOver) return;

    xClick = event.getX();
    yClick = event.getY();
    response();

    questioncounter++;
    if (questioncounter >= questions.size()) {
        gameOver = true;
        repaint();
        return;
    }

    showQuestion = 0;
    repaint();

    Timer revealAnswers = new Timer(1500, e -> {
        showQuestion = 1;
        repaint();
    });
    revealAnswers.setRepeats(false);
    revealAnswers.start();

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
	
    }

	

	


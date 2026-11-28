import javax.swing.JLabel;
import javax.swing.Timer;

public abstract class Whackable extends JLabel
{
	int upDelay = 2000;
	int downDelay = 2000;
	int initY;
	boolean hidden = true;
	static int score;
	protected int selfScore;
	void dissapear()
	{
		Timer timer = new Timer(upDelay / 100,null);
		if (hidden == false)
		{
			
			timer.addActionListener(e -> {
				
				this.setLocation(this.getX(),this.getY() + 5);
				
				if(this.getY() == initY)
				{
					timer.stop();
				}
			});
			
			hidden = true;
			timer.start();
		}
	}
	void Appear()
	{
		Timer timer = new Timer(upDelay / 100,null);
		if (hidden == true)
		{
			
			timer.addActionListener(e -> {
				
				this.setLocation(this.getX(),this.getY() - 5);
				
				if(this.getY() == initY - 80)
				{ 
					timer.stop();
				}
				if(hidden == true)
				{
					timer.stop();
				}
				
			});
			hidden = false;
			timer.start();
		}
	}
	
	void ifClicked()
	{
		if (hidden == false)
		{
			dissapear();
			score += this.selfScore;
			System.out.println(score);
		}
	}
		
}

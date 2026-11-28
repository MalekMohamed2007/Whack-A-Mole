import java.awt.Color;
import java.awt.event.ActionEvent;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.Timer;

public class Bomb extends Whackable
{
	
	Bomb(int locationX, int locationY)
	{
		selfScore = -5;
		ImageIcon molephoto = new ImageIcon("bomb.png");
		this.setIcon(molephoto);
		//this.setOpaque(true);
		//this.setBackground(new Color(0xb56736));
		this.setBounds(locationX, locationY,100,150);
		this.initY = locationY;
	}
	
	
}

import java.awt.Color;
import java.awt.event.ActionEvent;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.Timer;

public class GoldenMole extends Whackable
{
	
	GoldenMole(int locationX, int locationY)
	{
		selfScore = 3;
		ImageIcon molephoto = new ImageIcon("golden mole.png");
		this.setIcon(molephoto);
		//this.setOpaque(true);
		//this.setBackground(new Color(0xb56736));
		this.setBounds(locationX, locationY,100,150);
		this.initY = locationY;
	}
		
	
}

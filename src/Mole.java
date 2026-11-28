import java.awt.Color;
import java.awt.event.ActionEvent;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.Timer;

public class Mole extends Whackable
{
	
	Mole(int locationX, int locationY)
	{
		selfScore = 1;
		ImageIcon molephoto = new ImageIcon("mole.png");
		this.setIcon(molephoto);
		//this.setOpaque(true);
		//this.setBackground(new Color(0xb56736));
		this.setBounds(locationX, locationY,100,150);
		this.initY = locationY;
	}
	
	
}

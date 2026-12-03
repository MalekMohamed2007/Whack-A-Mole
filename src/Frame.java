import java.awt.Color;

import javax.swing.JFrame;

public class Frame extends JFrame
{
	public static int frameX = 1000;
	public static int frameY = 900;
	
	public static int xGridMargins = 150;
	public static int yGridMargins = 130;
	
	Frame()
	{
		this.setTitle("Whack A Mole!");
		this.setDefaultCloseOperation(EXIT_ON_CLOSE);
		this.setResizable(false);
		this.setSize(frameX, frameY);
		this.setLayout(null);
		this.getContentPane().setBackground(new Color(0xB8E13B));
	}

}

import java.awt.Color;

import javax.swing.JFrame;

public class Frame extends JFrame
{
	Frame()
	{
		this.setTitle("Whack A Mole!");
		this.setDefaultCloseOperation(EXIT_ON_CLOSE);
		this.setResizable(false);
		this.setSize(1000,900);
		this.setLayout(null);
		this.getContentPane().setBackground(new Color(0xB8E13B));
	}

}

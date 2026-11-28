import java.awt.Color;
import java.util.Random;
import java.util.ArrayList;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.Timer;
public class GameController 
{
	boolean running;
	int typeDecider = 0;
	int tileDecider = 0;
	int[][] locations = {
			{170,70},{400,80},{700,70},
			{170,350},{420,340},{750,320},
			{150,600},{430,600},{733,600}
	};
	
	Mole[] Moles = new Mole[9];
	GoldenMole[] GoldenMoles = new GoldenMole[9];
	Bomb[] Bombs = new Bomb[9];
	
	GameController()
	{
		ImageIcon hillImg = new ImageIcon("hill.png");
		int x = 0;
		int y = 0;
		int z = 0;
		Frame frame = new Frame();
		Random rand = new Random();
		MouseController controller = new MouseController();
		ArrayList<Integer> tiles = new ArrayList<Integer>();
		for(int i = 0 ;i < 9 ;i++)
		{
			tiles.add(i);
		}
		placeSprites(frame,controller,hillImg,x,y,z);
		startGame(Moles,GoldenMoles,Bombs,rand,tiles);
	}
	
	void placeSprites(Frame frame,MouseController controller,ImageIcon icon,int x,int y,int z)
	{
		
		for(int[] i : locations)
		{
			for(int j = 0; j < 2;j++)  // iterates through the locations array to place every object in it's place
			{
				if(j == 0)
					x = i[j];
				else
					y = i[j];
			}
			// adds hills
			JLabel hill = new JLabel();
			hill.setBounds(x-50,y+7,200,150);
			hill.setIcon(icon);
			frame.add(hill);
			hill.setVisible(true);
			hill.addMouseListener(controller);
			// adds moles
			Mole mole = new Mole(x,y);
			frame.add(mole);
			mole.setVisible(true);
			mole.addMouseListener(controller);
			Moles[z] = mole;
			// adds bombs
			Bomb bomb = new Bomb(x,y);
			frame.add(bomb);
			bomb.setVisible(true);
			bomb.addMouseListener(controller);
			Bombs[z] = bomb;
			// adds golden moles
			GoldenMole golden = new GoldenMole(x,y);
			frame.add(golden);
			golden.setVisible(true);
			golden.addMouseListener(controller);
			GoldenMoles[z] = golden;
			
			z++;
		}
		frame.setVisible(true);
	}
	void startGame(Mole moles[],GoldenMole goldenmoles[],Bomb bombs[],Random rand,ArrayList tiles)
	{
		System.out.println(tiles);
		int timerduration = 1000;
		typeDecider = rand.nextInt(0,2000);
		Timer timer = new Timer(timerduration ,null);
		timer.addActionListener(e -> {
			
			typeDecider = rand.nextInt(0,21);
			tileDecider = rand.nextInt(0,9);
			if (typeDecider < 15)
			{
				moles[tileDecider].Appear();
			}
			else if(typeDecider < 20)
			{
				bombs[tileDecider].Appear();
			}
			else
			{
				goldenmoles[tileDecider].Appear();
			}
			
		});
		
		timer.start();
		}
	}
	


import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JLayeredPane;

public class GridCell extends JLayeredPane
{
	private ImageIcon hillImage = new ImageIcon("hill.png");
	// for images of whackables, an array in GameController is enough (a 2D one paired with the score to store whackables)
	private JLabel hillSprite; // constant, set up and forgot
	public JLabel whackableSprite; // modular, though only in this script via a function call
	private int cellScore;
	public boolean occupied = false; // is checked by game controller to decide where to spawn something
	private boolean bonkable = false; // so you can't bonk a bonkable mid-spawning/despawning
	
	GridCell(int cellIndex, int gridSize) // Initializing a cell, repeats gridSize^2 times
	{
		
		// Cell location math
		if (cellIndex > gridSize * gridSize) return;
		
		float horizontalDistance = Frame.frameX - (2*Frame.xGridMargins);
		float verticalDistance = Frame.frameY - (2*Frame.yGridMargins);
		
		int xIndex = Math.floorMod(cellIndex - 1, gridSize) + 1; 
		int yIndex = ((cellIndex - 1) / gridSize) + 1;
		
		float xPos = ((xIndex - 1) / ((float)gridSize - 1)) * horizontalDistance + Frame.xGridMargins - (hillImage.getIconWidth() / 2);
		float yPos = ((yIndex - 1) / ((float)gridSize - 1)) * verticalDistance + Frame.yGridMargins - (hillImage.getIconHeight() / 2);
		
		// System.out.println(xPos);
		// System.out.println(yPos);
		
		// Setting up cell visuals
		setOpaque(false);
		setLocation((int)xPos, (int)yPos);
		setSize(hillImage.getIconWidth(), hillImage.getIconHeight());
		
		hillSprite = new JLabel(hillImage);
		whackableSprite = new JLabel();
		
		hillSprite.setVisible(true);
		hillSprite.setSize(getPreferredSize());
		
		whackableSprite.setVisible(true);
		whackableSprite.setSize(getPreferredSize());
		
		add(hillSprite, 0);
		add(whackableSprite, 1);
		
		setVisible(true);
	}
	
	public void OnClicked() // when a grid cell is clicked
	{
		if (bonkable)
		{
			GameManager.score += cellScore;
			System.out.println(GameManager.score);
			DeactivateCell();
		}
	}
	
	public void ActivateCell(ImageIcon whackableImage, int whackableScore) // when the game controller decides to spawn something here
	{
		cellScore = whackableScore;
		occupied = true;
		whackableSprite.setIcon(whackableImage);
		
		// Set x position of whackable according to hill image width and whackable image width (+ hill - whackable)
		// tween, wait for tween
		
		bonkable = true;
	}
	
	private void DeactivateCell() // when a whackable is whacked
	{
		cellScore = 0;
		bonkable = false;
		whackableSprite.setIcon(null);
		
		// tween, wait for tween
		
		occupied = false;
	}
	
}
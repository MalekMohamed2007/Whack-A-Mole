import java.util.ArrayList;
import java.util.Random;

import javax.swing.Timer;
import javax.swing.ImageIcon;

public class GameManager
{
	// Game Settings
	private int gridSize = 3;
	private int timerDuration = 1000;
	
	// Whackables
	private record WhackableEntry(ImageIcon whackable, int score, int weight) {}
	
	private static final WhackableEntry mole = new WhackableEntry(new ImageIcon("mole.png"), 1, 50);
    private static final WhackableEntry bomb   = new WhackableEntry(new ImageIcon("bomb.png"), -5, 25);
    private static final WhackableEntry golden_mole  = new WhackableEntry(new ImageIcon("golden mole.png"), 3, 15);
    // Those above must be arranged in the list below by weight (higher to lower)

    private static final WhackableEntry[] whackables = {mole, bomb, golden_mole};
	
	// Storage
	private GridCell[] cells = new GridCell[gridSize * gridSize];
	
	// Components
	private Frame frame;
	private MouseController mouse;
	
	// Runtime
	public static int score = 0;
	
	public GameManager()
	{
		frame = new Frame();
		mouse = new MouseController();
		
		for (int i = 1; i <= gridSize * gridSize; i++)
		{
			GridCell currentCell = new GridCell(i, gridSize);
			cells[i - 1] = currentCell;
			frame.add(currentCell);
			currentCell.addMouseListener(mouse);
		}
		
		frame.setVisible(true);
		
		Timer timer = new Timer(timerDuration, null);
		timer.addActionListener(e -> TriggerAWhackable());
		timer.start();
	}
	
	private void TriggerAWhackable()
	{
		// Selecting next whackable to spawn
		int totalWeight = 0;
		for (WhackableEntry entry : whackables) totalWeight += entry.weight();
			
		WhackableEntry selectedWhackable = null;
		Random random = new Random();
		int decider = random.nextInt(1, totalWeight + 1);
		for (int i = 0; i < whackables.length; i++)
		{	
			if (i == whackables.length - 1)
			{
				selectedWhackable = whackables[i];
				break;
			}
			
			if (decider <= whackables[i].weight() && decider > whackables[i + 1].weight())
			{
				selectedWhackable = whackables[i];
				break;
			}
		}
		
		// Selecting cell to spawn whackable in
		ArrayList<GridCell> freeCells = new ArrayList<GridCell>();
		for (GridCell cell : cells)
		{
			if (!cell.occupied) freeCells.add(cell);
		}
		
		if (freeCells.size() <= 0) return;
		
		int cellIndex = random.nextInt(0, freeCells.size());
		freeCells.get(cellIndex).ActivateCell(selectedWhackable.whackable(), selectedWhackable.score());
	}
}
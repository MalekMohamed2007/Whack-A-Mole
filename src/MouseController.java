import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

public class MouseController implements MouseListener
{

	@Override
	public void mouseClicked(MouseEvent e) 
	{
		
	}

	@Override
	public void mousePressed(MouseEvent e)
	{
		if (e.getSource() instanceof Whackable)
		{
			Whackable clicked = (Whackable) e.getSource();

			clicked.ifClicked();
		}
	}

	@Override
	public void mouseReleased(MouseEvent e) 
	{
		
	}

	@Override
	public void mouseEntered(MouseEvent e) 
	{
		
	}

	@Override
	public void mouseExited(MouseEvent e) 
	{
			
	}

}

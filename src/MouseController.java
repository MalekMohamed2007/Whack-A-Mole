import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.Point;
import java.awt.Component;

public class MouseController implements MouseListener
{
	@Override
	public void mousePressed(MouseEvent e) 
	{
		// assuming it's always the JLayeredPane
		GridCell clicked = (GridCell) e.getSource();
		Point p = e.getPoint();
		Component hit = clicked.getComponentAt(p);
		
		if (hit == clicked.whackableSprite) clicked.OnClicked();
	}
	@Override
	public void mouseClicked(MouseEvent e) {}
	@Override
	public void mouseReleased(MouseEvent e) {}
	@Override
	public void mouseEntered(MouseEvent e) {}
	@Override
	public void mouseExited(MouseEvent e) {}
	
}

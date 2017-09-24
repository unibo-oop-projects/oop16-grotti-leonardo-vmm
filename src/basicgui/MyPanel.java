package basicgui;


import java.awt.Color;
import java.awt.LayoutManager;

import javax.swing.JPanel;

public class MyPanel extends JPanel implements MyPanelInterface {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = -2306819753458512615L;

	public MyPanel(final LayoutManager lm) {
		super(lm);
		setVisible(true);
		this.setBackground(Color.GRAY);
	}
}

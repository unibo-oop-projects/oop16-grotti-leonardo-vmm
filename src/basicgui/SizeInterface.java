package basicgui;


import java.awt.Dimension;

public interface SizeInterface {

	/**
	 * 
	 * @param perc
	 * @return
	 */
	int getSizeWidth(int perc);
	
	int getSizeHeight(int perc);
	
	Dimension getDimension(int perc);
	
	Dimension getComponentDimension(int component, int windowPerc, Dimension dim);
	
}

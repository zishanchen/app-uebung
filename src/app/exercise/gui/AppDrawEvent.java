package app.exercise.gui;
import java.awt.*; 
import java.awt.event.*; 
import javax.swing.*; 
import java.io.File;
import java.io.IOException;
import java.awt.image.*;
import javax.imageio.*;

/**Custom JFrame exiting on close */
class AppFrame extends JFrame { 
    public AppFrame(String title) {
		super(title);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    } 
}

/**Custom Panel for drawing a given image in serveral way */
class AppDrawPanel extends JPanel {  
	/**assigning number to each draw mode: 0 --> original */
	public static final int draw_Original = 0;
	/**assigning number to each draw mode: 1 --> gray scale */
	public static final int draw_Grayscale = 1;
	/**assigning number to each draw mode: 2 --> pattern */
	public static final int draw_Pattern = 2;
	/**default: draw original */
	private int drawMode = draw_Original;
	/**representing the 255 numbers for filtering color integers */
	private final int Byte_Filter = 0xff;
	/**RGB for color black */
	private final int black = 0;
	/**RGB for color white */
	private final int white = 0xffffff;

	BufferedImage img = null;
	/**constructor for drawing panel */
	public AppDrawPanel(BufferedImage img) {
		this.img = img;
	}
	/**
	 * returns the preferred size
	 * @return preferred size
	 */
    public Dimension getPreferredSize() {
        return new Dimension(img.getWidth() * 2, img.getHeight() * 2);
    }
    /**
	 * sets the draw mode
	 * @param an integer value representing the draw mode
	 */
	public void setDrawMode (int mode) {
		drawMode = mode;
	}
	/**
	 * draw the given graphic on the panel
	 * @param g a graphic to be processed
	 */
    protected void paintComponent(Graphics g) throws IllegalArgumentException { 
		super.paintComponent(g); 
		switch(drawMode) {
			case draw_Original:
				for(int i = 0; i < img.getWidth(); i++) {
					for(int j = 0; j < img.getHeight(); j++) {
						g.setColor(new Color(img.getRGB(i, j)));
						g.fillRect(i*2, j*2, 2, 2);
					}
				}
				break;
			case draw_Grayscale:
				for(int i = 0; i < img.getWidth(); i++) {
					for(int j = 0; j < img.getHeight(); j++) {
						int rgbo = img.getRGB(i, j);
						int mean = ((rgbo & Byte_Filter) + ((rgbo >> 8) & Byte_Filter) + ((rgbo >> 16) & Byte_Filter)) / 3;
						g.setColor(new Color(mean, mean, mean));
						g.fillRect(i*2, j*2, 2, 2);
					}
				}
				break;
			case draw_Pattern:
				for(int i = 0; i < img.getWidth(); i++) {
					for(int j = 0; j < img.getHeight(); j++) {
						int rgbo = img.getRGB(i, j);
						int mean = ((rgbo & Byte_Filter) + ((rgbo >> 8) & Byte_Filter) + ((rgbo >> 16) & Byte_Filter)) / 3;
						int level = mean/52;
						boolean topleft = (level % 3) != 0;
						boolean topright = level > 2;
						boolean bottomleft = topright;
						boolean bottomright = level > 1;
						g.setColor(new Color(topleft ? white:black));
						g.fillRect(i*2, j*2, 1, 1);
						g.setColor(new Color(topright ? white:black));
						g.fillRect(i*2+1, j*2, 1, 1);
						g.setColor(new Color(bottomleft ? white:black));
						g.fillRect(i*2, j*2+1, 1, 1);
						g.setColor(new Color(bottomright ? white:black));
						g.fillRect(i*2+1, j*2+1, 1, 1);
					}
				}
				break;
			default:
				throw new IllegalArgumentException("draw mode ist illegal");
		}
		

		g.drawLine(10, 10, 490, 190); 
		g.drawString("Ein einfaches Panel", 50, 100);
    } 
}

class AppMouseAdapter extends MouseAdapter {
    public void mouseClicked(MouseEvent e) { 
	if (e.getClickCount() > 1) 
	    System.exit(0); 
    }
}
/**public class for drawing the image */
public class AppDrawEvent
{ 
	private static AppDrawPanel draw = null;
	/**main class: reads the image from the image path and draws it on a new window 
	 * @param args image path
	*/
    public static void main( String[] args ) 
    {
		String imgPath = "";
		if(args == null || args.length == 0) {
			System.out.println("Bitten geben Sie Imagepath hier ein");
			System.exit(1);
		}
		imgPath = args[0];
		BufferedImage img = null;
		try {
			img = ImageIO.read(new File(imgPath));
		}
		catch(IOException e) {
			System.out.println(e.getMessage());
			System.exit(1);
		}
		JFrame frame = new AppFrame("Allgemeines Programmierpraktikum"); 
		JPanel modes = new JPanel();  
		frame.add(modes, BorderLayout.PAGE_START);

		JButton original = new JButton("Original");
		original.addActionListener(e -> redraw(AppDrawPanel.draw_Original));

		JButton grayscale = new JButton("Grayscale");
		grayscale.addActionListener(e -> redraw(AppDrawPanel.draw_Grayscale));

		JButton pattern = new JButton("Pattern");
		pattern.addActionListener(e -> redraw(AppDrawPanel.draw_Pattern));

		modes.add(original);
		modes.add(grayscale);
		modes.add(pattern);

		draw = new AppDrawPanel(img);
		draw.setDrawMode(AppDrawPanel.draw_Pattern);
		frame.add(draw);

		JPanel otherButton = new JPanel(new FlowLayout(FlowLayout.RIGHT));
		frame.add(otherButton, BorderLayout.PAGE_END);

		JButton exit = new JButton("Exit");
		exit.addActionListener(e -> System.exit(0));
		otherButton.add(exit); 
	
		frame.pack();
		frame.setVisible(true); 
    } 
/**
 * redraw the image
 * @param integer value for the draw mode which the image should be drawn in
 */
	public static void redraw(int newMode) {
		draw.setDrawMode(newMode);
		draw.repaint();
	}
}

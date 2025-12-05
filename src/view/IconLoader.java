package view;

import javax.swing.ImageIcon;
import java.net.URL;
import java.awt.Image;

public class IconLoader {
	private static Image xImage;
	private static Image oImage;
	
	public static ImageIcon getXIcon(int size) {
		if (xImage == null) {
			xImage = loadImage("x.png");
		}
		if (xImage != null) {
			Image scaled = xImage.getScaledInstance(size, size, Image.SCALE_SMOOTH);
			return new ImageIcon(scaled);
		}
		return null;
	}
	
	public static ImageIcon getOIcon(int size) {
		if (oImage == null) {
			oImage = loadImage("o.png");
		}
		if (oImage != null) {
			Image scaled = oImage.getScaledInstance(size, size, Image.SCALE_SMOOTH);
			return new ImageIcon(scaled);
		}
		return null;
	}
	
	private static Image loadImage(String filename) {
		URL iconUrl = IconLoader.class.getClassLoader().getResource("icons/" + filename);
		if (iconUrl == null) {
			iconUrl = IconLoader.class.getResource("/icons/" + filename);
		}
		if (iconUrl != null) {
			ImageIcon icon = new ImageIcon(iconUrl);
			if (icon.getIconWidth() > 0 && icon.getIconHeight() > 0) {
				return icon.getImage();
			}
		}
		return null;
	}
}


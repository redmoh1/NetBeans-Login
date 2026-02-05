
package minilogin;

import javax.swing.*;
import java.awt.*;
import java.net.URL;

public class ImagePanel extends JPanel {
    private Image image;

    public ImagePanel(String resourcePath) {
        setOpaque(false);
        try {
            URL url = getClass().getResource(resourcePath);
            if (url != null) image = new ImageIcon(url).getImage();
        } catch (Exception ignored) {}
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (image == null) return;

        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int iw = image.getWidth(null);
        int ih = image.getHeight(null);
        int pad = 60;
        int maxW = Math.max(10, getWidth() - pad*2);
        int maxH = Math.max(10, getHeight() - pad*2);

        double s = Math.min((double)maxW/iw, (double)maxH/ih);
        int nw = (int)Math.round(iw*s);
        int nh = (int)Math.round(ih*s);

        int x = (getWidth()-nw)/2;
        int y = (getHeight()-nh)/2;

        g2.drawImage(image, x, y, nw, nh, null);
        g2.dispose();
    }
}

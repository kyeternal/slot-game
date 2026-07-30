package slotgame;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;

/**
 * Kelas utilitas untuk membuat ikon form secara terprogram (tanpa file
 * gambar eksternal). Ikon dibuat berupa lingkaran berwarna dengan emoji
 * di tengahnya, lalu digunakan sebagai icon Frame (setIconImage).
 *
 * @author Slot Game Collection
 */
public class IconUtil {

    /**
     * Membuat ikon berbentuk lingkaran berwarna dengan simbol/emoji di
     * tengahnya.
     *
     * @param symbol emoji atau karakter yang ditampilkan di tengah ikon
     * @param bgColor warna latar belakang lingkaran
     * @return BufferedImage yang siap dipakai sebagai icon frame
     */
    public static BufferedImage createIcon(String symbol, Color bgColor) {
        int size = 32;
        BufferedImage image = new BufferedImage(size, size, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2 = image.createGraphics();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Gambar lingkaran latar belakang
        g2.setColor(bgColor);
        g2.fillOval(0, 0, size, size);

        // Gambar simbol/emoji di tengah
        g2.setColor(Color.WHITE);
        g2.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 18));
        java.awt.FontMetrics fm = g2.getFontMetrics();
        int textWidth = fm.stringWidth(symbol);
        int textX = (size - textWidth) / 2;
        int textY = (size - fm.getHeight()) / 2 + fm.getAscent();
        g2.drawString(symbol, textX, textY);

        g2.dispose();
        return image;
    }
}

package slotgame;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

/**
 * Kelas Main adalah titik masuk (entry point) aplikasi Slot Game Collection.
 * Aplikasi akan membuka Menu Utama saat pertama kali dijalankan.
 *
 * @author Slot Game Collection
 */
public class Main {

    /**
     * Method utama yang dijalankan pertama kali oleh JVM.
     *
     * @param args argumen baris perintah (tidak digunakan)
     */
    public static void main(String[] args) {
        // Mencoba menggunakan tampilan Look and Feel bawaan sistem operasi
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            // Jika gagal, gunakan Look and Feel default Swing
            System.out.println("Gagal mengatur Look and Feel: " + e.getMessage());
        }

        // Menjalankan GUI pada Event Dispatch Thread (EDT) agar thread-safe
        SwingUtilities.invokeLater(() -> {
            MenuUtama menuUtama = new MenuUtama();
            menuUtama.setVisible(true);
        });
    }
}

package slotgame;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

/**
 * Form Tentang, menampilkan informasi seputar aplikasi Slot Game Collection
 * seperti nama aplikasi, versi, daftar game yang tersedia, dan deskripsi
 * singkat.
 *
 * @author Slot Game Collection
 */
public class Tentang extends JFrame {

    private static final long serialVersionUID = 1L;
    private final MenuUtama menuUtama;
    private final Color warnaTema = new Color(127, 140, 141);
    private final Color warnaTemaGelap = new Color(70, 80, 80);

    /**
     * Konstruktor Tentang.
     *
     * @param menuUtama referensi form menu utama untuk navigasi kembali
     */
    public Tentang(MenuUtama menuUtama) {
        this.menuUtama = menuUtama;
        initComponents();
    }

    /**
     * Menginisialisasi seluruh komponen tampilan form Tentang.
     */
    private void initComponents() {
        setTitle("Slot Game Collection - Tentang");
        setSize(500, 500);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        setIconImage(IconUtil.createIcon("\u2139", warnaTema));

        JPanel panelUtama = new JPanel();
        panelUtama.setLayout(new BorderLayout(10, 10));
        panelUtama.setBackground(new Color(245, 245, 245));
        panelUtama.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));

        JLabel labelJudul = new JLabel("\u2139 TENTANG APLIKASI \u2139", SwingConstants.CENTER);
        labelJudul.setFont(new Font("Segoe UI", Font.BOLD, 24));
        labelJudul.setForeground(warnaTemaGelap);
        labelJudul.setBorder(BorderFactory.createEmptyBorder(5, 5, 15, 5));
        panelUtama.add(labelJudul, BorderLayout.NORTH);

        // Panel isi informasi tentang aplikasi
        JPanel panelIsi = new JPanel();
        panelIsi.setLayout(new BoxLayout(panelIsi, BoxLayout.Y_AXIS));
        panelIsi.setOpaque(false);
        panelIsi.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        panelIsi.add(buatLabelInfo("\uD83C\uDFB0 Slot Game Collection", 20, Font.BOLD, warnaTemaGelap));
        panelIsi.add(Box.createVerticalStrut(8));
        panelIsi.add(buatLabelInfo("Versi 1.0.0", 14, Font.ITALIC, Color.GRAY));
        panelIsi.add(Box.createVerticalStrut(20));

        panelIsi.add(buatLabelInfo("Aplikasi kumpulan mini game slot sederhana", 14, Font.PLAIN, Color.DARK_GRAY));
        panelIsi.add(buatLabelInfo("yang dibuat menggunakan Java Swing.", 14, Font.PLAIN, Color.DARK_GRAY));
        panelIsi.add(Box.createVerticalStrut(20));

        panelIsi.add(buatLabelInfo("Game yang tersedia:", 15, Font.BOLD, warnaTemaGelap));
        panelIsi.add(Box.createVerticalStrut(8));
        panelIsi.add(buatLabelInfo("\uD83C\uDF4E Slot Buah", 14, Font.PLAIN, Color.DARK_GRAY));
        panelIsi.add(buatLabelInfo("\uD83D\uDD22 Slot Angka", 14, Font.PLAIN, Color.DARK_GRAY));
        panelIsi.add(buatLabelInfo("\uD83D\uDE00 Slot Emoji", 14, Font.PLAIN, Color.DARK_GRAY));
        panelIsi.add(buatLabelInfo("\uD83D\uDC36 Slot Hewan", 14, Font.PLAIN, Color.DARK_GRAY));
        panelIsi.add(Box.createVerticalStrut(20));

        panelIsi.add(buatLabelInfo("Aturan Permainan:", 15, Font.BOLD, warnaTemaGelap));
        panelIsi.add(Box.createVerticalStrut(8));
        panelIsi.add(buatLabelInfo("3 simbol sama = JACKPOT", 14, Font.PLAIN, Color.DARK_GRAY));
        panelIsi.add(buatLabelInfo("2 simbol sama = MENANG", 14, Font.PLAIN, Color.DARK_GRAY));
        panelIsi.add(buatLabelInfo("Semua berbeda = KALAH", 14, Font.PLAIN, Color.DARK_GRAY));
        panelIsi.add(Box.createVerticalStrut(20));

        panelIsi.add(buatLabelInfo("Dibuat dengan \u2764 menggunakan NetBeans", 12, Font.ITALIC, Color.GRAY));

        panelUtama.add(panelIsi, BorderLayout.CENTER);

        // Panel tombol
        JPanel panelTombol = new JPanel();
        panelTombol.setOpaque(false);
        JButton btnKembali = new JButton("\u2B05 Kembali ke Menu");
        btnKembali.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnKembali.setForeground(Color.WHITE);
        btnKembali.setBackground(new Color(52, 73, 94));
        btnKembali.setFocusPainted(false);
        btnKembali.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        btnKembali.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnKembali.addActionListener(e -> kembaliKeMenu());
        panelTombol.add(btnKembali);

        panelUtama.add(panelTombol, BorderLayout.SOUTH);

        add(panelUtama);
    }

    /**
     * Membuat label informasi dengan gaya font yang seragam dan rata tengah.
     */
    private JLabel buatLabelInfo(String teks, int ukuranFont, int gayaFont, Color warna) {
        JLabel label = new JLabel(teks);
        label.setFont(new Font("Segoe UI", gayaFont, ukuranFont));
        label.setForeground(warna);
        label.setAlignmentX(Component.CENTER_ALIGNMENT);
        return label;
    }

    /**
     * Menutup form ini dan menampilkan kembali Menu Utama.
     */
    private void kembaliKeMenu() {
        this.dispose();
        menuUtama.setVisible(true);
    }
}

package slotgame;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

/**
 * Form Menu Utama aplikasi Slot Game Collection.
 * Berisi navigasi ke seluruh game slot yang tersedia, halaman Tentang,
 * dan tombol untuk keluar dari aplikasi.
 *
 * @author Slot Game Collection
 */
public class MenuUtama extends JFrame {

    private static final long serialVersionUID = 1L;

    /**
     * Konstruktor MenuUtama. Menyiapkan seluruh komponen tampilan menu.
     */
    public MenuUtama() {
        initComponents();
    }

    /**
     * Menginisialisasi seluruh komponen GUI pada form Menu Utama.
     * Method ini mengatur judul frame, ukuran, ikon, serta menyusun
     * tombol-tombol navigasi menggunakan BoxLayout agar rapi dan simetris.
     */
    private void initComponents() {
        setTitle("Slot Game Collection - Menu Utama");
        setSize(520, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        setIconImage(IconUtil.createIcon("\uD83C\uDFB0", new Color(80, 40, 120)));

        // Panel utama dengan latar belakang gradasi warna agar tampilan menarik
        JPanel panelUtama = new GradientPanel(new Color(30, 30, 60), new Color(70, 20, 90));
        panelUtama.setLayout(new BoxLayout(panelUtama, BoxLayout.Y_AXIS));
        panelUtama.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));

        // Label judul aplikasi
        JLabel labelJudul = new JLabel("\uD83C\uDFB0 SLOT GAME COLLECTION \uD83C\uDFB0");
        labelJudul.setFont(new Font("Segoe UI", Font.BOLD, 22));
        labelJudul.setForeground(Color.WHITE);
        labelJudul.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel labelSub = new JLabel("Pilih salah satu permainan di bawah ini");
        labelSub.setFont(new Font("Segoe UI", Font.ITALIC, 13));
        labelSub.setForeground(new Color(220, 220, 220));
        labelSub.setAlignmentX(Component.CENTER_ALIGNMENT);

        panelUtama.add(labelJudul);
        panelUtama.add(Box.createVerticalStrut(5));
        panelUtama.add(labelSub);
        panelUtama.add(Box.createVerticalStrut(30));

        // Tombol Slot Buah
        JButton btnSlotBuah = buatTombolMenu("\uD83C\uDF4E Slot Buah", new Color(230, 126, 34));
        btnSlotBuah.addActionListener(e -> bukaGame(new SlotBuah(this)));
        panelUtama.add(btnSlotBuah);
        panelUtama.add(Box.createVerticalStrut(15));

        // Tombol Slot Angka
        JButton btnSlotAngka = buatTombolMenu("\uD83D\uDD22 Slot Angka", new Color(41, 128, 185));
        btnSlotAngka.addActionListener(e -> bukaGame(new SlotAngka(this)));
        panelUtama.add(btnSlotAngka);
        panelUtama.add(Box.createVerticalStrut(15));

        // Tombol Slot Emoji
        JButton btnSlotEmoji = buatTombolMenu("\uD83D\uDE04 Slot Emoji", new Color(155, 89, 182));
        btnSlotEmoji.addActionListener(e -> bukaGame(new SlotEmoji(this)));
        panelUtama.add(btnSlotEmoji);
        panelUtama.add(Box.createVerticalStrut(15));

        // Tombol Slot Hewan
        JButton btnSlotHewan = buatTombolMenu("\uD83D\uDC36 Slot Hewan", new Color(39, 174, 96));
        btnSlotHewan.addActionListener(e -> bukaGame(new SlotHewan(this)));
        panelUtama.add(btnSlotHewan);
        panelUtama.add(Box.createVerticalStrut(15));

        // Tombol Tentang
        JButton btnTentang = buatTombolMenu("\u2139 Tentang", new Color(127, 140, 141));
        btnTentang.addActionListener(e -> bukaGame(new Tentang(this)));
        panelUtama.add(btnTentang);
        panelUtama.add(Box.createVerticalStrut(15));

        // Tombol Keluar
        JButton btnKeluar = buatTombolMenu("\u274C Keluar", new Color(192, 57, 43));
        btnKeluar.addActionListener(e -> keluarAplikasi());
        panelUtama.add(btnKeluar);

        add(panelUtama, BorderLayout.CENTER);
    }

    /**
     * Membuat tombol menu dengan gaya seragam (warna, ukuran, dan font).
     *
     * @param teks teks yang ditampilkan pada tombol
     * @param warna warna latar belakang tombol
     * @return JButton yang sudah diberi gaya
     */
    private JButton buatTombolMenu(String teks, Color warna) {
        JButton tombol = new JButton(teks);
        tombol.setFont(new Font("Segoe UI", Font.BOLD, 16));
        tombol.setForeground(Color.WHITE);
        tombol.setBackground(warna);
        tombol.setFocusPainted(false);
        tombol.setAlignmentX(Component.CENTER_ALIGNMENT);
        tombol.setMaximumSize(new Dimension(320, 50));
        tombol.setPreferredSize(new Dimension(320, 50));
        tombol.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        tombol.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        return tombol;
    }

    /**
     * Menyembunyikan menu utama lalu menampilkan form game/tentang yang dipilih.
     *
     * @param frameTujuan frame game atau tentang yang akan dibuka
     */
    private void bukaGame(JFrame frameTujuan) {
        this.setVisible(false);
        frameTujuan.setVisible(true);
    }

    /**
     * Menampilkan konfirmasi sebelum keluar dari aplikasi.
     */
    private void keluarAplikasi() {
        int pilihan = JOptionPane.showConfirmDialog(this,
                "Apakah Anda yakin ingin keluar dari aplikasi?",
                "Konfirmasi Keluar",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE);
        if (pilihan == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }

    /**
     * Panel kustom dengan latar belakang gradasi warna, digunakan agar
     * tampilan menu utama lebih menarik tanpa memerlukan gambar eksternal.
     */
    private static class GradientPanel extends JPanel {
        private static final long serialVersionUID = 1L;
        private final Color warnaAtas;
        private final Color warnaBawah;

        GradientPanel(Color warnaAtas, Color warnaBawah) {
            this.warnaAtas = warnaAtas;
            this.warnaBawah = warnaBawah;
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g;
            GradientPaint gp = new GradientPaint(0, 0, warnaAtas, 0, getHeight(), warnaBawah);
            g2.setPaint(gp);
            g2.fillRect(0, 0, getWidth(), getHeight());
        }
    }
}

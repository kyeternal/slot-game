package slotgame;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.util.Random;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.Timer;

/**
 * Form game Slot Angka. Pemain memutar 3 gulungan (reel) yang berisi
 * angka acak 1 sampai 9. Jika ketiga angka sama maka JACKPOT,
 * jika dua angka sama maka MENANG, dan jika semua berbeda maka KALAH.
 *
 * @author Slot Game Collection
 */
public class SlotAngka extends JFrame {

    private static final long serialVersionUID = 1L;

    // Daftar angka 1-9 yang digunakan pada permainan ini
    private final String[] simbolAngka = {"1", "2", "3", "4", "5", "6", "7", "8", "9"};
    private final Random random = new Random();

    private final MenuUtama menuUtama;

    private JLabel[] labelReel;
    private JLabel labelHasil;
    private JLabel labelPutaran;
    private int jumlahPutaran = 0;

    private Timer timerAnimasi;
    private int langkahAnimasi;

    // Warna tema untuk game Slot Angka (biru)
    private final Color warnaTema = new Color(41, 128, 185);
    private final Color warnaTemaGelap = new Color(21, 67, 96);

    /**
     * Konstruktor SlotAngka.
     *
     * @param menuUtama referensi form menu utama untuk navigasi kembali
     */
    public SlotAngka(MenuUtama menuUtama) {
        this.menuUtama = menuUtama;
        initComponents();
    }

    /**
     * Menginisialisasi seluruh komponen tampilan game Slot Angka.
     */
    private void initComponents() {
        setTitle("Slot Game Collection - Slot Angka");
        setSize(560, 480);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        setIconImage(IconUtil.createIcon("\uD83D\uDD22", warnaTema));

        JPanel panelUtama = new JPanel();
        panelUtama.setLayout(new BorderLayout(10, 10));
        panelUtama.setBackground(new Color(230, 244, 255));
        panelUtama.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // ----- Panel Judul -----
        JLabel labelJudul = new JLabel("\uD83D\uDD22 SLOT ANGKA \uD83D\uDD22", SwingConstants.CENTER);
        labelJudul.setFont(new Font("Segoe UI", Font.BOLD, 26));
        labelJudul.setForeground(warnaTemaGelap);
        labelJudul.setBorder(BorderFactory.createEmptyBorder(5, 5, 15, 5));
        panelUtama.add(labelJudul, BorderLayout.NORTH);

        // ----- Panel Tengah: reel + hasil -----
        JPanel panelTengah = new JPanel();
        panelTengah.setLayout(new BoxLayout(panelTengah, BoxLayout.Y_AXIS));
        panelTengah.setOpaque(false);

        JPanel panelReel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        panelReel.setOpaque(false);
        labelReel = new JLabel[3];
        for (int i = 0; i < 3; i++) {
            labelReel[i] = new JLabel(simbolAngka[0]);
            labelReel[i].setFont(new Font("Segoe UI", Font.BOLD, 60));
            labelReel[i].setHorizontalAlignment(SwingConstants.CENTER);
            labelReel[i].setPreferredSize(new Dimension(110, 110));
            labelReel[i].setOpaque(true);
            labelReel[i].setBackground(Color.WHITE);
            labelReel[i].setForeground(warnaTemaGelap);
            labelReel[i].setBorder(BorderFactory.createLineBorder(warnaTemaGelap, 3, true));
            panelReel.add(labelReel[i]);
        }
        panelTengah.add(panelReel);
        panelTengah.add(Box.createVerticalStrut(15));

        labelHasil = new JLabel("Tekan SPIN untuk mulai bermain!", SwingConstants.CENTER);
        labelHasil.setFont(new Font("Segoe UI", Font.BOLD, 20));
        labelHasil.setForeground(warnaTemaGelap);
        labelHasil.setAlignmentX(Component.CENTER_ALIGNMENT);
        panelTengah.add(labelHasil);

        labelPutaran = new JLabel("Jumlah Putaran: 0", SwingConstants.CENTER);
        labelPutaran.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        labelPutaran.setForeground(Color.DARK_GRAY);
        labelPutaran.setAlignmentX(Component.CENTER_ALIGNMENT);
        panelTengah.add(Box.createVerticalStrut(5));
        panelTengah.add(labelPutaran);

        panelUtama.add(panelTengah, BorderLayout.CENTER);

        // ----- Panel Bawah: tombol aksi -----
        JPanel panelTombol = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 10));
        panelTombol.setOpaque(false);

        JButton btnSpin = buatTombol("\uD83C\uDFB2 SPIN", warnaTema);
        btnSpin.addActionListener(e -> mulaiPutar());

        JButton btnReset = buatTombol("\uD83D\uDD04 RESET", new Color(149, 165, 166));
        btnReset.addActionListener(e -> resetGame());

        JButton btnKembali = buatTombol("\u2B05 Kembali ke Menu", new Color(52, 73, 94));
        btnKembali.addActionListener(e -> kembaliKeMenu());

        JButton btnKeluar = buatTombol("\u274C Keluar", new Color(192, 57, 43));
        btnKeluar.addActionListener(e -> System.exit(0));

        panelTombol.add(btnSpin);
        panelTombol.add(btnReset);
        panelTombol.add(btnKembali);
        panelTombol.add(btnKeluar);

        panelUtama.add(panelTombol, BorderLayout.SOUTH);

        add(panelUtama);
    }

    /**
     * Membuat tombol dengan gaya seragam untuk form ini.
     */
    private JButton buatTombol(String teks, Color warna) {
        JButton tombol = new JButton(teks);
        tombol.setFont(new Font("Segoe UI", Font.BOLD, 13));
        tombol.setForeground(Color.WHITE);
        tombol.setBackground(warna);
        tombol.setFocusPainted(false);
        tombol.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        tombol.setBorder(BorderFactory.createEmptyBorder(8, 14, 8, 14));
        return tombol;
    }

    /**
     * Memulai animasi putaran slot menggunakan Timer, kemudian mengevaluasi
     * hasil akhir setelah animasi selesai.
     */
    private void mulaiPutar() {
        if (timerAnimasi != null && timerAnimasi.isRunning()) {
            return;
        }

        labelHasil.setText("Memutar...");
        labelHasil.setForeground(Color.GRAY);
        langkahAnimasi = 0;

        timerAnimasi = new Timer(60, e -> {
            for (JLabel reel : labelReel) {
                reel.setText(simbolAngka[random.nextInt(simbolAngka.length)]);
            }
            langkahAnimasi++;
            if (langkahAnimasi >= 12) {
                timerAnimasi.stop();
                evaluasiHasil();
            }
        });
        timerAnimasi.start();
    }

    /**
     * Menentukan hasil akhir putaran (Jackpot/Menang/Kalah) berdasarkan
     * angka acak final pada masing-masing reel.
     */
    private void evaluasiHasil() {
        String hasil1 = simbolAngka[random.nextInt(simbolAngka.length)];
        String hasil2 = simbolAngka[random.nextInt(simbolAngka.length)];
        String hasil3 = simbolAngka[random.nextInt(simbolAngka.length)];

        labelReel[0].setText(hasil1);
        labelReel[1].setText(hasil2);
        labelReel[2].setText(hasil3);

        jumlahPutaran++;
        labelPutaran.setText("Jumlah Putaran: " + jumlahPutaran);

        if (hasil1.equals(hasil2) && hasil2.equals(hasil3)) {
            labelHasil.setText("\uD83C\uDF89 JACKPOT! Anda Menang Besar! \uD83C\uDF89");
            labelHasil.setForeground(new Color(211, 84, 0));
        } else if (hasil1.equals(hasil2) || hasil2.equals(hasil3) || hasil1.equals(hasil3)) {
            labelHasil.setText("\u2728 MENANG! Selamat! \u2728");
            labelHasil.setForeground(new Color(39, 174, 96));
        } else {
            labelHasil.setText("\uD83D\uDE22 KALAH! Coba Lagi.");
            labelHasil.setForeground(new Color(192, 57, 43));
        }
    }

    /**
     * Mengatur ulang tampilan game ke kondisi awal (reset).
     */
    private void resetGame() {
        if (timerAnimasi != null) {
            timerAnimasi.stop();
        }
        for (JLabel reel : labelReel) {
            reel.setText(simbolAngka[0]);
        }
        labelHasil.setText("Tekan SPIN untuk mulai bermain!");
        labelHasil.setForeground(warnaTemaGelap);
        jumlahPutaran = 0;
        labelPutaran.setText("Jumlah Putaran: 0");
    }

    /**
     * Menutup form ini dan menampilkan kembali Menu Utama.
     */
    private void kembaliKeMenu() {
        if (timerAnimasi != null) {
            timerAnimasi.stop();
        }
        this.dispose();
        menuUtama.setVisible(true);
    }
}

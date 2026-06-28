import javax.swing.*;
import java.awt.*;

/**
 * TechCorp - Prototipe Sistem Login Application
 * Mendesain GUI (View) dan menanamkan logika validasi keamanan
 * menggunakan Event Listener (Lambda Expression).
 */
public class LoginScreen {

    public static void main(String[] args) {

        // ===================== 1. DESAIN VIEW (GUI) =====================

        // Membuat JFrame utama dengan judul "Sistem Login Rahasia" ukuran 350x200
        JFrame frame = new JFrame("Sistem Login Rahasia");
        frame.setSize(350, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null); // posisi frame di tengah layar

        // Membuat JPanel dan mengaturnya menjadi GridLayout 3 Baris, 2 Kolom
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(3, 2, 8, 8)); // 3 baris, 2 kolom, gap antar komponen

        // Komponen baris 1: Label & input Username
        JLabel labelUsername = new JLabel("Username:");
        JTextField fieldUsername = new JTextField();

        // Komponen baris 2: Label & input Password
        JLabel labelPassword = new JLabel("Password:");
        JTextField fieldPassword = new JTextField();

        // Komponen baris 3: Label kosong (sebagai spacer) & tombol Login
        JLabel labelKosong = new JLabel("");
        JButton btnLogin = new JButton("Login");

        // Menyusun komponen secara berurutan ke dalam panel (sesuai urutan grid)
        panel.add(labelUsername);
        panel.add(fieldUsername);
        panel.add(labelPassword);
        panel.add(fieldPassword);
        panel.add(labelKosong);
        panel.add(btnLogin);

        // Memasukkan panel ke dalam frame
        frame.add(panel);

        // ================= 2. DESAIN CONTROLLER (LISTENER LAMBDA) =================

        // Menambahkan ActionListener pada tombol Login menggunakan Lambda Expression
        btnLogin.addActionListener(e -> {

            // Mengambil (Get) teks yang diketik user dari kolom username dan password
            String username = fieldUsername.getText();
            String password = fieldPassword.getText();

            // ----------------- LOGIC KEAMANAN (IF-ELSE) -----------------

            // Mengecek DUA kondisi sekaligus menggunakan operator AND (&&):
            // 1) username harus PERSIS sama dengan "admin"
            // 2) password harus PERSIS sama dengan "12345"
            // Jika SALAH SATU saja tidak cocok, maka kondisi ini otomatis false.
            if (username.equals("admin") && password.equals("12345")) {

                // Jika kedua kondisi di atas TERPENUHI (true),
                // maka user dianggap valid -> tampilkan pop-up sukses.
                JOptionPane.showMessageDialog(frame,
                        "Login Berhasil! Selamat Datang!",
                        "Sukses",
                        JOptionPane.INFORMATION_MESSAGE);

            } else {

                // Jika kondisi IF di atas TIDAK terpenuhi (username dan/atau
                // password salah), maka program masuk ke blok ELSE ini
                // dan menampilkan pop-up gagal kepada user.
                JOptionPane.showMessageDialog(frame,
                        "Login Gagal! Periksa kembali data Anda!",
                        "Gagal",
                        JOptionPane.ERROR_MESSAGE);
            }
        });

        // Menampilkan frame ke layar
        frame.setVisible(true);
    }
}
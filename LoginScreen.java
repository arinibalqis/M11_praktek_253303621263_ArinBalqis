import javax.swing.*;
import java.awt.*;

public class LoginScreen {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Sistem Login Rahasia");
        frame.setSize(350, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(3, 2, 5, 5));

        JLabel lblUsername = new JLabel("Username:");
    
        JTextField txtUsername = new JTextField();

        JLabel lblPassword = new JLabel("Password:");
        JTextField txtPassword = new JTextField();

        JLabel lblKosong = new JLabel("");

        JButton btnLogin = new JButton("Login");

        panel.add(lblUsername);
        panel.add(txtUsername);

        panel.add(lblPassword);
        panel.add(txtPassword);

        panel.add(lblKosong);
        panel.add(btnLogin);

        frame.add(panel);

        // Event Listener menggunakan Lambda Expression
        btnLogin.addActionListener(e -> {

            // Mengambil teks dari kolom username dan password
            String username = txtUsername.getText();
            String password = txtPassword.getText();

            // Jika username = "admin" DAN password = "12345"
            // maka tampilkan pesan Login Berhasil,
            // selain itu tampilkan Login Gagal.
            if (username.equals("admin") && password.equals("12345")) {
                JOptionPane.showMessageDialog(
                        frame,
                        "Login Berhasil! Selamat Datang!"
                );
            } else {
                JOptionPane.showMessageDialog(
                        frame,
                        "Login Gagal! Periksa kembali data Anda!"
                );
            }

        });

        frame.setVisible(true);
    }
}
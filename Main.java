import javax.swing.*;
import java.awt.*;

public class Main extends JFrame {

    JTextField nama, nilai1, nilai2, nilai3;
    JTextArea hasil;

    Main() {

        setTitle("Student Grade Calculator");
        setSize(420, 520);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        // Panel utama
        JPanel panel = new JPanel(new GridLayout(0, 1, 8, 8));
        panel.setBorder(
                BorderFactory.createEmptyBorder(20, 25, 15, 25)
        );

        JLabel judul = new JLabel(
                "STUDENT GRADE CALCULATOR",
                SwingConstants.CENTER
        );
        judul.setFont(new Font("Arial", Font.BOLD, 18));

        add(judul, BorderLayout.NORTH);

        // Input nama
        panel.add(new JLabel("Nama Mahasiswa"));
        nama = new JTextField();
        panel.add(nama);

        // Input nilai
        panel.add(new JLabel("Nilai Mata Kuliah 1"));
        nilai1 = new JTextField();
        panel.add(nilai1);

        panel.add(new JLabel("Nilai Mata Kuliah 2"));
        nilai2 = new JTextField();
        panel.add(nilai2);

        panel.add(new JLabel("Nilai Mata Kuliah 3"));
        nilai3 = new JTextField();
        panel.add(nilai3);

        // Tombol
        JButton hitung = new JButton("HITUNG NILAI");
        JButton reset = new JButton("RESET");

        panel.add(hitung);
        panel.add(reset);

        add(panel, BorderLayout.CENTER);

        // Area hasil
        hasil = new JTextArea();
        hasil.setEditable(false);
        hasil.setFont(new Font("Arial", Font.PLAIN, 14));

        JScrollPane scroll = new JScrollPane(hasil);
        scroll.setPreferredSize(new Dimension(380, 120));

        JLabel watermark = new JLabel(
                "Kelompok51 Shift08",
                SwingConstants.CENTER
        );

        JPanel bagianBawah = new JPanel(new BorderLayout());
        bagianBawah.add(scroll, BorderLayout.CENTER);
        bagianBawah.add(watermark, BorderLayout.SOUTH);

        add(bagianBawah, BorderLayout.SOUTH);

        // Aksi tombol
        hitung.addActionListener(e -> hitungNilai());
        reset.addActionListener(e -> resetForm());
    }

    // Method menghitung nilai
    void hitungNilai() {

        try {

            String namaMahasiswa = nama.getText().trim();

            if (namaMahasiswa.isEmpty()) {
                JOptionPane.showMessageDialog(
                        this, "Nama belum diisi!"
                );
                return;
            }

            double n1 = Double.parseDouble(nilai1.getText());
            double n2 = Double.parseDouble(nilai2.getText());
            double n3 = Double.parseDouble(nilai3.getText());

            if (n1 < 0 || n1 > 100 ||
                    n2 < 0 || n2 > 100 ||
                    n3 < 0 || n3 > 100) {

                JOptionPane.showMessageDialog(
                        this, "Nilai harus antara 0-100!"
                );
                return;
            }

            double rata = (n1 + n2 + n3) / 3;

            String predikat;

            if (rata >= 85) {
                predikat = "A";
            } else if (rata >= 75) {
                predikat = "B";
            } else if (rata >= 65) {
                predikat = "C";
            } else if (rata >= 50) {
                predikat = "D";
            } else {
                predikat = "E";
            }

            String status;

            if (rata >= 65) {
                status = "LULUS";
            } else {
                status = "TIDAK LULUS";
            }

            hasil.setText(
                    "===== HASIL PERHITUNGAN =====\n\n" +
                            "Nama      : " + namaMahasiswa + "\n" +
                            "Nilai 1   : " + n1 + "\n" +
                            "Nilai 2   : " + n2 + "\n" +
                            "Nilai 3   : " + n3 + "\n\n" +
                            "Rata-rata : " + String.format("%.2f", rata) + "\n" +
                            "Predikat  : " + predikat + "\n" +
                            "Status    : " + status
            );

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Masukkan ketiga nilai dengan angka yang benar!"
            );
        }
    }

    // Method reset
    void resetForm() {

        nama.setText("");
        nilai1.setText("");
        nilai2.setText("");
        nilai3.setText("");
        hasil.setText("");
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            Main aplikasi = new Main();
            aplikasi.setVisible(true);
        });
    }
}
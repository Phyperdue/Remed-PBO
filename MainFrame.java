import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MainFrame extends JFrame {
    private JComboBox<Film> comboFilm;
    private JLabel labelInfo;
    private JPanel panelPosterContainer;

    public MainFrame() {
        setTitle("🎬 Aplikasi Pilih Film");
        setSize(800, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(Color.DARK_GRAY);

        JPanel panelAtas = new JPanel();
        panelAtas.setBackground(Color.BLACK);
        JLabel labelJudul = new JLabel("Pilih Film Favorit Anda");
        labelJudul.setForeground(Color.WHITE);
        labelJudul.setFont(new Font("Arial", Font.BOLD, 18));
        panelAtas.add(labelJudul);

        JPanel panelTengah = new JPanel();
        panelTengah.setLayout(new BorderLayout());
        panelTengah.setBackground(Color.DARK_GRAY);
        panelTengah.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        comboFilm = new JComboBox<>(FilmManager.getDaftarFilm());
        comboFilm.insertItemAt(new Film("-- Pilih Film --", "", "", ""), 0);
        comboFilm.setSelectedIndex(0);
        comboFilm.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        JButton tombolTampil = new JButton("Tampilkan Info");
        tombolTampil.setBackground(new Color(0x4CAF50));
        tombolTampil.setForeground(Color.WHITE);
        tombolTampil.setFont(new Font("Segoe UI", Font.BOLD, 14));

        labelInfo = new JLabel("Belum ada film yang dipilih", SwingConstants.CENTER);
        labelInfo.setForeground(Color.WHITE);
        labelInfo.setFont(new Font("Segoe UI", Font.ITALIC, 14));

        JPanel panelKontrol = new JPanel();
        panelKontrol.setBackground(Color.DARK_GRAY);
        panelKontrol.add(comboFilm);
        panelKontrol.add(tombolTampil);

        panelTengah.add(panelKontrol, BorderLayout.NORTH);
        panelTengah.add(labelInfo, BorderLayout.SOUTH);

        panelPosterContainer = new JPanel();
        panelPosterContainer.setLayout(new BoxLayout(panelPosterContainer, BoxLayout.X_AXIS));
        panelPosterContainer.setBackground(Color.GRAY);

        JScrollPane scrollPane = new JScrollPane(panelPosterContainer);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_ALWAYS);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_NEVER);

        tombolTampil.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Film filmDipilih = (Film) comboFilm.getSelectedItem();

                if (filmDipilih != null && !filmDipilih.getJudul().equals("-- Pilih Film --")) {
                    tampilkanFilm(filmDipilih);
                } else {
                    labelInfo.setText("Silakan pilih film terlebih dahulu.");
                    panelPosterContainer.removeAll();
                    panelPosterContainer.revalidate();
                    panelPosterContainer.repaint();
                }
            }
        });

        add(panelAtas, BorderLayout.NORTH);
        add(panelTengah, BorderLayout.SOUTH);
        add(scrollPane, BorderLayout.CENTER);

        setVisible(true);
    }

    private void tampilkanFilm(Film film) {
        panelPosterContainer.removeAll();

        ImageIcon icon = new ImageIcon("images/" + film.getPathGambar());
        Image img = icon.getImage().getScaledInstance(200, 300, Image.SCALE_SMOOTH);
        JLabel labelGambar = new JLabel(new ImageIcon(img));
        labelGambar.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        labelInfo.setText("<html><center>"
                + "Judul: " + film.getJudul() + "<br>"
                + "Genre: " + film.getGenre() + "<br>"
                + "Tahun: " + film.getTahunRilis()
                + "</center></html>");

        for (int i = 0; i < 5; i++) {
            panelPosterContainer.add(new JLabel(new ImageIcon(img)));
        }

        panelPosterContainer.revalidate();
        panelPosterContainer.repaint();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainFrame());
    }
}
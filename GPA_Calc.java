import javax.swing.*;
import javax.swing.table.*;
import javax.swing.border.TitledBorder;

import java.awt.*;
import java.awt.event.*;
import java.io.FileWriter;
import java.io.IOException;

import com.formdev.flatlaf.FlatDarkLaf;

public class GPA_Calc extends JFrame {

    // Giriş alanları
    private JTextField txtDers, txtVize, txtFinal, txtVizeOran, txtFinalOran, txtSinifOrtalamasi;
    private JButton btnEkle, btnOrtalama;

    // Tablo ve model
    private JTable table;
    private DefaultTableModel model;

    public GPA_Calc() {

        try {
            UIManager.setLookAndFeel(new FlatDarkLaf());
        } catch (Exception ex) {
            System.err.println("FlatLaf teması yüklenemedi!");
        }

        setLayout(new BorderLayout());

        // ---------- ÜST PANEL (Giriş Alanları) ----------
        JPanel inputPanel = new JPanel(new GridLayout(4, 4, 10, 10));
        inputPanel.setBorder(BorderFactory.createTitledBorder(BorderFactory.createEtchedBorder(), "Giriş Alanları", TitledBorder.LEFT, TitledBorder.TOP, new Font("Arial", Font.BOLD, 14), Color.WHITE));

        txtDers = new JTextField();
        txtVize = new JTextField();
        txtFinal = new JTextField();
        txtVizeOran = new JTextField();
        txtFinalOran = new JTextField();
        txtSinifOrtalamasi = new JTextField();
        btnEkle = new JButton("Ekle");

        inputPanel.add(new JLabel("Ders Adı:"));
        inputPanel.add(txtDers);
        inputPanel.add(new JLabel("Vize Notu:"));
        inputPanel.add(txtVize);

        inputPanel.add(new JLabel("Final Notu:"));
        inputPanel.add(txtFinal);
        inputPanel.add(new JLabel("Vize Yüzdesi (%):"));
        inputPanel.add(txtVizeOran);

        inputPanel.add(new JLabel("Final Yüzdesi (%):"));
        inputPanel.add(txtFinalOran);
        inputPanel.add(new JLabel("Sınıf Ortalaması:"));
        inputPanel.add(txtSinifOrtalamasi);

        inputPanel.add(new JLabel(""));
        inputPanel.add(btnEkle);

        add(inputPanel, BorderLayout.NORTH);

        // ---------- ORTA PANEL (Tablo) ----------
        String[] columns = {"Ders", "Vize", "Final", "Ortalama", "Durum", "Harf Notu", "Sınıf Ort."};
        model = new DefaultTableModel(columns, 0);
        table = new JTable(model);

        table.getColumnModel().getColumn(4).setCellRenderer(new CustomCellRenderer()); // Durum
        table.getColumnModel().getColumn(5).setCellRenderer(new CustomCellRenderer()); // Harf Notu

        JScrollPane scrollPane = new JScrollPane(table);

        // Ders Bilgileri başlığı için ayrı panel
        JPanel tablePanel = new JPanel(new BorderLayout());
        tablePanel.setBorder(BorderFactory.createTitledBorder(BorderFactory.createEtchedBorder(), "Ders Bilgileri", TitledBorder.LEFT, TitledBorder.TOP, new Font("Arial", Font.BOLD, 14), Color.WHITE));
        tablePanel.add(scrollPane, BorderLayout.CENTER);

        add(tablePanel, BorderLayout.CENTER);

        // ---------- ALT PANEL ----------
        JPanel bottomPanel = new JPanel();
        btnOrtalama = new JButton("Genel Ortalamayı Göster");
        bottomPanel.add(btnOrtalama);
        add(bottomPanel, BorderLayout.SOUTH);

        // ---------- EKLE BUTONU ----------
        btnEkle.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    String ders = txtDers.getText().trim();
                    double vize = Double.parseDouble(txtVize.getText());
                    double finalNot = Double.parseDouble(txtFinal.getText());
                    double vizeYuzde = Double.parseDouble(txtVizeOran.getText());
                    double finalYuzde = Double.parseDouble(txtFinalOran.getText());
                    double sinifOrt = Double.parseDouble(txtSinifOrtalamasi.getText());

                    if (vize < 0 || vize > 100 || finalNot < 0 || finalNot > 100) {
                        JOptionPane.showMessageDialog(null, "Vize ve Final notları 0 ile 100 arasında olmalıdır!");
                        return;
                    }

                    if ((vizeYuzde + finalYuzde) != 100) {
                        JOptionPane.showMessageDialog(null, "Vize ve final yüzdeleri toplamı 100 olmalıdır!");
                        return;
                    }

                    double ortalama = (vize * vizeYuzde / 100) + (finalNot * finalYuzde / 100);
                    double gecmeEsik = sinifOrt - 3;
                    String durum = (ortalama < gecmeEsik) ? "Kaldı" : "Geçti";

                    String harf;
                    if (ortalama < gecmeEsik) {
                        harf = "FF";
                    } else if (ortalama < gecmeEsik + 5) {
                        harf = "DD";
                    } else if (ortalama < gecmeEsik + 10) {
                        harf = "DC";
                    } else if (ortalama < gecmeEsik + 15) {
                        harf = "CC";
                    } else if (ortalama < gecmeEsik + 20) {
                        harf = "CB";
                    } else if (ortalama < gecmeEsik + 25) {
                        harf = "BB";
                    } else if (ortalama < gecmeEsik + 28) {
                        harf = "BA";
                    } else {
                        harf = "AA";
                    }

                    Object[] row = {
                        ders,
                        vize,
                        finalNot,
                        String.format("%.2f", ortalama),
                        durum,
                        harf,
                        String.format("%.2f", sinifOrt)
                    };
                    model.addRow(row);

                    try (FileWriter writer = new FileWriter("ders_kayitlari.csv", true)) 
                    {
                        writer.write(String.format("%s,%.2f,%.2f,%.2f,%s,%s,%.2f\n",
                            ders, vize, finalNot, ortalama, durum, harf, sinifOrt));
                    } catch (IOException ioException) {
                        ioException.printStackTrace();
                    }


                    txtDers.setText("");
                    txtVize.setText("");
                    txtFinal.setText("");
                    txtVizeOran.setText("");
                    txtFinalOran.setText("");
                    txtSinifOrtalamasi.setText("");

                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "Lütfen tüm alanlara sayısal değer giriniz!");
                }
            }
        });

        // ---------- GENEL ORTALAMA BUTONU ----------
        btnOrtalama.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int rowCount = model.getRowCount();
                if (rowCount == 0) {
                    JOptionPane.showMessageDialog(null, "Henüz ders eklenmedi.");
                    return;
                }

                double toplam = 0;
                for (int i = 0; i < rowCount; i++) {
                    toplam += Double.parseDouble(model.getValueAt(i, 3).toString().replace(",", "."));
                }

                double genelOrtalama = toplam / rowCount;
                JOptionPane.showMessageDialog(null, "Genel Ortalama: " + String.format("%.2f", genelOrtalama));
            }
        });

        // ---------- PENCERE ----------
        setTitle("Not Hesaplama Uygulaması");
        setSize(800, 460);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private class CustomCellRenderer extends DefaultTableCellRenderer {
        @Override
        public Component getTableCellRendererComponent(JTable table, Object value,
                                                       boolean isSelected, boolean hasFocus,
                                                       int row, int column) {
            Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);

            String durum = table.getValueAt(row, 4).toString();
            String harf = table.getValueAt(row, 5).toString();

            if (column == 4) {
                c.setForeground(durum.equals("Geçti") ? new Color(0, 153, 0) : Color.RED.darker());
            } else if (column == 5) {
                c.setForeground(harf.equals("FF") ? Color.RED.darker() : new Color(0, 153, 0));
            } else {
                c.setForeground(Color.BLACK);
            }

            return c;
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new GPA_Calc());
    }
}

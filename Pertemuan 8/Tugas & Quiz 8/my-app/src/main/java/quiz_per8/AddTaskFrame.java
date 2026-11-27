package quizper8;

import javax.swing.*;
import java.awt.*;

public class AddTaskFrame extends JFrame {
    private DashboardFrame dashboardFrame;
    private JTextField txtTaskName;
    private JComboBox<String> cbCategory;
    private JComboBox<String> cbPriority;
    private JComboBox<String> cbStatus;

    public AddTaskFrame(DashboardFrame dashboardFrame) {
        this.dashboardFrame = dashboardFrame;

        setTitle("Tambah Tugas Baru");
        setSize(400, 320);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); // Hanya menutup frame ini saja
        setLocationRelativeTo(dashboardFrame);
        setResizable(false);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Judul
        JLabel lblHeader = new JLabel("Detail Tugas Baru", SwingConstants.CENTER);
        lblHeader.setFont(new Font("SansSerif", Font.BOLD, 16));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        panel.add(lblHeader, gbc);

        // Nama Tugas
        gbc.gridwidth = 1;
        gbc.gridy = 1;
        gbc.gridx = 0;
        panel.add(new JLabel("Nama Tugas:"), gbc);

        txtTaskName = new JTextField(15);
        gbc.gridx = 1;
        panel.add(txtTaskName, gbc);

        // Kategori
        gbc.gridy = 2;
        gbc.gridx = 0;
        panel.add(new JLabel("Kategori:"), gbc);

        String[] categories = {"Kuliah", "Pekerjaan", "Pribadi", "Belajar"};
        cbCategory = new JComboBox<>(categories);
        gbc.gridx = 1;
        panel.add(cbCategory, gbc);

        // Prioritas
        gbc.gridy = 3;
        gbc.gridx = 0;
        panel.add(new JLabel("Prioritas:"), gbc);

        String[] priorities = {"Tinggi", "Sedang", "Rendah"};
        cbPriority = new JComboBox<>(priorities);
        gbc.gridx = 1;
        panel.add(cbPriority, gbc);

        // Status
        gbc.gridy = 4;
        gbc.gridx = 0;
        panel.add(new JLabel("Status:"), gbc);

        String[] statuses = {"Belum Mulai", "Proses", "Selesai"};
        cbStatus = new JComboBox<>(statuses);
        gbc.gridx = 1;
        panel.add(cbStatus, gbc);

        // Panel Tombol
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnCancel = new JButton("Batal");
        JButton btnSave = new JButton("Simpan");
        btnSave.setBackground(new Color(59, 130, 246));
        btnSave.setForeground(Color.WHITE);

        btnCancel.addActionListener(e -> this.dispose());

        btnSave.addActionListener(e -> {
            String name = txtTaskName.getText().trim();
            if (name.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Nama tugas harus diisi!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            String category = (String) cbCategory.getSelectedItem();
            String priority = (String) cbPriority.getSelectedItem();
            String status = (String) cbStatus.getSelectedItem();

            // Kirim data ke DashboardFrame
            dashboardFrame.addTaskToTable(name, category, priority, status);
            this.dispose(); // Tutup form setelah disimpan
        });

        btnPanel.add(btnCancel);
        btnPanel.add(btnSave);

        gbc.gridy = 5;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        panel.add(btnPanel, gbc);

        add(panel);
    }
}
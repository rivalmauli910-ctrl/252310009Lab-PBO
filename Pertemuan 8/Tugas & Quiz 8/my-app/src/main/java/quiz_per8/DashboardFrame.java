package quizper8;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class DashboardFrame extends JFrame {
    private DefaultTableModel tableModel;
    private JTable taskTable;

    public DashboardFrame(String username) {
        setTitle("Dashboard - Manajemen Tugas");
        setSize(650, 420);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Layout Utama
        setLayout(new BorderLayout(10, 10));

        // --- PANEL ATAS (Header) ---
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 5, 15));

        JLabel lblWelcome = new JLabel("Halo, " + username + "! Berikut daftar tugasmu:");
        lblWelcome.setFont(new Font("SansSerif", Font.BOLD, 15));
        topPanel.add(lblWelcome, BorderLayout.WEST);

        JButton btnLogout = new JButton("Logout");
        btnLogout.addActionListener(e -> {
            new LoginFrame().setVisible(true);
            this.dispose();
        });
        topPanel.add(btnLogout, BorderLayout.EAST);

        add(topPanel, BorderLayout.NORTH);

        // --- PANEL TENGAH (Tabel Tugas) ---
        String[] columns = {"Nama Tugas", "Kategori", "Prioritas", "Status"};
        tableModel = new DefaultTableModel(columns, 0);
        
        // Data contoh awal
        tableModel.addRow(new Object[]{"Membuat Project Maven", "Kuliah", "Tinggi", "Selesai"});
        tableModel.addRow(new Object[]{"Belajar Java Swing UI", "Belajar", "Sedang", "Proses"});

        taskTable = new JTable(tableModel);
        taskTable.setRowHeight(25);
        JScrollPane scrollPane = new JScrollPane(taskTable);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(0, 15, 0, 15));
        add(scrollPane, BorderLayout.CENTER);

        // --- PANEL BAWAH (Tombol Aksi) ---
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 15));

        JButton btnDelete = new JButton("Hapus Tugas Terpilih");
        btnDelete.setBackground(new Color(239, 68, 68));
        btnDelete.setForeground(Color.WHITE);
        btnDelete.addActionListener(e -> {
            int selectedRow = taskTable.getSelectedRow();
            if (selectedRow != -1) {
                tableModel.removeRow(selectedRow);
            } else {
                JOptionPane.showMessageDialog(this, "Pilih baris tugas yang ingin dihapus terlebih dahulu.");
            }
        });

        JButton btnAdd = new JButton("+ Tambah Tugas Baru");
        btnAdd.setBackground(new Color(34, 197, 94));
        btnAdd.setForeground(Color.WHITE);
        btnAdd.setFont(new Font("SansSerif", Font.BOLD, 12));
        btnAdd.addActionListener(e -> {
            // Membuka Frame 3 (Form Tambah Tugas) dengan mengirim referensi Dashboard ini
            new AddTaskFrame(this).setVisible(true);
        });

        bottomPanel.add(btnDelete);
        bottomPanel.add(btnAdd);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    // Method publik agar AddTaskFrame bisa menambahkan data ke tabel ini
    public void addTaskToTable(String name, String category, String priority, String status) {
        tableModel.addRow(new Object[]{name, category, priority, status});
    }
}
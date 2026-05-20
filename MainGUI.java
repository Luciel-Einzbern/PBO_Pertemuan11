package databaseMahasiswa;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Locale;

public class MainGUI implements ActionListener {
    
	JFrame frame;
	JTextField nimTF, namaTF, alamatTF, matkulTF, nilaiAbsenTF, nilaiTugas1TF, 
			   nilaiUTSTF, nilaiTugas2TF, nilaiUASTF, nilaiAkhirTF;
	JLabel nimLBL, namaLBL, alamatLBL, matkulLBL, nilaiAbsenLBL, nilaiTugas1LBL, 
		   nilaiUTSLBL, nilaiTugas2LBL, nilaiUASLBL, nilaiAkhirLBL;
	JButton hitungBT, simpanBT, hapusBT;
	JTable table;
	DefaultTableModel tableModel;
	
	DataArrayList dataList;
	
	MainGUI() {
	    dataList = new DataArrayList();
	
	    frame = new JFrame("Program Database Mahasiswa");
	    frame.setSize(700, 520);
	    frame.setResizable(false);
	    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	    frame.setLayout(null); 
	    frame.setLocationRelativeTo(null);
	
	    nimLBL = new JLabel("NIM");
	    nimLBL.setBounds(30, 30, 100, 25);
	    frame.add(nimLBL); 
	    nimTF = new JTextField();
	    nimTF.setBounds(120, 30, 150, 25);
	    frame.add(nimTF);
	
	    namaLBL = new JLabel("Nama");
	    namaLBL.setBounds(30, 70, 100, 25);
	    frame.add(namaLBL);
	    namaTF = new JTextField();
	    namaTF.setBounds(120, 70, 150, 25);
	    frame.add(namaTF);
	
	    alamatLBL = new JLabel("Alamat");
	    alamatLBL.setBounds(30, 110, 100, 25);
	    frame.add(alamatLBL);
	    alamatTF = new JTextField();
	    alamatTF.setBounds(120, 110, 150, 25);
	    frame.add(alamatTF);
	
	    matkulLBL = new JLabel("Mata Kuliah");
	    matkulLBL.setBounds(30, 150, 100, 25);
	    frame.add(matkulLBL);
	    matkulTF = new JTextField();
	    matkulTF.setBounds(120, 150, 150, 25);
	    frame.add(matkulTF);
	
	    nilaiAbsenLBL = new JLabel("Absen [10%]");
	    nilaiAbsenLBL.setBounds(320, 30, 100, 25);
	    frame.add(nilaiAbsenLBL);
	    nilaiAbsenTF = new JTextField();
	    nilaiAbsenTF.setBounds(430, 30, 150, 25);
	    frame.add(nilaiAbsenTF);
	
	    nilaiTugas1LBL = new JLabel("Tugas 1 [15%]");
	    nilaiTugas1LBL.setBounds(320, 70, 100, 25);
	    frame.add(nilaiTugas1LBL);
	    nilaiTugas1TF = new JTextField();
	    nilaiTugas1TF.setBounds(430, 70, 150, 25);
	    frame.add(nilaiTugas1TF);
	
	    nilaiUTSLBL = new JLabel("UTS [25%]");
	    nilaiUTSLBL.setBounds(320, 110, 120, 25);
	    frame.add(nilaiUTSLBL);
	    nilaiUTSTF = new JTextField();
	    nilaiUTSTF.setBounds(430, 110, 150, 25);
	    frame.add(nilaiUTSTF);
	
	    nilaiTugas2LBL = new JLabel("Tugas 2 [15%]");
	    nilaiTugas2LBL.setBounds(320, 150, 100, 25);
	    frame.add(nilaiTugas2LBL);
	    nilaiTugas2TF = new JTextField();
	    nilaiTugas2TF.setBounds(430, 150, 150, 25);
	    frame.add(nilaiTugas2TF);
	
	    nilaiUASLBL = new JLabel("UAS [35%]");
	    nilaiUASLBL.setBounds(320, 190, 100, 25);
	    frame.add(nilaiUASLBL);
	    nilaiUASTF = new JTextField();
	    nilaiUASTF.setBounds(430, 190, 150, 25);
	    frame.add(nilaiUASTF);
	
	    nilaiAkhirLBL = new JLabel("Nilai Akhir");
	    nilaiAkhirLBL.setBounds(320, 230, 100, 25);
	    frame.add(nilaiAkhirLBL);
	    nilaiAkhirTF = new JTextField();
	    nilaiAkhirTF.setBounds(430, 230, 150, 25);
	    nilaiAkhirTF.setEditable(false); 
	    frame.add(nilaiAkhirTF);
	
	    hitungBT = new JButton("Hitung");
	    hitungBT.setBounds(80, 270, 90, 25);
	    hitungBT.addActionListener(this);
	    hitungBT.setFocusable(false);
	    frame.add(hitungBT);
	
	    simpanBT = new JButton("Simpan");
	    simpanBT.setBounds(180, 270, 90, 25);
	    simpanBT.addActionListener(this); 
	    simpanBT.setFocusable(false);
	    frame.add(simpanBT);
	
	    hapusBT = new JButton("Hapus");
	    hapusBT.setBounds(280, 270, 90, 25);
	    hapusBT.addActionListener(this);
	    hapusBT.setFocusable(false);
	    frame.add(hapusBT);
	
	    String[] columns = {"NIM", "Nama", "Alamat", "Mata Kuliah", "Nilai Akhir"};
	    tableModel = new DefaultTableModel(columns, 0);
	    table = new JTable(tableModel);
	    JScrollPane scrollPane = new JScrollPane(table);
	    scrollPane.setBounds(30, 320, 620, 130);
	    frame.add(scrollPane);
	    
	    frame.setVisible(true);
    }
    
    public static void main(String[] args) { new MainGUI(); }

    @Override
    public void actionPerformed(ActionEvent event) {
        
        if (event.getSource() == hitungBT) {
            try {
                double n1 = Double.parseDouble(nilaiAbsenTF.getText());
                double n2 = Double.parseDouble(nilaiTugas1TF.getText());
                double n3 = Double.parseDouble(nilaiUTSTF.getText());
                double n4 = Double.parseDouble(nilaiTugas2TF.getText());
                double n5 = Double.parseDouble(nilaiUASTF.getText());

                double hasilAkhir = (n1 * 0.10) + (n2 * 0.15) + (n3 * 0.25) + (n4 * 0.15) + (n5 * 0.35);
                
                nilaiAkhirTF.setText(String.format(Locale.US, "%.2f", hasilAkhir));

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "Pastikan semua kolom nilai diisi dengan angka!", 
                								 "Error", JOptionPane.ERROR_MESSAGE);
            }
        } 
        
        if (event.getSource() == simpanBT) {
            
            if (nilaiAkhirTF.getText().isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Klik tombol 'Hitung' sebelum menyimpan data!", 
                								 "Peringatan", JOptionPane.WARNING_MESSAGE);
                return; 
            }

            try {
                double hasilAkhir = Double.parseDouble(nilaiAkhirTF.getText());

                Mahasiswa mhs = new Mahasiswa(
                        nimTF.getText(),
                        namaTF.getText(),
                        alamatTF.getText(),
                        matkulTF.getText(),
                        hasilAkhir
                );
                dataList.tambahData(mhs);

                refreshTable();
                kosongkanForm();

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame, "Terjadi kesalahan saat menyimpan data.", 
                								 "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
        
        if (event.getSource() == hapusBT) {
            int selectedRow = table.getSelectedRow();
            if (selectedRow >= 0) {
                dataList.hapusData(selectedRow);
                refreshTable();
            } else {
                JOptionPane.showMessageDialog(frame, "Pilih baris pada tabel untuk menghapus data.");
            }
        }
    }

    private void refreshTable() {
        tableModel.setRowCount(0); 
        for (Mahasiswa m : dataList.getList()) {
            Object[] rowData = {
                    m.getNim(),
                    m.getNama(),
                    m.getAlamat(),
                    m.getMataKuliah(),
                    String.format(Locale.US, "%.2f", m.getNilaiAkhir())
            };
            tableModel.addRow(rowData);
        }
    }

    private void kosongkanForm() {
        nimTF.setText("");
        namaTF.setText("");
        alamatTF.setText("");
        matkulTF.setText("");
        nilaiAbsenTF.setText("");
        nilaiTugas1TF.setText("");
        nilaiUTSTF.setText("");
        nilaiTugas2TF.setText("");
        nilaiUASTF.setText("");
        nilaiAkhirTF.setText(""); 
    }
}
package ui;
public class FrmSinhVien extends javax.swing.JFrame {
private static final java.util.logging.Logger logger =
            java.util.logging.Logger.getLogger(FrmSinhVien.class.getName());
private final dao.SinhVienDAO sinhVienDAO = new dao.SinhVienDAO();
public FrmSinhVien() {
        initComponents();
        setLocationRelativeTo(null);
        loadMaLop();
        loadTable("");
    }
@SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        txtMaSV = new javax.swing.JTextField();
        txtHoTen = new javax.swing.JTextField();
        txtNgaySinh = new javax.swing.JTextField();
        txtDiaChi = new javax.swing.JTextField();
        txtEmail = new javax.swing.JTextField();
        txtTimKiem = new javax.swing.JTextField();
        cboGioiTinh = new javax.swing.JComboBox<>();
        cboMaLop = new javax.swing.JComboBox<>();
        btnThem = new javax.swing.JButton();
        btnSua = new javax.swing.JButton();
        btnXoa = new javax.swing.JButton();
        btnTimKiem = new javax.swing.JButton();
        btnLamMoi = new javax.swing.JButton();
        btnMoMonHoc = new javax.swing.JButton();
        btnMoDiem = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblSinhVien = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        cboGioiTinh.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "nam", "nữ" }));

        cboMaLop.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        btnThem.setText("Thêm");
        btnThem.addActionListener(this::btnThemActionPerformed);

        btnSua.setText("Sửa");
        btnSua.addActionListener(this::btnSuaActionPerformed);

        btnXoa.setText("Xóa");
        btnXoa.addActionListener(this::btnXoaActionPerformed);

        btnTimKiem.setText("Tìm Kiếm");
        btnTimKiem.addActionListener(this::btnTimKiemActionPerformed);

        btnLamMoi.setText("Làm Mới");
        btnLamMoi.addActionListener(this::btnLamMoiActionPerformed);

        btnMoMonHoc.setText("Mở Môn Học");

        btnMoDiem.setText("Mở Điểm");

        tblSinhVien.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null}
            },
            new String [] {
                "Mã SV", "Họ Tên", "Ngày Sinh", "Giới Tính", "Địa chỉ", "Email", "Mã Lớp"
            }
        ));
        tblSinhVien.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblSinhVienMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblSinhVien);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(txtMaSV, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(txtHoTen, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtNgaySinh, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtDiaChi, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtEmail, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(txtTimKiem, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(cboGioiTinh, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(cboMaLop, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnThem)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnSua)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnXoa)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnTimKiem)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnLamMoi)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnMoMonHoc)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnMoDiem)))
                .addGap(0, 0, Short.MAX_VALUE))
            .addComponent(jScrollPane1)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtMaSV, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtHoTen, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtNgaySinh, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtDiaChi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtEmail, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtTimKiem, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cboGioiTinh, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cboMaLop, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnThem)
                    .addComponent(btnSua)
                    .addComponent(btnXoa)
                    .addComponent(btnTimKiem)
                    .addComponent(btnLamMoi)
                    .addComponent(btnMoMonHoc)
                    .addComponent(btnMoDiem))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 275, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnThemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnThemActionPerformed
// 1. Lấy dữ liệu từ các ô nhập trên form (đổi lại tên biến txt.../cbo... nếu form bạn đặt tên khác)
    String maSV = txtMaSV.getText().trim();
    String hoTen = txtHoTen.getText().trim();
    String ngaySinh = txtNgaySinh.getText().trim();
    String gioiTinh = cboGioiTinh.getSelectedItem() != null ? cboGioiTinh.getSelectedItem().toString().trim() : "";
    String diaChi = txtDiaChi.getText().trim();
    String email = txtEmail.getText().trim();
    String maLop = cboMaLop.getSelectedItem() != null ? cboMaLop.getSelectedItem().toString().trim() : "";

    // 2. Kiểm tra dữ liệu bắt buộc
    if (maSV.isEmpty() || hoTen.isEmpty()) {
        javax.swing.JOptionPane.showMessageDialog(this, "Vui lòng nhập đầy đủ Mã SV và Họ Tên!");
        txtMaSV.requestFocus();
        return;
    }

    if (maLop.isEmpty()) {
        javax.swing.JOptionPane.showMessageDialog(this, "Vui lòng chọn Mã Lớp!");
        return;
    }

    // 3. Gọi DAO để lưu vào SQL Server
    // Lưu ý: Đổi tên hàm/tham số sinhVienDAO.insert(...) cho khớp với phương thức trong SinhVienDAO.java của bạn
    boolean isInserted = sinhVienDAO.insert(maSV, hoTen, ngaySinh, gioiTinh, diaChi, email, maLop);

    if (isInserted) {
        javax.swing.JOptionPane.showMessageDialog(this, "Thêm sinh viên thành công!");
        loadTable("");
        clearForm();
    } else {
        javax.swing.JOptionPane.showMessageDialog(
                this,
                "Thêm sinh viên thất bại! Kiểm tra trùng Mã SV, định dạng Ngày Sinh (yyyy-MM-dd) hoặc Mã Lớp."
        );
    }
    }//GEN-LAST:event_btnThemActionPerformed

    private void btnSuaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSuaActionPerformed
String maSV = txtMaSV.getText().trim();
    if (maSV.isEmpty()) {
        javax.swing.JOptionPane.showMessageDialog(this, "Hãy chọn một sinh viên trên bảng để sửa!");
        return;
    }

    boolean ok = dao.update(
            maSV,
            txtHoTen.getText().trim(),
            txtNgaySinh.getText().trim(),
            cboGioiTinh.getSelectedItem().toString(),
            txtDiaChi.getText().trim(),
            txtEmail.getText().trim(),
            cboMaLop.getSelectedItem().toString()
    );

    if (ok) {
        javax.swing.JOptionPane.showMessageDialog(this, "Cập nhật thông tin thành công!");
        clearForm();
        loadTable("");
    } else {
        javax.swing.JOptionPane.showMessageDialog(this, "Cập nhật thất bại! Kiểm tra lại dữ liệu nhập.");
    }

    }//GEN-LAST:event_btnSuaActionPerformed

    private void btnXoaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnXoaActionPerformed
    String maSV = txtMaSV.getText().trim();
    if (maSV.isEmpty()) {
        javax.swing.JOptionPane.showMessageDialog(this, "Hãy chọn một sinh viên trên bảng để xóa!");
        return;
    }

    int chon = javax.swing.JOptionPane.showConfirmDialog(
            this,
            "Bạn có chắc muốn xóa sinh viên có mã " + maSV + " không?",
            "Xác nhận xóa",
            javax.swing.JOptionPane.YES_NO_OPTION
    );

    if (chon == javax.swing.JOptionPane.YES_OPTION) {
        if (dao.delete(maSV)) {
            javax.swing.JOptionPane.showMessageDialog(this, "Xóa sinh viên thành công!");
            clearForm();
            loadTable("");
        } else {
            javax.swing.JOptionPane.showMessageDialog(this, "Không thể xóa! Sinh viên này có thể đang có điểm trong bảng Diem.");
        }
    }
    }//GEN-LAST:event_btnXoaActionPerformed

    private void btnTimKiemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTimKiemActionPerformed
    loadTable(txtTimKiem.getText());
    }//GEN-LAST:event_btnTimKiemActionPerformed

    private void btnLamMoiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLamMoiActionPerformed
    clearForm();
    loadTable("");
    }//GEN-LAST:event_btnLamMoiActionPerformed

    private void tblSinhVienMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblSinhVienMouseClicked
    int row = tblSinhVien.getSelectedRow();
    if (row >= 0) {
        javax.swing.table.DefaultTableModel model = (javax.swing.table.DefaultTableModel) tblSinhVien.getModel();
        txtMaSV.setText(model.getValueAt(row, 0).toString());
        txtHoTen.setText(model.getValueAt(row, 1).toString());
        txtNgaySinh.setText(model.getValueAt(row, 2).toString());
        cboGioiTinh.setSelectedItem(model.getValueAt(row, 3).toString());
        txtDiaChi.setText(model.getValueAt(row, 4) != null ? model.getValueAt(row, 4).toString() : "");
        txtEmail.setText(model.getValueAt(row, 5) != null ? model.getValueAt(row, 5).toString() : "");
        cboMaLop.setSelectedItem(model.getValueAt(row, 6).toString());

        // Khóa ô Mã SV khi đang sửa để tránh đổi nhầm khóa chính
        txtMaSV.setEditable(false);
    }
    }//GEN-LAST:event_tblSinhVienMouseClicked
private final dao.SinhVienDAO dao = new dao.SinhVienDAO();

private void loadMaLop() {
    cboMaLop.removeAllItems();
    for (String maLop : dao.getAllMaLop()) {
        cboMaLop.addItem(maLop);
    }
}

private void loadTable(String keyword) {
    javax.swing.table.DefaultTableModel model = (javax.swing.table.DefaultTableModel) tblSinhVien.getModel();
    model.setRowCount(0);
    for (Object[] row : dao.search(keyword)) {
        model.addRow(row);
    }
}

private void clearForm() {
    txtMaSV.setText("");
    txtHoTen.setText("");
    txtNgaySinh.setText("");
    txtDiaChi.setText("");
    txtEmail.setText("");
    txtTimKiem.setText("");
    txtMaSV.setEditable(true);
    if (cboGioiTinh.getItemCount() > 0) cboGioiTinh.setSelectedIndex(0);
    if (cboMaLop.getItemCount() > 0) cboMaLop.setSelectedIndex(0);
}
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new FrmSinhVien().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnLamMoi;
    private javax.swing.JButton btnMoDiem;
    private javax.swing.JButton btnMoMonHoc;
    private javax.swing.JButton btnSua;
    private javax.swing.JButton btnThem;
    private javax.swing.JButton btnTimKiem;
    private javax.swing.JButton btnXoa;
    private javax.swing.JComboBox<String> cboGioiTinh;
    private javax.swing.JComboBox<String> cboMaLop;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tblSinhVien;
    private javax.swing.JTextField txtDiaChi;
    private javax.swing.JTextField txtEmail;
    private javax.swing.JTextField txtHoTen;
    private javax.swing.JTextField txtMaSV;
    private javax.swing.JTextField txtNgaySinh;
    private javax.swing.JTextField txtTimKiem;
    // End of variables declaration//GEN-END:variables
}

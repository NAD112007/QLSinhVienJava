package ui;
public class FrmDiem extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FrmDiem.class.getName());
    public FrmDiem() {
        initComponents();
        setLocationRelativeTo(null);
        loadComboData();
        loadTableDiem("");
    }
@SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        MaSV = new javax.swing.JComboBox<>();
        cboMaMH = new javax.swing.JComboBox<>();
        txtDiemQT = new javax.swing.JTextField();
        txtDiemThi = new javax.swing.JTextField();
        txtTimKiem = new javax.swing.JTextField();
        btnThem = new javax.swing.JButton();
        btnSua = new javax.swing.JButton();
        btnXoa = new javax.swing.JButton();
        btnTimKiem = new javax.swing.JButton();
        btnLamMoi = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblDiem = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        MaSV.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        cboMaMH.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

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

        tblDiem.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Mã SV", "Mã MH", "Điểm QT", "Điểm Thi"
            }
        ));
        tblDiem.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblDiemMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblDiem);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(MaSV, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(cboMaMH, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtDiemQT, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnThem))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtDiemThi, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnSua))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(btnXoa)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnTimKiem)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnLamMoi))
                            .addComponent(txtTimKiem, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(9, Short.MAX_VALUE))
            .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(MaSV, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cboMaMH, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtDiemQT, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtDiemThi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtTimKiem, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnThem)
                    .addComponent(btnSua)
                    .addComponent(btnXoa)
                    .addComponent(btnTimKiem)
                    .addComponent(btnLamMoi))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 275, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void tblDiemMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblDiemMouseClicked
int row = tblDiem.getSelectedRow();
if (row >= 0) {
    MaSV.setSelectedItem(tblDiem.getValueAt(row, 0).toString());
    cboMaMH.setSelectedItem(tblDiem.getValueAt(row, 1).toString());
    txtDiemQT.setText(tblDiem.getValueAt(row, 2).toString());
    if (tblDiem.getColumnCount() > 3 && tblDiem.getValueAt(row, 3) != null) {
        txtDiemThi.setText(tblDiem.getValueAt(row, 3).toString());
    }
    MaSV.setEnabled(false);
    cboMaMH.setEnabled(false);
}
    }//GEN-LAST:event_tblDiemMouseClicked

    private void btnThemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnThemActionPerformed
if (MaSV.getSelectedItem() == null || cboMaMH.getSelectedItem() == null) {
    javax.swing.JOptionPane.showMessageDialog(this, "Vui lòng chọn Mã SV và Mã MH!");
    return;
}
String maSV = MaSV.getSelectedItem().toString();
String maMH = cboMaMH.getSelectedItem().toString();

Double diemQT = null;
Double diemThi = null;
try {
    String qtStr = txtDiemQT.getText().trim();
    String thiStr = txtDiemThi.getText().trim();
    if (!qtStr.isEmpty()) {
        diemQT = Double.parseDouble(qtStr);
    }
    if (!thiStr.isEmpty()) {
        diemThi = Double.parseDouble(thiStr);
    }
} catch (NumberFormatException e) {
    javax.swing.JOptionPane.showMessageDialog(this, "Điểm phải là số hợp lệ (0 - 10)!");
    return;
}

if ((diemQT != null && (diemQT < 0 || diemQT > 10)) || (diemThi != null && (diemThi < 0 || diemThi > 10))) {
    javax.swing.JOptionPane.showMessageDialog(this, "Điểm phải nằm trong khoảng 0 đến 10!");
    return;
}

if (diemDAO.insert(maSV, maMH, diemQT, diemThi)) {
    javax.swing.JOptionPane.showMessageDialog(this, "Thêm điểm thành công!");
    loadTableDiem("");
    clearFormDiem();
} else {
    javax.swing.JOptionPane.showMessageDialog(this, "Thêm điểm thất bại (kiểm tra trùng mã hoặc khóa ngoại)!");
}
    }//GEN-LAST:event_btnThemActionPerformed

    private void btnSuaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSuaActionPerformed
if (MaSV.getSelectedItem() == null || cboMaMH.getSelectedItem() == null) {
    javax.swing.JOptionPane.showMessageDialog(this, "Hãy chọn bản ghi điểm cần sửa!");
    return;
}
String maSV = MaSV.getSelectedItem().toString();
String maMH = cboMaMH.getSelectedItem().toString();

Double diemQT = null;
Double diemThi = null;
try {
    String qtStr = txtDiemQT.getText().trim();
    String thiStr = txtDiemThi.getText().trim();
    if (!qtStr.isEmpty()) diemQT = Double.parseDouble(qtStr);
    if (!thiStr.isEmpty()) diemThi = Double.parseDouble(thiStr);
} catch (NumberFormatException e) {
    javax.swing.JOptionPane.showMessageDialog(this, "Điểm QT / Điểm Thi phải là số hợp lệ!");
    return;
}

if ((diemQT != null && (diemQT < 0 || diemQT > 10)) || (diemThi != null && (diemThi < 0 || diemThi > 10))) {
    javax.swing.JOptionPane.showMessageDialog(this, "Điểm phải nằm trong khoảng 0 đến 10!");
    return;
}

if (diemDAO.update(maSV, maMH, diemQT, diemThi)) {
    javax.swing.JOptionPane.showMessageDialog(this, "Cập nhật điểm thành công!");
    loadTableDiem("");
    clearFormDiem();
} else {
    javax.swing.JOptionPane.showMessageDialog(this, "Cập nhật điểm thất bại!");}
    }//GEN-LAST:event_btnSuaActionPerformed

    private void btnXoaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnXoaActionPerformed
    if (MaSV.getSelectedItem() == null || cboMaMH.getSelectedItem() == null) {
    javax.swing.JOptionPane.showMessageDialog(this, "Hãy chọn bản ghi điểm cần xóa!");
    return;
}
String maSV = MaSV.getSelectedItem().toString();
String maMH = cboMaMH.getSelectedItem().toString();

int confirm = javax.swing.JOptionPane.showConfirmDialog(
        this,
        "Xóa điểm của SV [" + maSV + "] - Môn [" + maMH + "]?",
        "Xác nhận xóa",
        javax.swing.JOptionPane.YES_NO_OPTION
);

if (confirm == javax.swing.JOptionPane.YES_OPTION) {
    if (diemDAO.delete(maSV, maMH)) {
        javax.swing.JOptionPane.showMessageDialog(this, "Xóa điểm thành công!");
        loadTableDiem("");
        clearFormDiem();
    } else {
        javax.swing.JOptionPane.showMessageDialog(this, "Xóa điểm thất bại!");
    }
}
    }//GEN-LAST:event_btnXoaActionPerformed

    private void btnTimKiemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTimKiemActionPerformed
    loadTableDiem(txtTimKiem.getText().trim());
    }//GEN-LAST:event_btnTimKiemActionPerformed

    private void btnLamMoiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLamMoiActionPerformed
    clearFormDiem();
    loadTableDiem("");
    }//GEN-LAST:event_btnLamMoiActionPerformed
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
        java.awt.EventQueue.invokeLater(() -> new FrmDiem().setVisible(true));
    }
    private final dao.DiemDAO diemDAO = new dao.DiemDAO();

    private void loadComboData() {
        MaSV.removeAllItems();
        for (String maSV : diemDAO.getAllMaSV()) {
            MaSV.addItem(maSV);
        }

        cboMaMH.removeAllItems();
        for (String maMH : diemDAO.getAllMaMH()) {
            cboMaMH.addItem(maMH);
        }
    }

    private void loadTableDiem(String keyword) {
        javax.swing.table.DefaultTableModel model = (javax.swing.table.DefaultTableModel) tblDiem.getModel();
        model.setRowCount(0);
        for (Object[] row : diemDAO.search(keyword)) {
            model.addRow(row);
        }
    }

    private void clearFormDiem() {
        txtDiemQT.setText("");
        txtDiemThi.setText("");
        txtTimKiem.setText("");
        MaSV.setEnabled(true);
        cboMaMH.setEnabled(true);
        if (MaSV.getItemCount() > 0) MaSV.setSelectedIndex(0);
        if (cboMaMH.getItemCount() > 0) cboMaMH.setSelectedIndex(0);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<String> MaSV;
    private javax.swing.JButton btnLamMoi;
    private javax.swing.JButton btnSua;
    private javax.swing.JButton btnThem;
    private javax.swing.JButton btnTimKiem;
    private javax.swing.JButton btnXoa;
    private javax.swing.JComboBox<String> cboMaMH;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tblDiem;
    private javax.swing.JTextField txtDiemQT;
    private javax.swing.JTextField txtDiemThi;
    private javax.swing.JTextField txtTimKiem;
    // End of variables declaration//GEN-END:variables
}

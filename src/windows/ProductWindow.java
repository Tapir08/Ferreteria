package windows;

import java.awt.Image;
import java.awt.Toolkit;
import java.sql.Connection;
import javax.swing.table.DefaultTableModel;
import java.sql.SQLException;
import connections.Connect;
import java.awt.Font;
import java.sql.Statement;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;

public class ProductWindow extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(ProductWindow.class.getName());

    public ProductWindow() {
        initComponents();
        setLocationRelativeTo(null);
        setResizable(false);
        Image icon = Toolkit.getDefaultToolkit().getImage(getClass().getResource("/img/icono.png"));
        setIconImage(icon);
        showProducts();
    }

    public void showProducts() {
        String sql = "SELECT p.id_producto, p.nombre, p.descripcion,p.precio,p.existencia, c.nombre_categoria, p.fecha_ingreso"
                + " from productos p join categorias c on p.id_categoria = c.id_categoria ORDER BY p.id_producto";

        DefaultTableModel model = new DefaultTableModel(
                new Object[][]{},
                new String[]{"ID", "Nombre", "Descripcion", "Precio", "Existencia", "Categoria", "Ingreso"}
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table1.setModel(model);
        table1.setAutoCreateRowSorter(true);

        table1.getTableHeader().setFont(new Font("Arial", Font.BOLD, 13));

        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);
        table1.getColumnModel().getColumn(0).setCellRenderer(centerRenderer);

        for (int f = 0; f < table1.getColumnCount(); f++) {
            table1.getColumnModel().getColumn(f).setResizable(true);
        }

        try (Connection conn = Connect.getConnection(); Statement query = conn.createStatement(); ResultSet res = query.executeQuery(sql)) {

            while (res.next()) {
                String data[] = {
                    res.getString("ID_PRODUCTO"),
                    res.getString("NOMBRE"),
                    res.getString("DESCRIPCION"),
                    res.getString("PRECIO"),
                    res.getString("EXISTENCIA"),
                    res.getString("NOMBRE_CATEGORIA"),
                    res.getString("FECHA_INGRESO")

                };
                model.addRow(data);

            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error al cargar productos:\n" + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void searchProduct(String sql, String param) {
        DefaultTableModel model = (DefaultTableModel) table1.getModel();
        model.setRowCount(0);

        try (
                Connection conn = Connect.getConnection(); PreparedStatement ps = conn.prepareStatement(sql);) {

            ps.setString(1, param);

            try (ResultSet res = ps.executeQuery()) {
                while (res.next()) {
                    String[] data = {
                        res.getString("ID_PRODUCTO"),
                        res.getString("NOMBRE"),
                        res.getString("DESCRIPCION"),
                        res.getString("PRECIO"),
                        res.getString("EXISTENCIA"),
                        res.getString("NOMBRE_CATEGORIA"),
                        res.getString("FECHA_INGRESO")
                    };
                    model.addRow(data);

                }

                if (model.getRowCount() == 0) {
                    JOptionPane.showMessageDialog(this, "Producto no existe!", "Resultado", JOptionPane.INFORMATION_MESSAGE);
                }

            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error al cargar productos:\n" + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);

        }

    }

   public void searchId(){
        String idProduct = t_id.getText();
        
        if(idProduct.isEmpty()){
            JOptionPane.showMessageDialog(this, "Ingrese ID del producto!", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        searchProduct("SELECT p.id_producto, p.nombre, p.descripcion,p.precio,p.existencia, c.nombre_categoria, p.fecha_ingreso"
                + " from productos p join categorias c on p.id_categoria = c.id_categoria where p.id_producto=?", idProduct);
    } 
   
public void searchCategory(){
        String categoryName = t_category.getText();
        
        if(categoryName.isEmpty()){
            JOptionPane.showMessageDialog(this, "Debe ingresar nombre de categoria", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
         searchProduct("SELECT p.id_producto, p.nombre, p.descripcion,p.precio,p.existencia, c.nombre_categoria, p.fecha_ingreso"
                + " from productos p join categorias c on p.id_categoria = c.id_categoria where c.nombre_categoria LIKE ?", "%"+categoryName+"%");
    }
    

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        l_logo = new javax.swing.JLabel();
        b_manage = new javax.swing.JButton();
        b_search = new javax.swing.JButton();
        t_category = new javax.swing.JTextField();
        t_id = new javax.swing.JTextField();
        l_Category = new javax.swing.JLabel();
        l_ProductId = new javax.swing.JLabel();
        b_back = new javax.swing.JButton();
        b_exit = new javax.swing.JButton();
        b_refresh = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jscrollpane = new javax.swing.JScrollPane();
        table1 = new javax.swing.JTable();
        l_bg = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Modulo de Productos");
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        l_logo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/table.png"))); // NOI18N
        getContentPane().add(l_logo, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 70, 70));

        b_manage.setBackground(new java.awt.Color(102, 255, 102));
        b_manage.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        b_manage.setForeground(new java.awt.Color(0, 0, 0));
        b_manage.setText("Administrar");
        b_manage.setBorder(null);
        b_manage.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                b_manageActionPerformed(evt);
            }
        });
        getContentPane().add(b_manage, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 100, 110, 35));

        b_search.setBackground(new java.awt.Color(102, 255, 102));
        b_search.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        b_search.setForeground(new java.awt.Color(0, 0, 0));
        b_search.setText("Buscar");
        b_search.setBorder(null);
        b_search.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                b_searchActionPerformed(evt);
            }
        });
        getContentPane().add(b_search, new org.netbeans.lib.awtextra.AbsoluteConstraints(1380, 80, 80, 60));

        t_category.setBackground(new java.awt.Color(255, 255, 255));
        t_category.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        t_category.setForeground(new java.awt.Color(0, 0, 0));
        t_category.setBorder(javax.swing.BorderFactory.createTitledBorder(""));
        t_category.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                t_categoryActionPerformed(evt);
            }
        });
        getContentPane().add(t_category, new org.netbeans.lib.awtextra.AbsoluteConstraints(1190, 110, 160, -1));

        t_id.setBackground(new java.awt.Color(255, 255, 255));
        t_id.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        t_id.setForeground(new java.awt.Color(0, 0, 0));
        t_id.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 0, 12), new java.awt.Color(153, 255, 153))); // NOI18N
        t_id.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                t_idActionPerformed(evt);
            }
        });
        getContentPane().add(t_id, new org.netbeans.lib.awtextra.AbsoluteConstraints(1190, 60, 50, -1));

        l_Category.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        l_Category.setForeground(new java.awt.Color(0, 0, 0));
        l_Category.setText("Categoria");
        getContentPane().add(l_Category, new org.netbeans.lib.awtextra.AbsoluteConstraints(1130, 110, 60, -1));

        l_ProductId.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        l_ProductId.setForeground(new java.awt.Color(0, 0, 0));
        l_ProductId.setText("ID Producto");
        getContentPane().add(l_ProductId, new org.netbeans.lib.awtextra.AbsoluteConstraints(1120, 60, 70, -1));

        b_back.setBackground(new java.awt.Color(153, 255, 153));
        b_back.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        b_back.setForeground(new java.awt.Color(0, 0, 0));
        b_back.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/back.png"))); // NOI18N
        b_back.setText("Volver");
        b_back.setBorder(null);
        b_back.setBorderPainted(false);
        b_back.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                b_backActionPerformed(evt);
            }
        });
        getContentPane().add(b_back, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 580, 100, 30));

        b_exit.setBackground(new java.awt.Color(153, 255, 153));
        b_exit.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        b_exit.setForeground(new java.awt.Color(0, 0, 0));
        b_exit.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/logout.png"))); // NOI18N
        b_exit.setBorder(null);
        b_exit.setBorderPainted(false);
        b_exit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                b_exitActionPerformed(evt);
            }
        });
        getContentPane().add(b_exit, new org.netbeans.lib.awtextra.AbsoluteConstraints(1450, 570, 40, 40));

        b_refresh.setBackground(new java.awt.Color(102, 255, 102));
        b_refresh.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        b_refresh.setForeground(new java.awt.Color(0, 0, 0));
        b_refresh.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/refresh-page-option.png"))); // NOI18N
        b_refresh.setBorder(null);
        b_refresh.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                b_refreshActionPerformed(evt);
            }
        });
        getContentPane().add(b_refresh, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 100, 80, 35));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(0, 0, 0));
        jLabel1.setText("Modulo de Productos");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 20, -1, -1));

        table1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null}
            },
            new String [] {
                "ID", "Nombre", "Descripcion", "Precio", "Existencia", "Categoria", "Ingreso"
            }
        ));
        jscrollpane.setViewportView(table1);

        getContentPane().add(jscrollpane, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 160, 1420, 410));

        l_bg.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/fondo_productos.jpg"))); // NOI18N
        getContentPane().add(l_bg, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, 619));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void t_categoryActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_t_categoryActionPerformed
    }//GEN-LAST:event_t_categoryActionPerformed

    private void b_exitActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_b_exitActionPerformed

        int answer = JOptionPane.showConfirmDialog(null, "Desea salir de la aplicacion?", "Confirmar Salida", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);

        if (answer == JOptionPane.YES_OPTION) {
            System.exit(0);
        }

    }//GEN-LAST:event_b_exitActionPerformed

    private void b_backActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_b_backActionPerformed
        dispose();
        new MainWindow().setVisible(true);    }//GEN-LAST:event_b_backActionPerformed

    private void b_searchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_b_searchActionPerformed

        if (!t_id.getText().isEmpty()) {
            searchId();
        } else if (!t_category.getText().isEmpty()) {
            searchCategory();
        } else {
            JOptionPane.showMessageDialog(this, "Debe ingresar ID o Categoria de producto!", "Aviso", JOptionPane.WARNING_MESSAGE);
        }


    }//GEN-LAST:event_b_searchActionPerformed

    private void t_idActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_t_idActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_t_idActionPerformed

    private void b_manageActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_b_manageActionPerformed
        new AdminProductWindow().setVisible(true);


    }//GEN-LAST:event_b_manageActionPerformed

    private void b_refreshActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_b_refreshActionPerformed
        t_category.setText("");
        t_id.setText("");
        showProducts();



    }//GEN-LAST:event_b_refreshActionPerformed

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
        java.awt.EventQueue.invokeLater(() -> new ProductWindow().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton b_back;
    private javax.swing.JButton b_exit;
    private javax.swing.JButton b_manage;
    private javax.swing.JButton b_refresh;
    private javax.swing.JButton b_search;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jscrollpane;
    private javax.swing.JLabel l_Category;
    private javax.swing.JLabel l_ProductId;
    private javax.swing.JLabel l_bg;
    private javax.swing.JLabel l_logo;
    private javax.swing.JTextField t_category;
    private javax.swing.JTextField t_id;
    private javax.swing.JTable table1;
    // End of variables declaration//GEN-END:variables
}

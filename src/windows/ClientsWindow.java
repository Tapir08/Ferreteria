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

public class ClientsWindow extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(ClientsWindow.class.getName());

    public ClientsWindow() {
        initComponents();
        setLocationRelativeTo(null);
        setResizable(false);
        Image icon = Toolkit.getDefaultToolkit().getImage(getClass().getResource("/img/icono.png"));
        setIconImage(icon);
        showClients();
    }

    public void showClients() {
        String sql = "SELECT Id_cliente, nombre, direccion, telefono FROM clientes";

        DefaultTableModel model = new DefaultTableModel(
                new Object[][]{},
                new String[]{"Id_cliente", "Nombre", "Dirección", "Teléfono"}
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table1.setModel(model);

        //Fuente Header
        table1.getTableHeader().setFont(new Font("Arial", Font.BOLD, 13));

        //Centrar columna ID
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);
        table1.getColumnModel().getColumn(0).setCellRenderer(centerRenderer);

        // Bloquear redimensionamiento de columnas
        for (int f = 0; f < table1.getColumnCount(); f++) {
            table1.getColumnModel().getColumn(f).setResizable(false);
        }

        try (Connection conn = Connect.getConnection(); Statement query = conn.createStatement(); ResultSet res = query.executeQuery(sql)) {

            while (res.next()) {
                String[] data = {
                    res.getString("Id_cliente"),
                    res.getString("nombre"),
                    res.getString("direccion"),
                    res.getString("telefono")
                };
                model.addRow(data);
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error al cargar clientes:\n" + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    private void searchClient(String sql, String param) {
        DefaultTableModel model = (DefaultTableModel) table1.getModel();
        model.setRowCount(0);

        try (
                Connection conn = Connect.getConnection(); PreparedStatement query = conn.prepareStatement(sql);) {

            query.setString(1, param);

            try (ResultSet res = query.executeQuery()) {
                while (res.next()) {
                    String[] data = {
                        res.getString("Id_cliente"),
                        res.getString("nombre"),
                        res.getString("direccion"),
                        res.getString("telefono")

                    };
                    model.addRow(data);

                }

                if (model.getRowCount() == 0) {
                    JOptionPane.showMessageDialog(this, "Cliente no existe!", "Resultado", JOptionPane.INFORMATION_MESSAGE);
                }

            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error al cargar clientes:\n" + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);

        }

    }

    public void search_id(){
        String idCliente = t_id.getText();
        
        if(idCliente.isEmpty()){
            JOptionPane.showMessageDialog(this, "Ingrese ID del cliente!", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        searchClient("select * from clientes where id_cliente=?", idCliente);
    }
    
    public void search_name(){
        String clientName = t_name.getText();
        
        if(clientName.isEmpty()){
            JOptionPane.showMessageDialog(this, "Debe ingresar nombre de usuario", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        searchClient("select * from clientes where nombre like ?", "%"+clientName+"%");
    }
    

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        l_logo = new javax.swing.JLabel();
        b_insert = new javax.swing.JButton();
        b_update = new javax.swing.JButton();
        b_search = new javax.swing.JButton();
        t_name = new javax.swing.JTextField();
        t_id = new javax.swing.JTextField();
        b_delete1 = new javax.swing.JButton();
        l_idClient = new javax.swing.JLabel();
        l_idClient1 = new javax.swing.JLabel();
        b_back = new javax.swing.JButton();
        b_exit = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jscrollpane = new javax.swing.JScrollPane();
        table1 = new javax.swing.JTable();
        l_bg = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        l_logo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/table.png"))); // NOI18N
        getContentPane().add(l_logo, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 70, 70));

        b_insert.setBackground(new java.awt.Color(102, 255, 102));
        b_insert.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        b_insert.setForeground(new java.awt.Color(0, 0, 0));
        b_insert.setText("Actualizar");
        b_insert.setBorder(null);
        b_insert.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                b_insertActionPerformed(evt);
            }
        });
        getContentPane().add(b_insert, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 100, 110, 35));

        b_update.setBackground(new java.awt.Color(102, 255, 102));
        b_update.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        b_update.setForeground(new java.awt.Color(0, 0, 0));
        b_update.setText("Insertar");
        b_update.setBorder(null);
        b_update.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                b_updateActionPerformed(evt);
            }
        });
        getContentPane().add(b_update, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 100, 110, 35));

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
        getContentPane().add(b_search, new org.netbeans.lib.awtextra.AbsoluteConstraints(1040, 70, 80, 60));

        t_name.setBackground(new java.awt.Color(255, 255, 255));
        t_name.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        t_name.setForeground(new java.awt.Color(0, 0, 0));
        t_name.setBorder(javax.swing.BorderFactory.createTitledBorder(""));
        t_name.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                t_nameActionPerformed(evt);
            }
        });
        getContentPane().add(t_name, new org.netbeans.lib.awtextra.AbsoluteConstraints(850, 90, 160, -1));

        t_id.setBackground(new java.awt.Color(255, 255, 255));
        t_id.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        t_id.setForeground(new java.awt.Color(0, 0, 0));
        t_id.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 0, 12), new java.awt.Color(153, 255, 153))); // NOI18N
        t_id.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                t_idActionPerformed(evt);
            }
        });
        getContentPane().add(t_id, new org.netbeans.lib.awtextra.AbsoluteConstraints(850, 40, 50, -1));

        b_delete1.setBackground(new java.awt.Color(102, 255, 102));
        b_delete1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        b_delete1.setForeground(new java.awt.Color(0, 0, 0));
        b_delete1.setText("Borrar");
        b_delete1.setBorder(null);
        b_delete1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                b_delete1ActionPerformed(evt);
            }
        });
        getContentPane().add(b_delete1, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 100, 110, 35));

        l_idClient.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        l_idClient.setForeground(new java.awt.Color(0, 0, 0));
        l_idClient.setText("Nombre ");
        getContentPane().add(l_idClient, new org.netbeans.lib.awtextra.AbsoluteConstraints(780, 100, 50, -1));

        l_idClient1.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        l_idClient1.setForeground(new java.awt.Color(0, 0, 0));
        l_idClient1.setText("ID Cliente");
        getContentPane().add(l_idClient1, new org.netbeans.lib.awtextra.AbsoluteConstraints(780, 50, 60, -1));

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
        getContentPane().add(b_exit, new org.netbeans.lib.awtextra.AbsoluteConstraints(1100, 570, 40, 40));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(0, 0, 0));
        jLabel1.setText("Modulo de Clientes");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 20, -1, -1));

        table1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jscrollpane.setViewportView(table1);

        getContentPane().add(jscrollpane, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 160, 1070, 410));

        l_bg.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/fondo_clientes.jpg"))); // NOI18N
        getContentPane().add(l_bg, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, 619));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void t_nameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_t_nameActionPerformed
    }//GEN-LAST:event_t_nameActionPerformed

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
            search_id();
        } else if (!t_name.getText().isEmpty()) {
            search_name();
        } else {
            JOptionPane.showMessageDialog(null, "Debe ingresar ID o Nombre de cliente!", "Aviso", JOptionPane.WARNING_MESSAGE);
        }


    }//GEN-LAST:event_b_searchActionPerformed

    private void t_idActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_t_idActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_t_idActionPerformed

    private void b_updateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_b_updateActionPerformed
        new InsertClientsWindow(this).setVisible(true);


    }//GEN-LAST:event_b_updateActionPerformed

    private void b_insertActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_b_insertActionPerformed
        new UpdateClientsWindow().setVisible(true);



    }//GEN-LAST:event_b_insertActionPerformed

    private void b_delete1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_b_delete1ActionPerformed
        new DeleteClientsWindow().setVisible(true);
        
    }//GEN-LAST:event_b_delete1ActionPerformed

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
        java.awt.EventQueue.invokeLater(() -> new ClientsWindow().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton b_back;
    private javax.swing.JButton b_delete1;
    private javax.swing.JButton b_exit;
    private javax.swing.JButton b_insert;
    private javax.swing.JButton b_search;
    private javax.swing.JButton b_update;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jscrollpane;
    private javax.swing.JLabel l_bg;
    private javax.swing.JLabel l_idClient;
    private javax.swing.JLabel l_idClient1;
    private javax.swing.JLabel l_logo;
    private javax.swing.JTextField t_id;
    private javax.swing.JTextField t_name;
    private javax.swing.JTable table1;
    // End of variables declaration//GEN-END:variables
}

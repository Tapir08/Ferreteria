package windows;
import java.awt.Image;
import java.awt.Toolkit;
import java.sql.SQLException;
import connections.Connect;
import java.sql.Connection;
import java.sql.PreparedStatement;
import javax.swing.JOptionPane;






public class InsertClientsWindow extends javax.swing.JFrame {
    
    private ClientsWindow parent;
    

    public InsertClientsWindow() {
        initComponents();
        setLocationRelativeTo(null);
        setResizable(false);
        Image icon = Toolkit.getDefaultToolkit().getImage(getClass().getResource("/img/icono.png"));
        setIconImage(icon);

    }
    
    public InsertClientsWindow(ClientsWindow parent){
        this();
        this.parent = parent;
    }
   

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        l_windowTitle = new javax.swing.JLabel();
        l_userlogo = new javax.swing.JLabel();
        l_name = new javax.swing.JLabel();
        t_name = new javax.swing.JTextField();
        l_address = new javax.swing.JLabel();
        t_address = new javax.swing.JTextField();
        l_phone = new javax.swing.JLabel();
        t_phone = new javax.swing.JTextField();
        b_insert = new javax.swing.JButton();
        b_cancel = new javax.swing.JButton();
        l_bg = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Insertar clientes");
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        l_windowTitle.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        l_windowTitle.setForeground(new java.awt.Color(0, 0, 0));
        l_windowTitle.setText("Insertar cliente");
        getContentPane().add(l_windowTitle, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 20, -1, -1));

        l_userlogo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/user.png"))); // NOI18N
        getContentPane().add(l_userlogo, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 30, 30));

        l_name.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        l_name.setForeground(new java.awt.Color(0, 0, 0));
        l_name.setText("Nombre");
        getContentPane().add(l_name, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 60, -1, -1));

        t_name.setBackground(new java.awt.Color(255, 255, 255));
        t_name.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        t_name.setForeground(new java.awt.Color(0, 0, 0));
        t_name.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        t_name.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                t_nameActionPerformed(evt);
            }
        });
        getContentPane().add(t_name, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 90, 210, -1));

        l_address.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        l_address.setForeground(new java.awt.Color(0, 0, 0));
        l_address.setText("Teléfono");
        getContentPane().add(l_address, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 180, -1, -1));

        t_address.setBackground(new java.awt.Color(255, 255, 255));
        t_address.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        t_address.setForeground(new java.awt.Color(0, 0, 0));
        t_address.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        t_address.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                t_addressActionPerformed(evt);
            }
        });
        getContentPane().add(t_address, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 150, 310, -1));

        l_phone.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        l_phone.setForeground(new java.awt.Color(0, 0, 0));
        l_phone.setText("Dirección");
        getContentPane().add(l_phone, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 120, -1, -1));

        t_phone.setBackground(new java.awt.Color(255, 255, 255));
        t_phone.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        t_phone.setForeground(new java.awt.Color(0, 0, 0));
        t_phone.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        t_phone.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                t_phoneActionPerformed(evt);
            }
        });
        getContentPane().add(t_phone, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 200, 210, -1));

        b_insert.setBackground(new java.awt.Color(153, 255, 153));
        b_insert.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        b_insert.setForeground(new java.awt.Color(0, 0, 0));
        b_insert.setText("Insertar");
        b_insert.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        b_insert.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                b_insertActionPerformed(evt);
            }
        });
        getContentPane().add(b_insert, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 250, 100, 40));

        b_cancel.setBackground(new java.awt.Color(102, 255, 102));
        b_cancel.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        b_cancel.setForeground(new java.awt.Color(0, 0, 0));
        b_cancel.setText("Cancelar");
        b_cancel.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        b_cancel.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                b_cancelActionPerformed(evt);
            }
        });
        getContentPane().add(b_cancel, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 250, 100, 40));

        l_bg.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/fondo_insertClientes.jpg"))); // NOI18N
        getContentPane().add(l_bg, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 400, 300));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void t_phoneActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_t_phoneActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_t_phoneActionPerformed

    private void t_nameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_t_nameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_t_nameActionPerformed

    private void t_addressActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_t_addressActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_t_addressActionPerformed

    private void b_insertActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_b_insertActionPerformed
        String name = t_name.getText().trim();
        String address = t_address.getText().trim();
        String phone = t_phone.getText().trim();

        if (name.isEmpty() || address.isEmpty() || phone.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Debe llenar todos los campos!", "Alerta", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (insertCliente(name, address, phone)) {
            JOptionPane.showMessageDialog(this, "Cliente insertado correctamente!", "Aviso", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this, "No se pudo insertar el cliente", "Error", JOptionPane.ERROR_MESSAGE);

        }


    }//GEN-LAST:event_b_insertActionPerformed

    private void b_cancelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_b_cancelActionPerformed
        if(parent != null){
            parent.showClients();
        }
        dispose();

    }//GEN-LAST:event_b_cancelActionPerformed

    private boolean insertCliente(String name, String address, String phone) {
        String sql = "Insert into clientes (nombre,direccion, telefono) values (?,?,?)";

        try (Connection conn = Connect.getConnection(); PreparedStatement query = conn.prepareStatement(sql);) {

            query.setString(1, name);
            query.setString(2, address);
            query.setString(3, phone);

            return query.executeUpdate() > 0;

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "No se pudo insertar el cliente: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }

    }

    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(() -> new InsertClientsWindow().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton b_cancel;
    private javax.swing.JButton b_insert;
    private javax.swing.JLabel l_address;
    private javax.swing.JLabel l_bg;
    private javax.swing.JLabel l_name;
    private javax.swing.JLabel l_phone;
    private javax.swing.JLabel l_userlogo;
    private javax.swing.JLabel l_windowTitle;
    private javax.swing.JTextField t_address;
    private javax.swing.JTextField t_name;
    private javax.swing.JTextField t_phone;
    // End of variables declaration//GEN-END:variables
}

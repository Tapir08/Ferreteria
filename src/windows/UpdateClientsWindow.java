package windows;

import java.awt.Image;
import java.awt.Toolkit;
import java.sql.SQLException;
import connections.Connect;
import java.sql.Connection;

import java.sql.Statement;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JOptionPane;

public class UpdateClientsWindow extends javax.swing.JFrame {
    
    
    private ClientsWindow parent;

    public UpdateClientsWindow() {
        initComponents();
        setLocationRelativeTo(null);
        setResizable(false);
        Image icon = Toolkit.getDefaultToolkit().getImage(getClass().getResource("/img/icono.png"));
        setIconImage(icon);

    }
    
    public UpdateClientsWindow(ClientsWindow parent){
        this();
        this.parent = parent;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        l_windowTitle = new javax.swing.JLabel();
        l_userlogo = new javax.swing.JLabel();
        l_ID = new javax.swing.JLabel();
        t_ID = new javax.swing.JTextField();
        l_name = new javax.swing.JLabel();
        t_name = new javax.swing.JTextField();
        l_address = new javax.swing.JLabel();
        t_address = new javax.swing.JTextField();
        l_phone = new javax.swing.JLabel();
        t_phone = new javax.swing.JTextField();
        b_update = new javax.swing.JButton();
        b_cancel = new javax.swing.JButton();
        b_search = new javax.swing.JButton();
        l_bg = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Actualizar clientes");
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        l_windowTitle.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        l_windowTitle.setForeground(new java.awt.Color(0, 0, 0));
        l_windowTitle.setText("Actualizar cliente");
        getContentPane().add(l_windowTitle, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 10, -1, 30));

        l_userlogo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/refresh.png"))); // NOI18N
        getContentPane().add(l_userlogo, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 40, 30));

        l_ID.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        l_ID.setForeground(new java.awt.Color(0, 0, 0));
        l_ID.setText("ID");
        getContentPane().add(l_ID, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 60, -1, -1));

        t_ID.setBackground(new java.awt.Color(255, 255, 255));
        t_ID.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        t_ID.setForeground(new java.awt.Color(0, 0, 0));
        t_ID.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        t_ID.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                t_IDActionPerformed(evt);
            }
        });
        getContentPane().add(t_ID, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 80, 70, -1));

        l_name.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        l_name.setForeground(new java.awt.Color(0, 0, 0));
        l_name.setText("Nombre");
        getContentPane().add(l_name, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 110, -1, -1));

        t_name.setBackground(new java.awt.Color(255, 255, 255));
        t_name.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        t_name.setForeground(new java.awt.Color(0, 0, 0));
        t_name.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        t_name.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                t_nameActionPerformed(evt);
            }
        });
        getContentPane().add(t_name, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 130, 210, -1));

        l_address.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        l_address.setForeground(new java.awt.Color(0, 0, 0));
        l_address.setText("Teléfono");
        getContentPane().add(l_address, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 210, -1, -1));

        t_address.setBackground(new java.awt.Color(255, 255, 255));
        t_address.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        t_address.setForeground(new java.awt.Color(0, 0, 0));
        t_address.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        t_address.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                t_addressActionPerformed(evt);
            }
        });
        getContentPane().add(t_address, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 180, 310, -1));

        l_phone.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        l_phone.setForeground(new java.awt.Color(0, 0, 0));
        l_phone.setText("Dirección");
        getContentPane().add(l_phone, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 160, -1, -1));

        t_phone.setBackground(new java.awt.Color(255, 255, 255));
        t_phone.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        t_phone.setForeground(new java.awt.Color(0, 0, 0));
        t_phone.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        t_phone.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                t_phoneActionPerformed(evt);
            }
        });
        getContentPane().add(t_phone, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 230, 210, -1));

        b_update.setBackground(new java.awt.Color(153, 255, 153));
        b_update.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        b_update.setForeground(new java.awt.Color(0, 0, 0));
        b_update.setText("Actualizar");
        b_update.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        b_update.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                b_updateActionPerformed(evt);
            }
        });
        getContentPane().add(b_update, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 280, 100, 40));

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
        getContentPane().add(b_cancel, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 280, 100, 40));

        b_search.setBackground(new java.awt.Color(102, 255, 102));
        b_search.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        b_search.setForeground(new java.awt.Color(0, 0, 0));
        b_search.setText("Buscar");
        b_search.setBorder(null);
        b_search.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                b_searchActionPerformed(evt);
            }
        });
        getContentPane().add(b_search, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 80, 80, 30));

        l_bg.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/fondo_insertClientes.jpg"))); // NOI18N
        getContentPane().add(l_bg, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 430, 330));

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

    private void b_updateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_b_updateActionPerformed
        String IdClient = t_ID.getText().trim();
        String name = t_name.getText().trim();
        String address = t_address.getText().trim();
        String phone = t_phone.getText().trim();
        
        if(IdClient.isEmpty() || name.isEmpty() || address.isEmpty() || phone.isEmpty()){
            JOptionPane.showMessageDialog(this, "Todos los campos deben estar llenos","Alerta", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        int id;
        
        try{
            id = Integer.parseInt(IdClient);
            
        }catch(NumberFormatException e){
            JOptionPane.showMessageDialog(this, "ID Invalido", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
       
        
        String sql = "update clientes set nombre=?, direccion=?, telefono=? where id_cliente=?";

       try(
               Connection conn = Connect.getConnection();
               PreparedStatement ps = conn.prepareStatement(sql)
               ){
               ps.setString(1, name);
               ps.setString(2, address);
               ps.setString(3, phone);
               ps.setInt(4, id);
               
               int updated = ps.executeUpdate();
               
               if(updated > 0){
                   JOptionPane.showMessageDialog(this, "Cliente actualizado correctamente!");
                   t_ID.setText("");
                   t_name.setText("");
                   t_address.setText("");
                   t_phone.setText("");
                   
               }else{
                   JOptionPane.showMessageDialog(this, "Cliente no encontrado", "Aviso", JOptionPane.WARNING_MESSAGE);
               }
       
       }catch(SQLException e){
           JOptionPane.showMessageDialog(this, "Error al actualizar el cliente:\n"+e.getMessage(),"Error",JOptionPane.ERROR_MESSAGE);
           
               }
        

    }//GEN-LAST:event_b_updateActionPerformed

    private void b_cancelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_b_cancelActionPerformed
      if(parent != null){
            parent.showClients();
        }
        dispose();

    }//GEN-LAST:event_b_cancelActionPerformed

    private void t_IDActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_t_IDActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_t_IDActionPerformed

    private void b_searchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_b_searchActionPerformed

        String idClient = t_ID.getText().trim();
        
        
        try{
                findClient(Integer.parseInt(idClient));

        }catch( NumberFormatException e){
            JOptionPane.showMessageDialog(this, "Ingrese un valor numerico", "Error", JOptionPane.ERROR_MESSAGE);
           return;
        }
    }//GEN-LAST:event_b_searchActionPerformed

    private boolean findClient(int id) {
        String sql = "select nombre,direccion, telefono from clientes where id_cliente=?";

        try (
                Connection conn = Connect.getConnection(); PreparedStatement query = conn.prepareStatement(sql);) {

            query.setInt(1, id);
            ResultSet res = query.executeQuery();

            if (res.next()) {
                t_name.setText(res.getString("nombre"));
                t_address.setText(res.getString("direccion"));
                t_phone.setText(res.getString("telefono"));

                return true;

            } else {
                JOptionPane.showMessageDialog(this, "Cliente no encontrado", "Error", JOptionPane.ERROR_MESSAGE);
                return false;
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "No se pudo encontrar el cliente:\n" + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }

    }

    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(() -> new UpdateClientsWindow().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton b_cancel;
    private javax.swing.JButton b_search;
    private javax.swing.JButton b_update;
    private javax.swing.JLabel l_ID;
    private javax.swing.JLabel l_address;
    private javax.swing.JLabel l_bg;
    private javax.swing.JLabel l_name;
    private javax.swing.JLabel l_phone;
    private javax.swing.JLabel l_userlogo;
    private javax.swing.JLabel l_windowTitle;
    private javax.swing.JTextField t_ID;
    private javax.swing.JTextField t_address;
    private javax.swing.JTextField t_name;
    private javax.swing.JTextField t_phone;
    // End of variables declaration//GEN-END:variables
}

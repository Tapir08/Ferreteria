package windows;

import java.awt.Image;
import java.awt.Toolkit;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import connections.Connect;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JOptionPane;

public class LoginWindow extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(LoginWindow.class.getName());

    public LoginWindow() {
        initComponents();
        Image icon = Toolkit.getDefaultToolkit().getImage(getClass().getResource("/img/icono.png"));
        setIconImage(icon);
        setLocationRelativeTo(null);
        setResizable(false);

    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        l_logo = new javax.swing.JLabel();
        l_user = new javax.swing.JLabel();
        field_user = new javax.swing.JTextField();
        l_pass = new javax.swing.JLabel();
        field_pass = new javax.swing.JPasswordField();
        jLabel1 = new javax.swing.JLabel();
        b_exit = new javax.swing.JButton();
        b_access = new javax.swing.JButton();
        l_bg = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("User Login");
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        l_logo.setForeground(new java.awt.Color(0, 0, 0));
        l_logo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/Resize image project (4).png"))); // NOI18N
        getContentPane().add(l_logo, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 50, 200, 210));

        l_user.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        l_user.setForeground(new java.awt.Color(0, 0, 0));
        l_user.setText("Usuario");
        getContentPane().add(l_user, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 280, 140, 20));

        field_user.setBackground(new java.awt.Color(255, 255, 255));
        field_user.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        field_user.setForeground(new java.awt.Color(0, 0, 0));
        getContentPane().add(field_user, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 310, 230, -1));

        l_pass.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        l_pass.setForeground(new java.awt.Color(0, 0, 0));
        l_pass.setText("Contraseña");
        getContentPane().add(l_pass, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 340, 180, 20));

        field_pass.setBackground(new java.awt.Color(255, 255, 255));
        field_pass.setForeground(new java.awt.Color(0, 0, 0));
        field_pass.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        getContentPane().add(field_pass, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 370, 230, -1));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(0, 0, 0));
        jLabel1.setText("Simur System ©");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 560, 100, 20));

        b_exit.setBackground(new java.awt.Color(102, 255, 102));
        b_exit.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        b_exit.setForeground(new java.awt.Color(0, 0, 0));
        b_exit.setText("Salir");
        b_exit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                b_exitActionPerformed(evt);
            }
        });
        getContentPane().add(b_exit, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 430, 130, 40));

        b_access.setBackground(new java.awt.Color(153, 255, 153));
        b_access.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        b_access.setForeground(new java.awt.Color(0, 0, 0));
        b_access.setText("Acceder");
        b_access.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                b_accessActionPerformed(evt);
            }
        });
        getContentPane().add(b_access, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 430, 130, 40));

        l_bg.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/fondo_login.jpg"))); // NOI18N
        getContentPane().add(l_bg, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 401, 588));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    int attempts = 0;


    private void b_accessActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_b_accessActionPerformed

        try (Connection conn = Connect.getConnection()) {
            String user = field_user.getText();
            String pass = new String(field_pass.getPassword());

            String sql = "Select * from usuarios where nombre_usuario=? and clave=?";

            if (field_user.getText().isEmpty() || new String(field_pass.getPassword()).isEmpty()) {
                JOptionPane.showMessageDialog(null, "No debe haber campos vacios! ", "Error", JOptionPane.ERROR_MESSAGE);
                return;

            }

            try (PreparedStatement query = conn.prepareStatement(sql)) {
                query.setString(1, user);
                query.setString(2, pass);

                try (ResultSet result = query.executeQuery()) {
                    if (result.next()) {
                        JOptionPane.showMessageDialog(null, "Login Correcto", "Log In", JOptionPane.INFORMATION_MESSAGE);
                        dispose();
                        new MainWindow().setVisible(true);
                    } else {
                        attempts++;
                        JOptionPane.showMessageDialog(null, "Usuario / Contraseña Incorrectos \n Intente Nuevamente!", "Error", JOptionPane.ERROR_MESSAGE);
                        field_user.setText("");
                        field_pass.setText("");

                    }
                    if (attempts == 3) {
                        JOptionPane.showMessageDialog(null, "Cantidad de intentos agotada \n Su cuenta ah sido bloqueada", "Warning", JOptionPane.WARNING_MESSAGE);
                        System.exit(0);
                    }

                }

            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error de conexión: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }


    }//GEN-LAST:event_b_accessActionPerformed

    private void b_exitActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_b_exitActionPerformed
        int answer = JOptionPane.showConfirmDialog(null, "Desea salir de la aplicacion?", "Confirmar Salida", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);

        if (answer == JOptionPane.YES_OPTION) {
            System.exit(0);
        }

    }//GEN-LAST:event_b_exitActionPerformed

    /**
     * @param args the command line arguments
     */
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
        java.awt.EventQueue.invokeLater(() -> new LoginWindow().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton b_access;
    private javax.swing.JButton b_exit;
    private javax.swing.JPasswordField field_pass;
    private javax.swing.JTextField field_user;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel l_bg;
    private javax.swing.JLabel l_logo;
    private javax.swing.JLabel l_pass;
    private javax.swing.JLabel l_user;
    // End of variables declaration//GEN-END:variables
}


package windows;

import java.awt.Image;
import java.awt.Toolkit;
import javax.swing.JOptionPane;


public class MainWindow extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(MainWindow.class.getName());


    public MainWindow() {
        initComponents();
        Image icon = Toolkit.getDefaultToolkit().getImage(getClass().getResource("/img/icono.png"));
        setIconImage(icon);
        setLocationRelativeTo(null);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        l_logo = new javax.swing.JLabel();
        b_clients = new javax.swing.JButton();
        b_products = new javax.swing.JButton();
        b_sales = new javax.swing.JButton();
        b_warehouse = new javax.swing.JButton();
        b_back = new javax.swing.JButton();
        b_exit = new javax.swing.JButton();
        b_email = new javax.swing.JButton();
        l_bg = new javax.swing.JLabel();
        m_bar = new javax.swing.JMenuBar();
        m_options = new javax.swing.JMenu();
        op_open = new javax.swing.JMenuItem();
        op_save = new javax.swing.JMenuItem();
        op_exit = new javax.swing.JMenuItem();
        m_help = new javax.swing.JMenu();
        op_about = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Ventana Principal");
        setBackground(new java.awt.Color(92, 145, 64));
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        l_logo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/home.png"))); // NOI18N
        getContentPane().add(l_logo, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 10, 40, 40));

        b_clients.setBackground(new java.awt.Color(102, 255, 102));
        b_clients.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        b_clients.setForeground(new java.awt.Color(0, 0, 0));
        b_clients.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/clientes.png"))); // NOI18N
        b_clients.setText("Clientes");
        b_clients.setBorder(null);
        b_clients.setBorderPainted(false);
        b_clients.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                b_clientsActionPerformed(evt);
            }
        });
        getContentPane().add(b_clients, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 180, 180, 70));

        b_products.setBackground(new java.awt.Color(102, 255, 102));
        b_products.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        b_products.setForeground(new java.awt.Color(0, 0, 0));
        b_products.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/box.png"))); // NOI18N
        b_products.setText("Productos");
        b_products.setBorder(null);
        b_products.setBorderPainted(false);
        b_products.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                b_productsActionPerformed(evt);
            }
        });
        getContentPane().add(b_products, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 180, 180, 70));

        b_sales.setBackground(new java.awt.Color(102, 255, 102));
        b_sales.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        b_sales.setForeground(new java.awt.Color(0, 0, 0));
        b_sales.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/handshake.png"))); // NOI18N
        b_sales.setText("Ventas");
        b_sales.setBorder(null);
        b_sales.setBorderPainted(false);
        getContentPane().add(b_sales, new org.netbeans.lib.awtextra.AbsoluteConstraints(530, 180, 180, 70));

        b_warehouse.setBackground(new java.awt.Color(102, 255, 102));
        b_warehouse.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        b_warehouse.setForeground(new java.awt.Color(0, 0, 0));
        b_warehouse.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/warehouse.png"))); // NOI18N
        b_warehouse.setText("Almacen");
        b_warehouse.setBorder(null);
        b_warehouse.setBorderPainted(false);
        getContentPane().add(b_warehouse, new org.netbeans.lib.awtextra.AbsoluteConstraints(750, 180, 180, 70));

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
        getContentPane().add(b_back, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 360, 100, 30));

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
        getContentPane().add(b_exit, new org.netbeans.lib.awtextra.AbsoluteConstraints(950, 350, 40, 40));

        b_email.setBackground(new java.awt.Color(102, 255, 102));
        b_email.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        b_email.setForeground(new java.awt.Color(0, 0, 0));
        b_email.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/mail.png"))); // NOI18N
        b_email.setBorder(null);
        b_email.setBorderPainted(false);
        b_email.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                b_emailActionPerformed(evt);
            }
        });
        getContentPane().add(b_email, new org.netbeans.lib.awtextra.AbsoluteConstraints(930, 20, 60, 40));

        l_bg.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/fondo_principal.jpg"))); // NOI18N
        getContentPane().add(l_bg, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, 400));

        m_options.setText("Opciones");

        op_open.setText("Abrir");
        m_options.add(op_open);

        op_save.setText("Guardar como...");
        m_options.add(op_save);

        op_exit.setText("Salir");
        m_options.add(op_exit);

        m_bar.add(m_options);

        m_help.setText("Ayuda");

        op_about.setText("Acerca de");
        m_help.add(op_about);

        m_bar.add(m_help);

        setJMenuBar(m_bar);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void b_exitActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_b_exitActionPerformed
       int answer = JOptionPane.showConfirmDialog(null, "Desea salir de la aplicacion?","Confirmar Salida", JOptionPane.YES_NO_OPTION,JOptionPane.QUESTION_MESSAGE);
    
       
       
       if(answer == JOptionPane.YES_OPTION){
           System.exit(0);
       } 
    }//GEN-LAST:event_b_exitActionPerformed

    private void b_emailActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_b_emailActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_b_emailActionPerformed

    private void b_clientsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_b_clientsActionPerformed
        dispose();
        new ClientsWindow().setVisible(true);
    }//GEN-LAST:event_b_clientsActionPerformed

    private void b_backActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_b_backActionPerformed
        dispose();
        new LoginWindow().setVisible(true);
    }//GEN-LAST:event_b_backActionPerformed

    private void b_productsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_b_productsActionPerformed
        dispose();
        new ProductWindow().setVisible(true);    }//GEN-LAST:event_b_productsActionPerformed

    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(() -> new MainWindow().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton b_back;
    private javax.swing.JButton b_clients;
    private javax.swing.JButton b_email;
    private javax.swing.JButton b_exit;
    private javax.swing.JButton b_products;
    private javax.swing.JButton b_sales;
    private javax.swing.JButton b_warehouse;
    private javax.swing.JLabel l_bg;
    private javax.swing.JLabel l_logo;
    private javax.swing.JMenuBar m_bar;
    private javax.swing.JMenu m_help;
    private javax.swing.JMenu m_options;
    private javax.swing.JMenuItem op_about;
    private javax.swing.JMenuItem op_exit;
    private javax.swing.JMenuItem op_open;
    private javax.swing.JMenuItem op_save;
    // End of variables declaration//GEN-END:variables
}

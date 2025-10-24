package windows;

import java.awt.Image;
import java.awt.Toolkit;
import java.sql.SQLException;
import connections.Connect;
import java.sql.Connection;
import java.sql.Date;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.sql.Statement;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.format.DateTimeParseException;
import javax.swing.JOptionPane;
import java.time.LocalDate;

public class AdminProductWindow extends javax.swing.JFrame {
    
    private ClientsWindow parent;
    
    public AdminProductWindow() {
        initComponents();
        setLocationRelativeTo(null);
        setResizable(false);
        Image icon = Toolkit.getDefaultToolkit().getImage(getClass().getResource("/img/icono.png"));
        setIconImage(icon);
        
    }
    
    public AdminProductWindow(ClientsWindow parent) {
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
        l_price = new javax.swing.JLabel();
        t_description = new javax.swing.JTextField();
        l_description = new javax.swing.JLabel();
        t_value = new javax.swing.JTextField();
        b_update = new javax.swing.JButton();
        b_insert = new javax.swing.JButton();
        b_cancel = new javax.swing.JButton();
        b_delete = new javax.swing.JButton();
        b_search = new javax.swing.JButton();
        l_existence = new javax.swing.JLabel();
        t_existence = new javax.swing.JTextField();
        l_category = new javax.swing.JLabel();
        t_category = new javax.swing.JTextField();
        t_date = new javax.swing.JTextField();
        l_date = new javax.swing.JLabel();
        l_bg = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Actualizar clientes");
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        l_windowTitle.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        l_windowTitle.setForeground(new java.awt.Color(0, 0, 0));
        l_windowTitle.setText("Administrar productos");
        getContentPane().add(l_windowTitle, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 10, -1, 30));

        l_userlogo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/refresh.png"))); // NOI18N
        getContentPane().add(l_userlogo, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 10, 40, 30));

        l_ID.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        l_ID.setForeground(new java.awt.Color(0, 0, 0));
        l_ID.setText("ID");
        getContentPane().add(l_ID, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 130, -1, -1));

        t_ID.setBackground(new java.awt.Color(255, 255, 255));
        t_ID.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        t_ID.setForeground(new java.awt.Color(0, 0, 0));
        t_ID.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        t_ID.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                t_IDActionPerformed(evt);
            }
        });
        getContentPane().add(t_ID, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 150, 70, -1));

        l_name.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        l_name.setForeground(new java.awt.Color(0, 0, 0));
        l_name.setText("Nombre");
        getContentPane().add(l_name, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 180, -1, -1));

        t_name.setBackground(new java.awt.Color(255, 255, 255));
        t_name.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        t_name.setForeground(new java.awt.Color(0, 0, 0));
        t_name.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        t_name.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                t_nameActionPerformed(evt);
            }
        });
        getContentPane().add(t_name, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 200, 210, -1));

        l_price.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        l_price.setForeground(new java.awt.Color(0, 0, 0));
        l_price.setText("Precio");
        getContentPane().add(l_price, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 280, -1, -1));

        t_description.setBackground(new java.awt.Color(255, 255, 255));
        t_description.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        t_description.setForeground(new java.awt.Color(0, 0, 0));
        t_description.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        t_description.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                t_descriptionActionPerformed(evt);
            }
        });
        getContentPane().add(t_description, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 250, 310, -1));

        l_description.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        l_description.setForeground(new java.awt.Color(0, 0, 0));
        l_description.setText("Descripcion");
        getContentPane().add(l_description, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 230, -1, -1));

        t_value.setBackground(new java.awt.Color(255, 255, 255));
        t_value.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        t_value.setForeground(new java.awt.Color(0, 0, 0));
        t_value.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        t_value.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                t_valueActionPerformed(evt);
            }
        });
        getContentPane().add(t_value, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 300, 90, -1));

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
        getContentPane().add(b_update, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 590, 100, 40));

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
        getContentPane().add(b_insert, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 590, 100, 40));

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
        getContentPane().add(b_cancel, new org.netbeans.lib.awtextra.AbsoluteConstraints(540, 590, 100, 40));

        b_delete.setBackground(new java.awt.Color(102, 255, 102));
        b_delete.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        b_delete.setForeground(new java.awt.Color(0, 0, 0));
        b_delete.setText("Eliminar");
        b_delete.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        b_delete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                b_deleteActionPerformed(evt);
            }
        });
        getContentPane().add(b_delete, new org.netbeans.lib.awtextra.AbsoluteConstraints(430, 590, 100, 40));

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
        getContentPane().add(b_search, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 150, 80, 30));

        l_existence.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        l_existence.setForeground(new java.awt.Color(0, 0, 0));
        l_existence.setText("Existencia");
        getContentPane().add(l_existence, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 330, -1, -1));

        t_existence.setBackground(new java.awt.Color(255, 255, 255));
        t_existence.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        t_existence.setForeground(new java.awt.Color(0, 0, 0));
        t_existence.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        t_existence.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                t_existenceActionPerformed(evt);
            }
        });
        getContentPane().add(t_existence, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 350, 90, -1));

        l_category.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        l_category.setForeground(new java.awt.Color(0, 0, 0));
        l_category.setText("Categoria");
        getContentPane().add(l_category, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 380, -1, -1));

        t_category.setBackground(new java.awt.Color(255, 255, 255));
        t_category.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        t_category.setForeground(new java.awt.Color(0, 0, 0));
        t_category.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        t_category.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                t_categoryActionPerformed(evt);
            }
        });
        getContentPane().add(t_category, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 400, 310, -1));

        t_date.setBackground(new java.awt.Color(255, 255, 255));
        t_date.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        t_date.setForeground(new java.awt.Color(0, 0, 0));
        t_date.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        t_date.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                t_dateActionPerformed(evt);
            }
        });
        getContentPane().add(t_date, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 450, 110, -1));

        l_date.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        l_date.setForeground(new java.awt.Color(0, 0, 0));
        l_date.setText("Fecha de ingreso");
        getContentPane().add(l_date, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 430, -1, -1));

        l_bg.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/fondoAdmin_Productos.jpg"))); // NOI18N
        getContentPane().add(l_bg, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 830, -1));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void t_valueActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_t_valueActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_t_valueActionPerformed

    private void t_nameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_t_nameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_t_nameActionPerformed

    private void t_descriptionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_t_descriptionActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_t_descriptionActionPerformed
    

    private void b_updateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_b_updateActionPerformed
        
        String idProduct = t_ID.getText().trim();
        String name = t_name.getText().trim();
        String description = t_description.getText().trim();
        Double value = parsePrice(t_value.getText().trim());
        Integer existence = parseExistence(t_existence.getText().trim());
        Integer idCategory = parseCategoryId(t_category.getText().trim());
        LocalDate inputDate = isDateCorrect(t_date.getText().trim());

        //Insercion SQL (ty-with-resources)
        String sql = """
        UPDATE productos set nombre=?, descripcion = ?, precio=?, existencia=?, id_categoria=?, fecha_ingreso=? WHERE id_producto=?
        """;
        
        try (Connection conn = Connect.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setString(1, name);
            ps.setString(2, description);
            ps.setDouble(3, value);
            ps.setInt(4, existence);
            ps.setInt(5, idCategory);
            ps.setDate(6, Date.valueOf(inputDate));
            ps.setInt(7, Integer.parseInt(idProduct));
            
            int rowsInserted = ps.executeUpdate();
            
            if (rowsInserted > 0) {
                JOptionPane.showMessageDialog(null, "Producto actualizado correctamente!");
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "No se pudo actualizar el producto:\n" + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            
        }
        

    }//GEN-LAST:event_b_updateActionPerformed

    private void b_cancelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_b_cancelActionPerformed
        if (parent != null) {
            parent.showClients();
        }
        dispose();

    }//GEN-LAST:event_b_cancelActionPerformed

    private void t_IDActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_t_IDActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_t_IDActionPerformed

    private void b_searchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_b_searchActionPerformed
        
        String idClient = t_ID.getText().trim();
        
        try {
            findProduct(Integer.parseInt(idClient));
            
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Ingrese un valor numerico!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
    }//GEN-LAST:event_b_searchActionPerformed

    private void t_existenceActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_t_existenceActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_t_existenceActionPerformed

    private void t_categoryActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_t_categoryActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_t_categoryActionPerformed

    private void t_dateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_t_dateActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_t_dateActionPerformed
    

    private void b_insertActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_b_insertActionPerformed
        
        String idProduct = t_ID.getText().trim();
        String name = t_name.getText().trim();
        String description = t_description.getText().trim();
        Double value = parsePrice(t_value.getText().trim());
        Integer existence = parseExistence(t_existence.getText().trim());
        Integer idCategory = parseCategoryId(t_category.getText().trim());
        LocalDate inputDate = isDateCorrect(t_date.getText().trim());
        
        checkId(idProduct);

        //Insercion SQL (ty-with-resources)
        String sql = """
        INSERT INTO productos (nombre, descripcion, precio, existencia, id_categoria, fecha_ingreso)
        VALUES (?, ?, ?, ?, ?, ?)
        """;
        
        try (Connection conn = Connect.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setString(1, name);
            ps.setString(2, description);
            ps.setDouble(3, value);
            ps.setInt(4, existence);
            ps.setInt(5, idCategory);
            ps.setDate(6, Date.valueOf(inputDate));
            int rows = ps.executeUpdate();
            
            if (rows > 0) {
                JOptionPane.showMessageDialog(null, "Producto insertado correctamente!");
                cleanFields();
                
            }
            
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "No se pudo insertar el producto:\n" + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            
        }
        

    }//GEN-LAST:event_b_insertActionPerformed

    private void b_deleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_b_deleteActionPerformed
        String idProduct = t_ID.getText().trim();
        
        if (idProduct.isEmpty()) {
            showAlert("Debe ingresar un ID valido!");
            return;
        }
        
        int IdProductInt;
        
        try {
            IdProductInt = Integer.parseInt(idProduct);
            
        } catch (NumberFormatException e) {
            showAlert("El ID debe ser un valor numerico");
            return;
        }
        
        int confirmation = JOptionPane.showConfirmDialog(this, "¿Esta seguro de eliminar este producto?", "Alerta", JOptionPane.WARNING_MESSAGE);
        
        if (confirmation == JOptionPane.YES_OPTION) {
            String query = "DELETE FROM productos WHERE id_producto=?";
            
            String checkQuery = "Select Count(*) from detalle_venta WHERE id_producto= ?";
            
            try (Connection conn = Connect.getConnection(); PreparedStatement checkStmt = conn.prepareStatement(checkQuery)) {
                checkStmt.setInt(1, IdProductInt);
                
                ResultSet rs = checkStmt.executeQuery();
                if (rs.next() && rs.getInt(1) > 0) {
                    showAlert("No se puede eliminar este producto \n Ya esta asociado a una venta!");
                } else {
                    
                    try (
                            PreparedStatement ps = conn.prepareStatement(query);) {
                        ps.setInt(1, IdProductInt);
                        int rowsAffected = ps.executeUpdate();
                        
                        if (rowsAffected > 0) {
                            JOptionPane.showMessageDialog(this, "Producto borrado correctamente!");
                            cleanFields();
                            
                        } else {
                            showAlert("No se encontro producto con este ID");
                            
                        }
                        
                    } catch (SQLException e) {
                        JOptionPane.showMessageDialog(this, "Error al eliminar el producto:\n" + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                        
                    }
                    
                }
                
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this, "Error al eliminar el producto:\n" + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                
            }
            
        } else {
            showAlert("Borrado de producto cancelado");
        }

    }//GEN-LAST:event_b_deleteActionPerformed
    
    private boolean findProduct(int id) {
        String sql = "select p.id_producto, p.nombre, p.descripcion, p.precio, p.existencia, p.fecha_ingreso, c.nombre_categoria from productos p join categorias c on p.id_categoria = c.id_categoria where p.id_producto = ?";
        
        try (
                Connection conn = Connect.getConnection(); PreparedStatement ps = conn.prepareStatement(sql);) {
            
            ps.setInt(1, id);
            ResultSet res = ps.executeQuery();
            
            if (res.next()) {
                t_ID.setText(String.valueOf(res.getInt("id_producto")));
                t_name.setText(String.valueOf(res.getString("nombre")));
                t_description.setText(String.valueOf(res.getString("descripcion")));
                t_value.setText(String.valueOf(res.getDouble("precio")));
                t_existence.setText(String.valueOf(res.getInt("existencia")));
                t_category.setText(String.valueOf(res.getString("nombre_categoria")));
                t_date.setText(String.valueOf(res.getDate("fecha_ingreso")));
                
                return true;
                
            } else {
                showAlert("Producto no encontrado");
                return false;
            }
            
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "No se pudo encontrar el producto:\n" + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
    }
    
    private void showAlert(String msg) {
        JOptionPane.showMessageDialog(null, msg, "Alerta", JOptionPane.WARNING_MESSAGE);
        
    }
    
    private void cleanFields() {
        t_ID.setText("");
        t_name.setText("");
        t_description.setText("");
        t_value.setText("");
        t_existence.setText("");
        t_category.setText("");
        t_date.setText("");
    }
    
    private void checkId(String id) {
        if (!id.isEmpty()) {
            showAlert("No es necesario colocar ID de producto! \n deje este campo vacio!");
            return;
        }
        
    }
    
    private Integer parseCategoryId(String category) {
        try {
            
            String queryCategory = "Select id_categoria, nombre_categoria FROM categorias WHERE id_categoria=?";
            
            try (Connection conn = Connect.getConnection(); PreparedStatement ps = conn.prepareCall(queryCategory)) {
                ps.setInt(1, Integer.parseInt(category));
                
                ResultSet rs = ps.executeQuery();
                
                if (!rs.next()) {
                    showAlert("El ID de la categoria no existe!");
                }
                
            } catch (SQLException e) {
                showAlert("Error al verificar la categoria!");
            }
            
            return Integer.parseInt(category);
            
        } catch (NumberFormatException e) {
            showAlert("La categoria debe ser un numero entero!");
            return null;
        }
        
    }
    
    private LocalDate isDateCorrect(String date) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        LocalDate dateQuery;
        
        try {
            dateQuery = LocalDate.parse(date, formatter);
            if (dateQuery.isAfter(LocalDate.now())) {
                showAlert("La fella ingresada no debe ser mayor a la fecha actual!");
                return null;
            }
        } catch (DateTimeParseException e) {
            showAlert("La fecha ingresada debe tener formato AÑO-MES-DIA / yyyy-MM-dd");
            return null;
            
        }
        
        return dateQuery;
    }
    
    private Double parsePrice(String priceStr) {
        try {
            return Double.parseDouble(priceStr);
        } catch (NumberFormatException e) {
            showAlert("El precio debe ser numerico!");
            return null;
        }
    }
    
    private Integer parseExistence(String existenceStr) {
        try {
            return Integer.parseInt(existenceStr);
            
        } catch (NumberFormatException e) {
            showAlert("La existencia debe ser numerica!");
            return null;
        }
        
    }
    
    public static void main(String args[]) {
        
        java.awt.EventQueue.invokeLater(() -> new AdminProductWindow().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton b_cancel;
    private javax.swing.JButton b_delete;
    private javax.swing.JButton b_insert;
    private javax.swing.JButton b_search;
    private javax.swing.JButton b_update;
    private javax.swing.JLabel l_ID;
    private javax.swing.JLabel l_bg;
    private javax.swing.JLabel l_category;
    private javax.swing.JLabel l_date;
    private javax.swing.JLabel l_description;
    private javax.swing.JLabel l_existence;
    private javax.swing.JLabel l_name;
    private javax.swing.JLabel l_price;
    private javax.swing.JLabel l_userlogo;
    private javax.swing.JLabel l_windowTitle;
    private javax.swing.JTextField t_ID;
    private javax.swing.JTextField t_category;
    private javax.swing.JTextField t_date;
    private javax.swing.JTextField t_description;
    private javax.swing.JTextField t_existence;
    private javax.swing.JTextField t_name;
    private javax.swing.JTextField t_value;
    // End of variables declaration//GEN-END:variables
}

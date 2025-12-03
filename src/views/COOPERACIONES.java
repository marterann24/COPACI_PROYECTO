package views;

import DB.DataBaseConnection;
import Model.CuentaUsuario;
import Model.Usuario;
import cjb.ci.CtrlInterfaz;
import cjb.ci.Mensajes;
import com.sun.jdi.connect.spi.Connection;
import copaci_proyecto.Mtd;
import java.math.BigDecimal;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.HashSet;
import java.util.Set;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;

public class COOPERACIONES extends javax.swing.JFrame {

    private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public COOPERACIONES() {
        initComponents();
        
        DefaultTableModel modelo = (DefaultTableModel) jTable1.getModel();
        // Eliminar todas las filas mientras existan
        while (modelo.getRowCount() > 0) {
            modelo.removeRow(0); // Siempre se elimina la primera fila hasta que la tabla esté vacía [9]
        }
        // Refresca la tabla
        jTable1.revalidate();
        jTable1.repaint();
        
        for (int i = 1; i <= 5; i++) {
        jTable1.getColumnModel().getColumn(i).setCellRenderer(new ColorCellRenderer());
    }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel11 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        txtFolio = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        txtAnioNac = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        btnBuscar = new javax.swing.JButton();
        jLabel8 = new javax.swing.JLabel();
        txtNombre = new javax.swing.JTextField();
        jLabel10 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        txtAdeudo = new javax.swing.JTextField();
        txtTotalPagado = new javax.swing.JTextField();
        txtCostoCooperacion = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        btnGenerarPago = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        btnRegresar = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();

        jLabel11.setFont(new java.awt.Font("Segoe UI", 2, 14)); // NOI18N
        jLabel11.setText("Revise el estado de cuenta y proceda con el pago correspondiente ");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel2.setBackground(new java.awt.Color(227, 227, 227));
        jPanel2.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 153), 2, true));
        jPanel2.setForeground(new java.awt.Color(204, 204, 204));

        jLabel2.setFont(new java.awt.Font("Segoe UI Black", 0, 48)); // NOI18N
        jLabel2.setText("COOPERACIONES");

        jPanel1.setBackground(new java.awt.Color(227, 227, 227));

        jLabel3.setFont(new java.awt.Font("Segoe UI Black", 0, 14)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(0, 0, 204));
        jLabel3.setText("FOLIO:");

        jLabel4.setFont(new java.awt.Font("Segoe UI Black", 0, 14)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(0, 0, 204));
        jLabel4.setText("AÑO DE NACIMIENTO:");

        jLabel6.setFont(new java.awt.Font("Segoe UI Black", 0, 14)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(0, 0, 204));
        jLabel6.setText("TOTAL PAGADO:");

        btnBuscar.setBackground(new java.awt.Color(0, 0, 204));
        btnBuscar.setForeground(new java.awt.Color(255, 255, 255));
        btnBuscar.setText("Buscar");
        btnBuscar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscarActionPerformed(evt);
            }
        });

        jLabel8.setFont(new java.awt.Font("Segoe UI Black", 0, 14)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(0, 0, 204));
        jLabel8.setText("NOMBRE:");

        txtNombre.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtNombreActionPerformed(evt);
            }
        });

        jLabel10.setForeground(new java.awt.Color(0, 0, 153));
        jLabel10.setIcon(new javax.swing.ImageIcon(getClass().getResource("/vistas/imagenes/buscar.png"))); // NOI18N

        jLabel9.setFont(new java.awt.Font("Segoe UI Black", 0, 14)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(0, 0, 204));
        jLabel9.setText("ADEUDO:");

        txtTotalPagado.setEditable(false);
        txtTotalPagado.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtTotalPagadoActionPerformed(evt);
            }
        });

        jLabel5.setFont(new java.awt.Font("Segoe UI Black", 0, 14)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(0, 0, 204));
        jLabel5.setText("MONTO A PAGAR:   $");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel6)
                            .addComponent(jLabel9))
                        .addGap(58, 58, 58))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(jLabel5)
                        .addGap(26, 26, 26)))
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(txtAdeudo, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtTotalPagado, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtCostoCooperacion, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(50, 50, 50))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 83, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, 256, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jLabel4)
                .addGap(18, 18, 18)
                .addComponent(txtAnioNac))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(txtFolio, javax.swing.GroupLayout.PREFERRED_SIZE, 92, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel10)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addGap(56, 56, 56)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel10, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel3)
                        .addComponent(txtFolio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnBuscar)))
                .addGap(32, 32, 32)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel8)
                    .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(27, 27, 27)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(txtAnioNac, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel9)
                    .addComponent(txtAdeudo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(txtTotalPagado, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(txtCostoCooperacion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(108, Short.MAX_VALUE))
        );

        btnGenerarPago.setBackground(new java.awt.Color(0, 51, 204));
        btnGenerarPago.setForeground(new java.awt.Color(255, 255, 255));
        btnGenerarPago.setText("GENERAR PAGO");
        btnGenerarPago.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGenerarPagoActionPerformed(evt);
            }
        });

        jTable1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 204), 2));
        jTable1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "AÑO", "CASTILLO A", "CASTILLO B", "MUSICA A", "MUSICA B", "OTROS"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, true, true, true, true, true
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jTable1.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jTable1.setSelectionForeground(new java.awt.Color(0, 102, 255));
        jScrollPane1.setViewportView(jTable1);

        btnRegresar.setForeground(new java.awt.Color(0, 0, 153));
        btnRegresar.setText("Regresar");
        btnRegresar.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 153), 2));
        btnRegresar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegresarActionPerformed(evt);
            }
        });

        jLabel1.setFont(new java.awt.Font("Segoe UI", 2, 12)); // NOI18N
        jLabel1.setText("Gestiona y procede al pago correspondiente de las cooperacion ciudadana");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 469, Short.MAX_VALUE)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGap(18, 18, 18)
                                .addComponent(btnRegresar, javax.swing.GroupLayout.PREFERRED_SIZE, 104, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(29, 29, 29)
                                .addComponent(btnGenerarPago)
                                .addGap(0, 0, Short.MAX_VALUE))))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 418, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGap(6, 6, 6)
                                .addComponent(jLabel1)))
                        .addGap(180, 180, 180))))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(32, 32, 32)
                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel1)
                .addGap(48, 48, 48)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 340, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(btnRegresar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnGenerarPago, javax.swing.GroupLayout.DEFAULT_SIZE, 38, Short.MAX_VALUE)))
                    .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(14, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnRegresarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegresarActionPerformed
        new Dashboard().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnRegresarActionPerformed

    private void txtTotalPagadoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtTotalPagadoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtTotalPagadoActionPerformed

    private void txtNombreActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNombreActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtNombreActionPerformed

    private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarActionPerformed
        String folioText = txtFolio.getText().trim();

    if (folioText.isEmpty()) {
        Mensajes.error(this, "Ingrese el folio");
        return;
    }

    if (!folioText.matches("\\d+")) {
        Mensajes.error(this, "El folio debe contener solo números");
        return;
    }

    buscarYMostrarUsuario(folioText);
        buscarYMostrarUsuario(txtFolio.getText());
    }//GEN-LAST:event_btnBuscarActionPerformed

    private void btnGenerarPagoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGenerarPagoActionPerformed
         String folioText = txtFolio.getText().trim();
    if (folioText.isEmpty()) {
        Mensajes.error(this, "Ingrese el folio");
        return;
    }

    int folio;
    try {
        folio = Integer.parseInt(folioText);
    } catch (NumberFormatException e) {
        Mensajes.error(this, "El folio debe ser un número");
        return;
    }

    // OBTENER EL PAGO INGRESADO
    String cantidadStr = txtCostoCooperacion.getText().trim();

    if (!cantidadStr.matches("\\d+")) {
        Mensajes.error(this, "Ingrese solo números, sin signos. Ejemplo: 600");
        return;
    }

    BigDecimal pago = new BigDecimal(cantidadStr);

    if (pago.compareTo(BigDecimal.ZERO) <= 0) {
        Mensajes.error(this, "Ingrese una cantidad mayor a 0");
        return;
    }

    // PAGAR SEGÚN EL MONTO INGRESADO
    pagarCantidad(pago);

    // SUMAR A totalCoop
    actualizarTotalCoop(folio, pago);
    
    // ==== ACTUALIZAR ADEUDO Y TOTAL PAGADO EN LA INTERFAZ ====

BigDecimal totalPagadoActual = new BigDecimal(txtTotalPagado.getText());
BigDecimal adeudoActual = new BigDecimal(txtAdeudo.getText());

// Sumar al total pagado
BigDecimal nuevoTotalPagado = totalPagadoActual.add(pago);

// Restar del adeudo
BigDecimal nuevoAdeudo = adeudoActual.subtract(pago);

// Evitar adeudos negativos
if (nuevoAdeudo.compareTo(BigDecimal.ZERO) < 0) {
    nuevoAdeudo = BigDecimal.ZERO;
}

// Actualizar campos visuales
txtTotalPagado.setText(nuevoTotalPagado.toString());
txtAdeudo.setText(nuevoAdeudo.toString());


    Mensajes.exito(this, "Pago marcado correctamente.");
    }//GEN-LAST:event_btnGenerarPagoActionPerformed

    private void buscarYMostrarUsuario(String folioText) {
        if (!folioText.matches("\\d+")) {
        Mensajes.error(this, "El folio debe ser numérico");
        return;
    }

    int folio = Integer.parseInt(folioText);

    new Thread(() -> {
        Usuario usuario = buscarUsuario(folio);
        CuentaUsuario cuenta = obtenerCuentaUsuario(folio, "FAENA");

        SwingUtilities.invokeLater(() -> {
            if (usuario == null) {
                Mensajes.error(this, "No se encontró usuario con folio " + folio);
                limpiarCampos();
                return;
            }

            txtNombre.setText(usuario.getNombre() != null ? usuario.getNombre() : "");
            txtTotalPagado.setText(usuario.getPagocoop() + "");

            if (usuario.getFechaNacimiento() != null) {
                txtAnioNac.setText(usuario.getFechaNacimiento().format(formatter));

                BigDecimal totalPagado = cuenta != null ? cuenta.getTotalPago() : BigDecimal.ZERO;
                llenarTablaFaenas(usuario.getFechaNacimiento(), totalPagado);

            } else {
                txtAnioNac.setText("");
                Mensajes.error(this, "El usuario no tiene fecha de nacimiento registrada");
            }
        });
    }).start();
    }

    private void calcularDeudaCooperaciones(Usuario user) {

    }

    private void limpiarCampos() {
        txtNombre.setText("");
        txtAnioNac.setText("");
        txtAdeudo.setText("100");
        ((DefaultTableModel) jTable1.getModel()).setRowCount(0);
    }

    private void llenarTablaFaenas(LocalDate fechaNacimiento, BigDecimal totalPagado) {
        // Convertimos el LocalDate a String
        String fechaTexto = fechaNacimiento.format(formatter);
        String fecha18 = Mtd.fechaMayoriaEdad(fechaTexto);
        String[] meses = Mtd.generarMesesTranscurridos(fecha18);

        DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
        model.setRowCount(0);

        BigDecimal restante = totalPagado;
        //jTable1.getColumnModel().getColumn(2).setCellRenderer(new FAENAS.ColorCellRenderer());
        Set<String> aniosUsados = new HashSet<>();

        for (String mesAño : meses) {
            String[] partes = mesAño.split(" ");
            String mes = partes[0];
            String año = partes[1];

            // Si el año ya fue procesado, lo saltamos
            if (aniosUsados.contains(año)) {
                continue; // pasa al siguiente mesAño
            }

            // Marcamos el año como ya usado
            aniosUsados.add(año);

            // Esto imprime el valor del año, no el texto "año"
            char estado = restante.compareTo(BigDecimal.valueOf(100)) >= 0 ? 'O' : 'X';
            char pago;

            if (completarPago(100.3)) {
                pago = '0';
            } else {
                pago = 'X';
            }

            restante = restante.subtract(BigDecimal.valueOf(100));

            // Solo se agrega una fila por año
            model.addRow(new Object[]{año, pago, pago, pago, pago, pago});

        }
        int anioDeuda = aniosUsados.size();
        System.out.println("año" + anioDeuda);
        txtAdeudo.setText(anioDeuda * 1800 + "");

    }

    private Boolean completarPago(Double Pago) {
        return false;
    }

    private Usuario buscarUsuario(int folio) {
        String sql = "SELECT nombre, fecha_nacimiento FROM usuarios WHERE id = ?";
        try (java.sql.Connection con = new DataBaseConnection().getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, folio);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Usuario u = new Usuario();
                    u.setNombre(rs.getString("nombre"));
                    java.sql.Date fecha = rs.getDate("fecha_nacimiento");
                    if (fecha != null) {
                        u.setFechaNacimiento(fecha.toLocalDate());
                    }
                    return u;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            Mensajes.error(this, "Error al buscar usuario: " + e.getMessage());
        }
        return null;
    }

    private CuentaUsuario obtenerCuentaUsuario(int usuarioId, String tipo) {
        String sql = "SELECT id, total_pago, total_deuda FROM cuentas_usuario WHERE usuario_id = ? AND tipo = ?";
        try (java.sql.Connection con = new DataBaseConnection().getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, usuarioId);
            ps.setString(2, tipo);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    CuentaUsuario cuenta = new CuentaUsuario();
                    cuenta.setId(rs.getInt("id"));
                    cuenta.setTotalPago(rs.getBigDecimal("total_pago"));
                    cuenta.setTotalDeuda(rs.getBigDecimal("total_deuda"));
                    return cuenta;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    private void actualizarTotalCoop(int folio, BigDecimal cantidad) {
    String sql = "UPDATE usuarios SET \"totalCoop\" = COALESCE(\"totalCoop\", 0) + ? WHERE id = ?";
    try (java.sql.Connection con = new DataBaseConnection().getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setBigDecimal(1, cantidad);
        ps.setInt(2, folio);
        ps.executeUpdate();

    } catch (SQLException e) {
        e.printStackTrace();
        Mensajes.error(this, "Error al actualizar totalCoop: " + e.getMessage());
    }
}
    
    private boolean pagarUnAnio() {
    DefaultTableModel model = (DefaultTableModel) jTable1.getModel();

    for (int row = 0; row < model.getRowCount(); row++) {

        // Convertimos SIEMPRE a String para evitar ClassCastException
        String castilloA = String.valueOf(model.getValueAt(row, 1));

        // Si esta fila tiene adeudo (X)
        if ("X".equalsIgnoreCase(castilloA)) {

            // Marca toda la fila como pagada
            model.setValueAt("O", row, 1);
            model.setValueAt("O", row, 2);
            model.setValueAt("O", row, 3);
            model.setValueAt("O", row, 4);
            model.setValueAt("O", row, 5);

            return true;
        }
    }

    return false;
}
    
    private boolean pagarCantidad(BigDecimal cantidad) {

    DefaultTableModel model = (DefaultTableModel) jTable1.getModel();

    // Costos por columna
    int[] costos = {400, 400, 400, 400, 200};

    for (int row = 0; row < model.getRowCount(); row++) {

        for (int col = 1; col <= 5; col++) {

            String valorActual = String.valueOf(model.getValueAt(row, col));

            // Si ya está pagado, saltar
            if ("O".equalsIgnoreCase(valorActual)) continue;

            int costoCampo = costos[col - 1];

            // Si alcanza para pagar este campo
            if (cantidad.compareTo(BigDecimal.valueOf(costoCampo)) >= 0) {

                // Marcar pagado
                model.setValueAt("O", row, col);

                // Restar costo de la cantidad
                cantidad = cantidad.subtract(BigDecimal.valueOf(costoCampo));

            } else {
                // No alcanza para pagar esta casilla
                return true;
            }
        }
    }

    return true;
}

    class ColorCellRenderer extends javax.swing.table.DefaultTableCellRenderer {

    @Override
    public java.awt.Component getTableCellRendererComponent(
            javax.swing.JTable table, Object value, boolean isSelected,
            boolean hasFocus, int row, int column) {

        super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);

        // Convertir a String siempre
        String val = String.valueOf(value);

        // SOLO columnas de pago (1 a 5)
        if (column >= 1 && column <= 5) {

            if ("O".equalsIgnoreCase(val)) {       // PAGADO
                setBackground(new java.awt.Color(0, 200, 0)); // VERDE
                setForeground(java.awt.Color.WHITE);
            } 
            else if ("X".equalsIgnoreCase(val)) {  // PENDIENTE
                setBackground(new java.awt.Color(220, 0, 0)); // ROJO
                setForeground(java.awt.Color.WHITE);
            } 
            else {
                setBackground(java.awt.Color.WHITE);
                setForeground(java.awt.Color.BLACK);
            }
        } else {
            // Columna del año
            setBackground(java.awt.Color.WHITE);
            setForeground(java.awt.Color.BLACK);
        }

        return this;
    }
}

    
    public static void main(String args[]) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;

                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(COOPERACIONES.class
                    .getName()).log(java.util.logging.Level.SEVERE, null, ex);

        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(COOPERACIONES.class
                    .getName()).log(java.util.logging.Level.SEVERE, null, ex);

        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(COOPERACIONES.class
                    .getName()).log(java.util.logging.Level.SEVERE, null, ex);

        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(COOPERACIONES.class
                    .getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new COOPERACIONES().setVisible(true);
            }
        });
    }


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBuscar;
    private javax.swing.JButton btnGenerarPago;
    private javax.swing.JButton btnRegresar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JTextField txtAdeudo;
    private javax.swing.JTextField txtAnioNac;
    private javax.swing.JTextField txtCostoCooperacion;
    private javax.swing.JTextField txtFolio;
    private javax.swing.JTextField txtNombre;
    private javax.swing.JTextField txtTotalPagado;
    // End of variables declaration//GEN-END:variables
}

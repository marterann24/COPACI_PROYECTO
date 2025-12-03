package views;

import Model.Usuario;
import Model.CuentaUsuario;
import Model.MovimientoCuenta;
import cjb.ci.Mensajes;
import copaci_proyecto.Mtd;
import java.awt.Color;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;
import DB.DataBaseConnection;
import java.awt.Component;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;

public class FAENAS extends javax.swing.JFrame {

    //Formato para fecha
    private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public FAENAS() {
        initComponents();
        jTable1.getColumnModel().getColumn(2).setCellRenderer(new PagoCellRenderer());
           DefaultTableModel modelo = (DefaultTableModel) jTable1.getModel();
        // Eliminar todas las filas mientras existan
        while (modelo.getRowCount() > 0) {
            modelo.removeRow(0); // Siempre se elimina la primera fila hasta que la tabla esté vacía [9]
        }
        // Refresca la tabla
        jTable1.revalidate();
        jTable1.repaint();
        // Costo mensual fijo
        txtCostoMes.setText("100");
        txtCostoMes.setEditable(false);

        // Adeudo solo informativo
        txtAdeudo.setEditable(false);

        
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        txtCostoMes = new javax.swing.JTextField();
        jTextField2 = new javax.swing.JTextField();
        txtAdeudo = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        txtNombre = new javax.swing.JTextField();
        txtAnioNac = new javax.swing.JTextField();
        btnBuscar = new javax.swing.JButton();
        jLabel7 = new javax.swing.JLabel();
        txtMontoPago = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        txtTotalPagado = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jLabel6 = new javax.swing.JLabel();
        btnRegresar = new javax.swing.JButton();
        btnGenerarpago = new javax.swing.JButton();
        jLabel10 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(227, 227, 227));
        jPanel1.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 153), 2, true));

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));

        txtCostoMes.setText("$100");
        txtCostoMes.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 153), 2, true));
        txtCostoMes.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtCostoMesActionPerformed(evt);
            }
        });

        jTextField2.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 153), 2, true));
        jTextField2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField2ActionPerformed(evt);
            }
        });

        txtAdeudo.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 153), 2, true));
        txtAdeudo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtAdeudoActionPerformed(evt);
            }
        });

        jLabel1.setFont(new java.awt.Font("Segoe UI Black", 0, 12)); // NOI18N
        jLabel1.setText("FOLIO:");

        jLabel2.setFont(new java.awt.Font("Segoe UI Black", 0, 12)); // NOI18N
        jLabel2.setText("MONTO A PAGAR:");

        jLabel3.setFont(new java.awt.Font("Segoe UI Black", 0, 12)); // NOI18N
        jLabel3.setText("COSTO MENSUAL");

        jLabel4.setFont(new java.awt.Font("Segoe UI Black", 0, 12)); // NOI18N
        jLabel4.setText("AÑO DE NACIMIENTO: ");

        jLabel5.setFont(new java.awt.Font("Segoe UI Black", 0, 12)); // NOI18N
        jLabel5.setText("NOMBRE:");

        txtNombre.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 153), 2, true));
        txtNombre.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtNombreActionPerformed(evt);
            }
        });

        txtAnioNac.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 153), 2, true));
        txtAnioNac.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtAnioNacActionPerformed(evt);
            }
        });

        btnBuscar.setBackground(new java.awt.Color(0, 0, 153));
        btnBuscar.setForeground(new java.awt.Color(255, 255, 255));
        btnBuscar.setText("Buscar");
        btnBuscar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscarActionPerformed(evt);
            }
        });

        jLabel7.setFont(new java.awt.Font("Segoe UI Black", 0, 12)); // NOI18N
        jLabel7.setText("ADEUDO:");

        txtMontoPago.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 153), 2, true));
        txtMontoPago.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtMontoPagoActionPerformed(evt);
            }
        });

        jLabel8.setFont(new java.awt.Font("Segoe UI Black", 0, 12)); // NOI18N
        jLabel8.setText("TOTAL PAGADO:");

        txtTotalPagado.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 153), 2, true));
        txtTotalPagado.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtTotalPagadoActionPerformed(evt);
            }
        });

        jLabel9.setText("mes(es)");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(21, 21, 21)
                        .addComponent(jLabel5))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(20, 20, 20)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel3)
                                    .addComponent(txtCostoMes, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel2Layout.createSequentialGroup()
                                        .addGap(54, 54, 54)
                                        .addComponent(txtTotalPagado, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(jPanel2Layout.createSequentialGroup()
                                        .addGap(45, 45, 45)
                                        .addComponent(jLabel8)))))))
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(jLabel4)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(txtAnioNac, javax.swing.GroupLayout.PREFERRED_SIZE, 143, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(0, 0, Short.MAX_VALUE))))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(57, 57, 57)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(jLabel7)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(txtAdeudo, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(0, 0, Short.MAX_VALUE)))))
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addComponent(btnBuscar))
                    .addComponent(jLabel2)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(txtMontoPago, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel9)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(jLabel4)
                    .addComponent(jLabel1))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtAnioNac, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnBuscar))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel3)
                        .addComponent(jLabel8)
                        .addComponent(jLabel2))
                    .addComponent(jLabel7))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtMontoPago, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel9)
                            .addComponent(txtCostoMes, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtAdeudo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(10, 10, 10))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                        .addComponent(txtTotalPagado, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap())))
        );

        jTable1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null}
            },
            new String [] {
                "MES", "AÑO", "PAGADO"
            }
        ));
        jScrollPane1.setViewportView(jTable1);

        jLabel6.setFont(new java.awt.Font("Segoe UI Black", 1, 36)); // NOI18N
        jLabel6.setText("FAENAS");

        btnRegresar.setFont(new java.awt.Font("Segoe UI Black", 0, 14)); // NOI18N
        btnRegresar.setText("Regresar");
        btnRegresar.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 153), 2, true));
        btnRegresar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegresarActionPerformed(evt);
            }
        });

        btnGenerarpago.setBackground(new java.awt.Color(0, 0, 204));
        btnGenerarpago.setForeground(new java.awt.Color(255, 255, 255));
        btnGenerarpago.setText("GENERAR PAGO");
        btnGenerarpago.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGenerarpagoActionPerformed(evt);
            }
        });

        jLabel10.setFont(new java.awt.Font("Segoe UI", 2, 14)); // NOI18N
        jLabel10.setText("Revise el estado de cuenta y proceda con el pago correspondiente ");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addGap(12, 12, 12)
                        .addComponent(jScrollPane1))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(17, 17, 17)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 166, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabel10)
                                .addGap(41, 41, 41)
                                .addComponent(btnRegresar, javax.swing.GroupLayout.PREFERRED_SIZE, 102, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(btnGenerarpago)))
                        .addGap(0, 77, Short.MAX_VALUE)))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addComponent(jLabel6)
                .addGap(6, 6, 6)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabel10)
                                .addGap(32, 32, 32))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(btnGenerarpago, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGap(17, 17, 17)))
                        .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 28, Short.MAX_VALUE)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 328, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(21, 21, 21))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(btnRegresar, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18))))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void txtCostoMesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtCostoMesActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtCostoMesActionPerformed

    private void jTextField2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField2ActionPerformed

    private void txtAdeudoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtAdeudoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtAdeudoActionPerformed

    private void txtNombreActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNombreActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtNombreActionPerformed

    private void txtAnioNacActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtAnioNacActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtAnioNacActionPerformed

    private void btnRegresarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegresarActionPerformed
        new Dashboard().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnRegresarActionPerformed

    private void btnGenerarpagoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGenerarpagoActionPerformed
    String folioText = jTextField2.getText().trim();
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

    // 👉 Cantidad de MESES a pagar
    String mesesText = txtMontoPago.getText().trim();
    if (mesesText.isEmpty()) {
        Mensajes.error(this, "Ingrese cuántos meses desea pagar");
        return;
    }

    int meses;
    try {
        meses = Integer.parseInt(mesesText);
    } catch (NumberFormatException e) {
        Mensajes.error(this, "Los meses deben ser un número entero");
        return;
    }

    if (meses <= 0) {
        Mensajes.error(this, "La cantidad de meses debe ser mayor que 0");
        return;
    }

    BigDecimal cien = BigDecimal.valueOf(100);
    BigDecimal monto = cien.multiply(BigDecimal.valueOf(meses));

    // 👉 Validar que no pague más del adeudo actual
    BigDecimal adeudoActual = BigDecimal.ZERO;
    try {
        if (!txtAdeudo.getText().trim().isEmpty()) {
            adeudoActual = new BigDecimal(txtAdeudo.getText().trim());
        }
    } catch (Exception e) {}

    if (monto.compareTo(adeudoActual) > 0) {
        Mensajes.error(this, "No puede pagar más de lo que debe. Adeudo actual: " + adeudoActual);
        return;
    }

    // 👉 PROCESAR PAGO EN HILO SECUNDARIO
    new Thread(() -> {
        boolean success = generarPago(folio, "FAENA", monto, "Pago de faenas");

        SwingUtilities.invokeLater(() -> {
            if (!success) {
                Mensajes.error(this, "Error al generar pago");
                return;
            }

            // 1️⃣ MARCAR EN TABLA LOS MESES PAGADOS
            aplicarPagoATabla(meses);

            // 2️⃣ RECALCULAR ADEUDO SEGÚN LOS X RESTANTES
            BigDecimal nuevaDeuda = calcularDeudaFaenasTabla();
            txtAdeudo.setText(nuevaDeuda.toString());

            // 3️⃣ SUMAR AL TOTAL PAGADO
            BigDecimal totalActual = new BigDecimal(txtTotalPagado.getText());
            BigDecimal nuevoTotal = totalActual.add(monto);
            txtTotalPagado.setText(nuevoTotal.toString());

            // 4️⃣ GUARDAR NUEVO TOTAL EN BD
            actualizarTotalFaenasBD(folio, nuevoTotal);

            // 5️⃣ LIMPIAR CAMPO
            txtMontoPago.setText("");

            Mensajes.exito(this, "Pago aplicado correctamente");
        });
    }).start();
      
    }//GEN-LAST:event_btnGenerarpagoActionPerformed


    private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarActionPerformed
        String folioText = jTextField2.getText().trim();

    if (folioText.isEmpty()) {
        Mensajes.error(this, "Ingrese el folio");
        return;
    }

    if (!folioText.matches("\\d+")) {
        Mensajes.error(this, "El folio debe contener solo números");
        return;
    }
        buscarYMostrarUsuario(jTextField2.getText().trim());
    }//GEN-LAST:event_btnBuscarActionPerformed

    private void txtMontoPagoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtMontoPagoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtMontoPagoActionPerformed

    private void txtTotalPagadoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtTotalPagadoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtTotalPagadoActionPerformed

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

            if (usuario.getFechaNacimiento() != null) {

                txtAnioNac.setText(usuario.getFechaNacimiento().format(formatter));

                BigDecimal totalPagado = cuenta != null ? cuenta.getTotalPago() : BigDecimal.ZERO;
                txtTotalPagado.setText(totalPagado.toString());

                llenarTablaFaenas(usuario.getFechaNacimiento(), totalPagado);

                BigDecimal deuda = calcularDeudaFaenasTabla();
                txtAdeudo.setText(deuda.toString());

                txtCostoMes.setText("100");

            } else {
                txtAnioNac.setText("");
                Mensajes.error(this, "El usuario no tiene fecha de nacimiento registrada");
                limpiarCampos();
            }
        });
    }).start();
    }
    
    private BigDecimal calcularDeudaFaenasTabla() {
    DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
    int mesesAdeudo = 0;

    for (int i = 0; i < model.getRowCount(); i++) {
        String estado = String.valueOf(model.getValueAt(i, 2));
        if ("X".equalsIgnoreCase(estado)) {
            mesesAdeudo++;
        }
    }

    return BigDecimal.valueOf(mesesAdeudo * 100L);
}

    private void llenarTablaFaenas(LocalDate fechaNacimiento, BigDecimal totalPagado) {

    String fechaTexto = fechaNacimiento.format(formatter);
    String fecha18 = Mtd.fechaMayoriaEdad(fechaTexto);
    String[] meses = Mtd.generarMesesTranscurridos(fecha18);

    DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
    model.setRowCount(0);

    BigDecimal restante = totalPagado;

    for (String mesAño : meses) {
        String[] partes = mesAño.split(" ");
        String mes = partes[0];
        String año = partes[1];

        char estado = 'X';

        if (restante.compareTo(BigDecimal.valueOf(100)) >= 0) {
            estado = 'O';
            restante = restante.subtract(BigDecimal.valueOf(100));
        }

        model.addRow(new Object[]{mes, año, estado});
    }
}


    private Usuario buscarUsuario(int folio) {
        String sql = "SELECT nombre, fecha_nacimiento FROM usuarios WHERE id = ?";
        try (Connection con = new DataBaseConnection().getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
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

    private boolean generarPago(int usuarioId, String tipo, BigDecimal monto, String descripcion) {
        Connection con = null;
        try {
            con = new DataBaseConnection().getConnection();
            con.setAutoCommit(false);

            CuentaUsuario cuenta = obtenerCuentaUsuario(usuarioId, tipo);
            int cuentaId;
            BigDecimal totalPagoActual;
            BigDecimal totalDeudaActual;

            if (cuenta == null) {
                String sqlInsert = "INSERT INTO cuentas_usuario (usuario_id, tipo, total_pago, total_deuda) VALUES (?, ?, 0, 0) RETURNING id";
                PreparedStatement ps = con.prepareStatement(sqlInsert);
                ps.setInt(1, usuarioId);
                ps.setString(2, tipo);
                ResultSet rs = ps.executeQuery();
                rs.next();
                cuentaId = rs.getInt("id");
                totalPagoActual = BigDecimal.ZERO;
                totalDeudaActual = BigDecimal.ZERO;
            } else {
                cuentaId = cuenta.getId();
                totalPagoActual = cuenta.getTotalPago();
                totalDeudaActual = cuenta.getTotalDeuda();
            }

            BigDecimal nuevoTotalPago = totalPagoActual.add(monto);

            String sqlUpdate = "UPDATE cuentas_usuario SET total_pago = ? WHERE id = ?";
            PreparedStatement psUpdate = con.prepareStatement(sqlUpdate);
            psUpdate.setBigDecimal(1, nuevoTotalPago);
            psUpdate.setInt(2, cuentaId);
            psUpdate.executeUpdate();

            MovimientoCuenta movimiento = new MovimientoCuenta();
            movimiento.setCuentaId(cuentaId);
            movimiento.setFecha(LocalDate.now());
            movimiento.setTipoMovimiento('A');
            movimiento.setMonto(monto);
            movimiento.setDescripcion(descripcion);

            String sqlMov = "INSERT INTO movimientos_cuenta (cuenta_id, fecha, tipo_movimiento, monto, descripcion) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement psMov = con.prepareStatement(sqlMov);
            psMov.setInt(1, movimiento.getCuentaId());
            psMov.setDate(2, java.sql.Date.valueOf(movimiento.getFecha()));
            psMov.setString(3, String.valueOf(movimiento.getTipoMovimiento()));
            psMov.setBigDecimal(4, movimiento.getMonto());
            psMov.setString(5, movimiento.getDescripcion());
            psMov.executeUpdate();

            con.commit();
            return true;
        } catch (SQLException e) {
            if (con != null) {
                try {
                    con.rollback();
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
            e.printStackTrace();
            return false;
        } finally {
            if (con != null) {
                try {
                    con.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    private CuentaUsuario obtenerCuentaUsuario(int usuarioId, String tipo) {
        String sql = "SELECT id, total_pago, total_deuda FROM cuentas_usuario WHERE usuario_id = ? AND tipo = ?";
        try (Connection con = new DataBaseConnection().getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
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
        
    private void limpiarCampos() {
        txtNombre.setText("");
        txtAnioNac.setText("");
        txtAdeudo.setText("100");
        txtCostoMes.setText("");
        ((DefaultTableModel) jTable1.getModel()).setRowCount(0);
    }
    

    private void aplicarPagoATabla(int mesesAPagar) {
    DefaultTableModel model = (DefaultTableModel) jTable1.getModel();

    for (int i = 0; i < model.getRowCount() && mesesAPagar > 0; i++) {
        String estado = String.valueOf(model.getValueAt(i, 2));

        if ("X".equalsIgnoreCase(estado)) {
            model.setValueAt("O", i, 2);
            mesesAPagar--;
        }
    }
}
    
    private void actualizarTotalFaenasBD(int folio, BigDecimal nuevoTotal) {
    String sql = "UPDATE cuentas_usuario SET total_pago = ? WHERE usuario_id = ? AND tipo = 'FAENA'";

    try (Connection con = new DataBaseConnection().getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setBigDecimal(1, nuevoTotal);
        ps.setInt(2, folio);
        ps.executeUpdate();

    } catch (SQLException e) {
        e.printStackTrace();
        Mensajes.error(this, "Error al actualizar total de faenas: " + e.getMessage());
    }
}

    
    public class PagoCellRenderer extends javax.swing.table.DefaultTableCellRenderer {

    @Override
    public java.awt.Component getTableCellRendererComponent(
            javax.swing.JTable table, Object value, boolean isSelected,
            boolean hasFocus, int row, int column) {

        super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);

        String val = String.valueOf(value);

        // Solo colorear si es O o X
        if ("O".equalsIgnoreCase(val)) {
            setBackground(new java.awt.Color(0, 180, 0)); // VERDE
            setForeground(java.awt.Color.WHITE);
        } else if ("X".equalsIgnoreCase(val)) {
            setBackground(new java.awt.Color(200, 0, 0)); // ROJO
            setForeground(java.awt.Color.WHITE);
        } else {
            setBackground(java.awt.Color.WHITE);
            setForeground(java.awt.Color.BLACK);
        }

        return this;
    }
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
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(FAENAS.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(FAENAS.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(FAENAS.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(FAENAS.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new FAENAS().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBuscar;
    private javax.swing.JButton btnGenerarpago;
    private javax.swing.JButton btnRegresar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JTextField jTextField2;
    private javax.swing.JTextField txtAdeudo;
    private javax.swing.JTextField txtAnioNac;
    private javax.swing.JTextField txtCostoMes;
    private javax.swing.JTextField txtMontoPago;
    private javax.swing.JTextField txtNombre;
    private javax.swing.JTextField txtTotalPagado;
    // End of variables declaration//GEN-END:variables
}

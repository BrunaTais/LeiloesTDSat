/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package View;

/**
 *
 * @author Bruna Tais
 */
import static com.mysql.cj.conf.PropertyKey.logger;
import dao.ProdutosDAO;
import model.ProdutosDTO;
import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.HeadlessException;
import java.sql.SQLException;
import java.util.ArrayList;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;

    import javax.swing.table.DefaultTableModel;

    public class listagemVIEW extends JFrame {
        
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(listagemVIEW.class.getName());
    
    public listagemVIEW() {
        initComponents();
        listarProdutos();
    }


    private void listarProdutos() {
        try {
            ProdutosDAO dao = new ProdutosDAO();

            DefaultTableModel model = (DefaultTableModel) listaProdutos.getModel();
            model.setNumRows(0);

            ArrayList<ProdutosDTO> lista = dao.listarProdutos();

            for (ProdutosDTO p : lista) {
                model.addRow(new Object[]{
                    p.getId(),
                    p.getNome(),
                    p.getValor(),
                    p.getStatus()
                });
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro ao listar produtos: " + e.getMessage());
        }
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        btnVoltar = new javax.swing.JButton();
        btnExcluir = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        listaProdutos = new javax.swing.JTable();
        jLabel1 = new javax.swing.JLabel();
        btnEditar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        btnVoltar.setText("Voltar início");
        btnVoltar.addActionListener(this::btnVoltarActionPerformed);

        btnExcluir.setText("Excluir");
        btnExcluir.addActionListener(this::btnExcluirActionPerformed);

        listaProdutos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "ID", "Nome", "Valor", "Status"
            }
        ));
        jScrollPane1.setViewportView(listaProdutos);

        jLabel1.setFont(new java.awt.Font("Lucida Fax", 0, 18)); // NOI18N
        jLabel1.setText("Lista de Produtos Vendidos");

        btnEditar.setText("Editar");
        btnEditar.addActionListener(this::btnEditarActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnVoltar, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnEditar, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnExcluir, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(6, 6, 6))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 603, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(19, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(jLabel1)
                .addGap(199, 199, 199))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addComponent(jLabel1)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 312, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 32, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnVoltar)
                    .addComponent(btnExcluir)
                    .addComponent(btnEditar))
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnExcluirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExcluirActionPerformed

        int linha = listaProdutos.getSelectedRow();
        if (linha == -1) {
            JOptionPane.showMessageDialog(this, "Selecione um produto na tabela.");
            return;
        }

        int id = Integer.parseInt(listaProdutos.getValueAt(linha, 0).toString());
        int confirma = JOptionPane.showConfirmDialog(this,
                "Deseja excluir o produto de ID " + id + "?",
                "Confirmar exclusão", JOptionPane.YES_NO_OPTION);

        if (confirma == JOptionPane.YES_OPTION) {
            try {
                new ProdutosDAO().excluirProduto(id);
                JOptionPane.showMessageDialog(this, "Produto excluído com sucesso!");
                listarProdutos();
            } catch (HeadlessException | SQLException e) {
                JOptionPane.showMessageDialog(this, "Erro ao excluir produto: " + e.getMessage());
            }
        }
            // TODO add your handling code here:
    }//GEN-LAST:event_btnExcluirActionPerformed

    private void editarProduto() {
        int linha = listaProdutos.getSelectedRow();
        if (linha == -1) {
            JOptionPane.showMessageDialog(this, "Selecione um produto para editar.");
            return;
        }

        int id = Integer.parseInt(listaProdutos.getValueAt(linha, 0).toString());
        String nomeAtual = listaProdutos.getValueAt(linha, 1).toString();
        String valorAtual = listaProdutos.getValueAt(linha, 2).toString();
        String statusAtual = listaProdutos.getValueAt(linha, 3).toString();

        String novoNome = JOptionPane.showInputDialog(this, "Novo nome:", nomeAtual);
        if (novoNome == null || novoNome.trim().isEmpty()) {
            return;
        }

        String novoValor = JOptionPane.showInputDialog(this, "Novo valor:", valorAtual);
        if (novoValor == null || novoValor.trim().isEmpty()) {
            return;
        }

        String novoStatus = JOptionPane.showInputDialog(this, "Novo status:", statusAtual);
        if (novoStatus == null || novoStatus.trim().isEmpty()) {
            return;
        }

        try {
            ProdutosDTO dto = new ProdutosDTO();
            dto.setId(id);
            dto.setNome(novoNome.trim());
            dto.setValor(Integer.parseInt(novoValor.trim()));
            dto.setStatus(novoStatus.trim());

            new ProdutosDAO().atualizarProduto(dto);
            JOptionPane.showMessageDialog(this, "Produto atualizado com sucesso!");
            listarProdutos();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Informe um valor numérico válido!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro ao editar produto: " + e.getMessage());
        }
    }
    private void btnVoltarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVoltarActionPerformed
    new cadastroVIEW().setVisible(true);
    this.dispose();
   
    }//GEN-LAST:event_btnVoltarActionPerformed

    private void btnEditarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditarActionPerformed
                                                                             
    int linhaSelecionada = listaProdutos.getSelectedRow();

    if (linhaSelecionada == -1) {
        javax.swing.JOptionPane.showMessageDialog(this, "Selecione um produto na tabela para editar.");
        return;
    }

    int id = Integer.parseInt(listaProdutos.getValueAt(linhaSelecionada, 0).toString());
    String nomeAtual = listaProdutos.getValueAt(linhaSelecionada, 1).toString();
    String valorAtual = listaProdutos.getValueAt(linhaSelecionada, 2).toString();

    String novoNome = javax.swing.JOptionPane.showInputDialog(this, "Novo nome do produto:", nomeAtual);
    if (novoNome == null || novoNome.trim().isEmpty()) {
        return;
    }

    String novoValorTexto = javax.swing.JOptionPane.showInputDialog(this, "Novo valor do produto:", valorAtual);
    if (novoValorTexto == null || novoValorTexto.trim().isEmpty()) {
        return;
    }

    try {
        int novoValor = Integer.parseInt(novoValorTexto.trim().replace(",", "."));

        model.ProdutosDTO produto = new model.ProdutosDTO();
        produto.setId(id);
        produto.setNome(novoNome.trim());
        produto.setValor(novoValor);

        dao.ProdutosDAO produtosDao = new dao.ProdutosDAO();
        boolean atualizado = produtosDao.editarProduto(produto);

        if (atualizado) {
            javax.swing.JOptionPane.showMessageDialog(this, "Produto atualizado com sucesso!");
            listarProdutos();
        } else {
            javax.swing.JOptionPane.showMessageDialog(this, "Não foi possível atualizar o produto.");
        }
    } catch (NumberFormatException ex) {
        javax.swing.JOptionPane.showMessageDialog(this, "Digite um valor numérico válido.");
    }

    }//GEN-LAST:event_btnEditarActionPerformed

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
        java.awt.EventQueue.invokeLater(() -> new listagemVIEW().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnEditar;
    private javax.swing.JButton btnExcluir;
    private javax.swing.JButton btnVoltar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable listaProdutos;
    // End of variables declaration//GEN-END:variables
}

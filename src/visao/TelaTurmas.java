package visao;

import controlador.TurmaController;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import modelo.Professor;
import modelo.Turma;

public class TelaTurmas extends javax.swing.JFrame {

    private final TurmaController controller = new TurmaController();

    // guardamos os objetos que estao na tabela e no combo,
    // assim sabemos qual Turma/Professor o usuario escolheu pela posicao
    private List<Turma> turmasNaTabela = new ArrayList<>();
    private List<Professor> professoresNoCombo = new ArrayList<>();

    // 0 = turma nova | maior que 0 = editando a turma com esse id
    private int idSelecionado = 0;

    public TelaTurmas() {
        initComponents();
        setLocationRelativeTo(null);
        carregarProfessores();
        carregarTabela();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTitulo = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        txtIdioma = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        cbNivel = new javax.swing.JComboBox<>();
        jLabel3 = new javax.swing.JLabel();
        txtHorario = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        txtCapacidade = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        cbProfessor = new javax.swing.JComboBox<>();
        btnSalvar = new javax.swing.JButton();
        btnExcluir = new javax.swing.JButton();
        btnLimpar = new javax.swing.JButton();
        jLabel6 = new javax.swing.JLabel();
        txtBusca = new javax.swing.JTextField();
        btnBuscar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblTurmas = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Turmas");

        lblTitulo.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblTitulo.setText("Cadastro de Turmas");

        jLabel1.setText("Idioma:");


        jLabel2.setText("Nível:");

        cbNivel.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Básico", "Intermediário", "Avançado" }));

        jLabel3.setText("Horário:");


        jLabel4.setText("Capacidade:");


        jLabel5.setText("Professor:");

        cbProfessor.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] {  }));

        btnSalvar.setText("Salvar");
        btnSalvar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSalvarActionPerformed(evt);
            }
        });

        btnExcluir.setText("Excluir");
        btnExcluir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnExcluirActionPerformed(evt);
            }
        });

        btnLimpar.setText("Limpar");
        btnLimpar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimparActionPerformed(evt);
            }
        });

        jLabel6.setText("Buscar por idioma:");


        btnBuscar.setText("Buscar");
        btnBuscar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscarActionPerformed(evt);
            }
        });

        tblTurmas.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Idioma", "Nível", "Horário", "Professor", "Vagas", "Situação"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblTurmas.getTableHeader().setReorderingAllowed(false);
        tblTurmas.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblTurmasMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblTurmas);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblTitulo))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(txtIdioma, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(cbNivel, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(txtHorario, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(txtCapacidade, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(cbProfessor, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnSalvar)
                        .addGap(10, 10, 10)
                        .addComponent(btnExcluir)
                        .addGap(10, 10, 10)
                        .addComponent(btnLimpar))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(txtBusca, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(btnBuscar))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 720, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(20, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(lblTitulo)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(txtIdioma))
                .addGap(12, 12, 12)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(cbNivel))
                .addGap(12, 12, 12)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(txtHorario))
                .addGap(12, 12, 12)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(txtCapacidade))
                .addGap(12, 12, 12)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(cbProfessor))
                .addGap(12, 12, 12)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnSalvar)
                    .addComponent(btnExcluir)
                    .addComponent(btnLimpar))
                .addGap(12, 12, 12)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(txtBusca)
                    .addComponent(btnBuscar))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(20, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnSalvarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSalvarActionPerformed
        try {
            String idioma = txtIdioma.getText();
            String nivel = (String) cbNivel.getSelectedItem();
            String horario = txtHorario.getText();
            String capacidade = txtCapacidade.getText();
            Professor professor = professorSelecionado();

            if (idSelecionado == 0) {
                controller.cadastrarTurma(idioma, nivel, horario, capacidade, professor);
                JOptionPane.showMessageDialog(this, "Turma cadastrada com sucesso!");
            } else {
                controller.atualizarTurma(idSelecionado, idioma, nivel, horario, capacidade, professor);
                JOptionPane.showMessageDialog(this, "Turma atualizada com sucesso!");
            }
            limparFormulario();
            carregarTabela();
        } catch (RuntimeException e) {
            mostrarAviso(e.getMessage());
        }
    }//GEN-LAST:event_btnSalvarActionPerformed

    private void btnExcluirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExcluirActionPerformed
        if (idSelecionado == 0) {
            mostrarAviso("Clique em uma turma da tabela para excluir.");
            return;
        }
        int resposta = JOptionPane.showConfirmDialog(this,
                "Deseja realmente excluir esta turma?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (resposta != JOptionPane.YES_OPTION) {
            return;
        }
        try {
            controller.excluirTurma(idSelecionado);
            JOptionPane.showMessageDialog(this, "Turma excluída com sucesso!");
            limparFormulario();
            carregarTabela();
        } catch (RuntimeException e) {
            mostrarAviso(e.getMessage());
        }
    }//GEN-LAST:event_btnExcluirActionPerformed

    private void btnLimparActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimparActionPerformed
        limparFormulario();
    }//GEN-LAST:event_btnLimparActionPerformed

    private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarActionPerformed
        try {
            preencherTabela(controller.buscarTurmas(txtBusca.getText()));
        } catch (RuntimeException e) {
            mostrarAviso(e.getMessage());
        }
    }//GEN-LAST:event_btnBuscarActionPerformed

    // clicou numa linha da tabela: joga os dados no formulario para editar
    private void tblTurmasMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblTurmasMouseClicked
        int linha = tblTurmas.getSelectedRow();
        if (linha < 0) {
            return;
        }
        Turma turma = turmasNaTabela.get(linha);

        idSelecionado = turma.getId();
        txtIdioma.setText(turma.getIdioma());
        cbNivel.setSelectedItem(turma.getNivel());
        txtHorario.setText(turma.getHorario());
        txtCapacidade.setText(String.valueOf(turma.getCapacidade()));

        // seleciona no combo o professor da turma
        for (int i = 0; i < professoresNoCombo.size(); i++) {
            if (professoresNoCombo.get(i).getId() == turma.getProfessor().getId()) {
                cbProfessor.setSelectedIndex(i);
            }
        }
        btnSalvar.setText("Salvar alterações");
    }//GEN-LAST:event_tblTurmasMouseClicked

    // ---------- metodos auxiliares da tela ----------

    private void carregarTabela() {
        try {
            preencherTabela(controller.listarTurmas());
        } catch (RuntimeException e) {
            mostrarAviso(e.getMessage());
        }
    }

    private void preencherTabela(List<Turma> turmas) {
        turmasNaTabela = turmas;
        DefaultTableModel modelo = (DefaultTableModel) tblTurmas.getModel();
        modelo.setRowCount(0);

        for (Turma t : turmas) {
            modelo.addRow(new Object[]{
                t.getId(),
                t.getIdioma(),
                t.getNivel(),
                t.getHorario(),
                t.getProfessor().getNome(),
                t.getVagasOcupadas() + "/" + t.getCapacidade(),
                t.getSituacao()
            });
        }
    }

    private void carregarProfessores() {
        try {
            professoresNoCombo = controller.listarProfessores();
            cbProfessor.removeAllItems();
            for (Professor p : professoresNoCombo) {
                cbProfessor.addItem(p.getNome() + " (" + p.getIdioma() + ")");
            }
        } catch (RuntimeException e) {
            mostrarAviso(e.getMessage());
        }
    }

    private Professor professorSelecionado() {
        int indice = cbProfessor.getSelectedIndex();
        if (indice < 0) {
            return null;
        }
        return professoresNoCombo.get(indice);
    }

    private void limparFormulario() {
        idSelecionado = 0;
        txtIdioma.setText("");
        cbNivel.setSelectedIndex(0);
        txtHorario.setText("");
        txtCapacidade.setText("");
        if (cbProfessor.getItemCount() > 0) {
            cbProfessor.setSelectedIndex(0);
        }
        tblTurmas.clearSelection();
        btnSalvar.setText("Salvar");
    }

    private void mostrarAviso(String mensagem) {
        JOptionPane.showMessageDialog(this, mensagem, "Atenção", JOptionPane.WARNING_MESSAGE);
    }

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new TelaTurmas().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBuscar;
    private javax.swing.JButton btnExcluir;
    private javax.swing.JButton btnLimpar;
    private javax.swing.JButton btnSalvar;
    private javax.swing.JComboBox<String> cbNivel;
    private javax.swing.JComboBox<String> cbProfessor;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JTable tblTurmas;
    private javax.swing.JTextField txtBusca;
    private javax.swing.JTextField txtCapacidade;
    private javax.swing.JTextField txtHorario;
    private javax.swing.JTextField txtIdioma;
    // End of variables declaration//GEN-END:variables
}

package visao;

import controlador.MatriculaController;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import modelo.Estudante;
import modelo.Matricula;
import modelo.Turma;

public class TelaMatriculas extends javax.swing.JFrame {

    private final MatriculaController controller = new MatriculaController();
    private List<Estudante> estudantesNoCombo = new ArrayList<>();
    private List<Turma> turmasNoCombo = new ArrayList<>();
    private List<Matricula> matriculasNaTabela = new ArrayList<>();

    public TelaMatriculas() {
        initComponents();
        setLocationRelativeTo(null);
        txtData.setText(controller.formatarData(LocalDate.now())); // ja vem com a data de hoje
        carregarCombos();
        carregarTabela();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTitulo = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        cbEstudante = new javax.swing.JComboBox<>();
        jLabel2 = new javax.swing.JLabel();
        cbTurma = new javax.swing.JComboBox<>();
        jLabel3 = new javax.swing.JLabel();
        txtData = new javax.swing.JTextField();
        btnMatricular = new javax.swing.JButton();
        btnEncerrar = new javax.swing.JButton();
        btnAtualizar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblMatriculas = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Matrículas");

        lblTitulo.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblTitulo.setText("Matrículas");

        jLabel1.setText("Estudante:");

        cbEstudante.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] {  }));

        jLabel2.setText("Turma:");

        cbTurma.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] {  }));

        jLabel3.setText("Data (dd/mm/aaaa):");


        btnMatricular.setText("Matricular");
        btnMatricular.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnMatricularActionPerformed(evt);
            }
        });

        btnEncerrar.setText("Encerrar matrícula");
        btnEncerrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEncerrarActionPerformed(evt);
            }
        });

        btnAtualizar.setText("Atualizar listas");
        btnAtualizar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAtualizarActionPerformed(evt);
            }
        });

        tblMatriculas.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Estudante", "Turma", "Data matrícula", "Encerramento", "Situação"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblMatriculas.getTableHeader().setReorderingAllowed(false);
        jScrollPane1.setViewportView(tblMatriculas);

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
                        .addComponent(cbEstudante, javax.swing.GroupLayout.PREFERRED_SIZE, 420, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(cbTurma, javax.swing.GroupLayout.PREFERRED_SIZE, 420, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(txtData, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnMatricular)
                        .addGap(10, 10, 10)
                        .addComponent(btnEncerrar)
                        .addGap(10, 10, 10)
                        .addComponent(btnAtualizar))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 760, javax.swing.GroupLayout.PREFERRED_SIZE)))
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
                    .addComponent(cbEstudante))
                .addGap(12, 12, 12)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(cbTurma))
                .addGap(12, 12, 12)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(txtData))
                .addGap(12, 12, 12)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnMatricular)
                    .addComponent(btnEncerrar)
                    .addComponent(btnAtualizar))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(20, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnMatricularActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMatricularActionPerformed
        try {
            Estudante estudante = estudanteSelecionado();
            Turma turma = turmaSelecionada();
            controller.matricular(estudante, turma, txtData.getText());

            JOptionPane.showMessageDialog(this, "Matrícula registrada com sucesso!");
            carregarCombos();   // as vagas da turma mudaram
            carregarTabela();
        } catch (RuntimeException e) {
            mostrarAviso(e.getMessage());
        }
    }//GEN-LAST:event_btnMatricularActionPerformed

    private void btnEncerrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEncerrarActionPerformed
        int linha = tblMatriculas.getSelectedRow();
        if (linha < 0) {
            mostrarAviso("Clique em uma matrícula da tabela para encerrar.");
            return;
        }
        Matricula matricula = matriculasNaTabela.get(linha);

        int resposta = JOptionPane.showConfirmDialog(this,
                "Encerrar a matrícula de " + matricula.getEstudante().getNome() + "?",
                "Confirmar", JOptionPane.YES_NO_OPTION);
        if (resposta != JOptionPane.YES_OPTION) {
            return;
        }
        try {
            controller.encerrarMatricula(matricula.getId());
            JOptionPane.showMessageDialog(this, "Matrícula encerrada. A vaga foi liberada.");
            carregarCombos();
            carregarTabela();
        } catch (RuntimeException e) {
            mostrarAviso(e.getMessage());
        }
    }//GEN-LAST:event_btnEncerrarActionPerformed

    // recarrega os combos (ex.: depois de cadastrar uma pessoa ou turma nova)
    private void btnAtualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAtualizarActionPerformed
        carregarCombos();
        carregarTabela();
    }//GEN-LAST:event_btnAtualizarActionPerformed

    // ---------- metodos auxiliares da tela ----------

    private void carregarCombos() {
        try {
            estudantesNoCombo = controller.listarEstudantes();
            cbEstudante.removeAllItems();
            for (Estudante e : estudantesNoCombo) {
                cbEstudante.addItem(e.getNome() + " (" + e.getNivel() + ")");
            }

            turmasNoCombo = controller.listarTurmas();
            cbTurma.removeAllItems();
            for (Turma t : turmasNoCombo) {
                cbTurma.addItem(t + " - vagas: " + t.getVagasOcupadas() + "/" + t.getCapacidade()
                        + " - " + t.getSituacao());
            }
        } catch (RuntimeException e) {
            mostrarAviso(e.getMessage());
        }
    }

    private void carregarTabela() {
        try {
            matriculasNaTabela = controller.listarMatriculas();
            DefaultTableModel modelo = (DefaultTableModel) tblMatriculas.getModel();
            modelo.setRowCount(0);

            for (Matricula m : matriculasNaTabela) {
                modelo.addRow(new Object[]{
                    m.getId(),
                    m.getEstudante().getNome(),
                    m.getTurma().toString(),
                    controller.formatarData(m.getDataMatricula()),
                    controller.formatarData(m.getDataEncerramento()),
                    m.getSituacao()
                });
            }
        } catch (RuntimeException e) {
            mostrarAviso(e.getMessage());
        }
    }

    private Estudante estudanteSelecionado() {
        int indice = cbEstudante.getSelectedIndex();
        if (indice < 0) {
            return null;
        }
        return estudantesNoCombo.get(indice);
    }

    private Turma turmaSelecionada() {
        int indice = cbTurma.getSelectedIndex();
        if (indice < 0) {
            return null;
        }
        return turmasNoCombo.get(indice);
    }

    private void mostrarAviso(String mensagem) {
        JOptionPane.showMessageDialog(this, mensagem, "Atenção", JOptionPane.WARNING_MESSAGE);
    }

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new TelaMatriculas().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAtualizar;
    private javax.swing.JButton btnEncerrar;
    private javax.swing.JButton btnMatricular;
    private javax.swing.JComboBox<String> cbEstudante;
    private javax.swing.JComboBox<String> cbTurma;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JTable tblMatriculas;
    private javax.swing.JTextField txtData;
    // End of variables declaration//GEN-END:variables
}

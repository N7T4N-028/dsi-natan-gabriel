package psv;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.sql.Connection;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;

public class FrmVeiculo extends JFrame {

    private final JTextField campoPlaca = new JTextField();
    private final JTextField campoModelo = new JTextField();
    private final JTextField campoFabricante = new JTextField();
    private final JTextField campoAno = new JTextField();
    private final JLabel mensagem = new JLabel(" ");

    private final DefaultTableModel tabelaModelo = new DefaultTableModel(
        new String[]{"Placa", "Modelo", "Fabricante", "Ano"}, 0
    ) {
        @Override
        public boolean isCellEditable(int linha, int coluna) {
            return false;
        }
    };

    private final JTable tabela = new JTable(tabelaModelo);

    public FrmVeiculo() {
        setTitle("Controle de veículos do estacionamento");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel formulario = new JPanel(new GridLayout(4, 2, 8, 8));
        formulario.setBorder(BorderFactory.createTitledBorder("Informações do veículo"));
        formulario.add(new JLabel("Placa:"));
        formulario.add(campoPlaca);
        formulario.add(new JLabel("Modelo:"));
        formulario.add(campoModelo);
        formulario.add(new JLabel("Fabricante:"));
        formulario.add(campoFabricante);
        formulario.add(new JLabel("Ano de fabricação:"));
        formulario.add(campoAno);

        JButton botaoCadastrar = new JButton("Cadastrar");
        JButton botaoAtualizar = new JButton("Atualizar");
        JButton botaoRemover = new JButton("Remover");
        JButton botaoConsultar = new JButton("Consultar");
        JButton botaoNovo = new JButton("Novo / Limpar");
        JButton botaoSair = new JButton("Sair");

        JPanel botoes = new JPanel(new GridLayout(2, 3, 8, 8));
        botoes.add(botaoCadastrar);
        botoes.add(botaoAtualizar);
        botoes.add(botaoRemover);
        botoes.add(botaoConsultar);
        botoes.add(botaoNovo);
        botoes.add(botaoSair);

        JPanel parteSuperior = new JPanel(new BorderLayout(8, 8));
        parteSuperior.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
        parteSuperior.add(formulario, BorderLayout.CENTER);
        parteSuperior.add(botoes, BorderLayout.SOUTH);

        add(parteSuperior, BorderLayout.NORTH);
        add(new JScrollPane(tabela), BorderLayout.CENTER);
        add(mensagem, BorderLayout.SOUTH);

        botaoCadastrar.addActionListener(e -> cadastrar());
        botaoAtualizar.addActionListener(e -> atualizar());
        botaoRemover.addActionListener(e -> remover());
        botaoConsultar.addActionListener(e -> consultar());
        botaoNovo.addActionListener(e -> limpar());
        botaoSair.addActionListener(e -> dispose());

        tabela.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                copiarDaTabela();
            }
        });

        setSize(760, 480);
        setLocationRelativeTo(null);
        consultar();
    }

    private VeiculoBean lerFormulario() {
        VeiculoBean veiculo = new VeiculoBean();
        veiculo.setPlaca(campoPlaca.getText().trim().toUpperCase());
        veiculo.setModelo(campoModelo.getText().trim());
        veiculo.setFabricante(campoFabricante.getText().trim());
        veiculo.setAno(Integer.parseInt(campoAno.getText().trim()));
        return veiculo;
    }

    private boolean validarFormulario(boolean completo) {
        String placa = campoPlaca.getText().trim();
        if (placa.isEmpty()) {
            mensagem.setText("Informe a placa do veículo.");
            campoPlaca.requestFocus();
            return false;
        }
        if (completo && (campoModelo.getText().trim().isEmpty()
                || campoFabricante.getText().trim().isEmpty()
                || campoAno.getText().trim().isEmpty())) {
            mensagem.setText("Preencha todos os dados do veículo.");
            return false;
        }
        if (completo) {
            try {
                int ano = Integer.parseInt(campoAno.getText().trim());
                if (ano < 1900 || ano > 2100) {
                    mensagem.setText("Informe um ano válido entre 1900 e 2100.");
                    return false;
                }
            } catch (NumberFormatException ex) {
                mensagem.setText("O ano deve ser informado apenas com números.");
                campoAno.requestFocus();
                return false;
            }
        }
        return true;
    }

    private void cadastrar() {
        if (!validarFormulario(true)) return;
        try (Connection conexao = Conexao.conectar()) {
            VeiculoDAO dao = new VeiculoDAO(conexao);
            dao.cadastrar(lerFormulario());
            mensagem.setText("Veículo cadastrado.");
            consultar();
            limparCampos();
        } catch (Exception ex) {
            mensagem.setText("Não foi possível cadastrar: " + ex.getMessage());
        }
    }

    private void atualizar() {
        if (!validarFormulario(true)) return;
        try (Connection conexao = Conexao.conectar()) {
            VeiculoDAO dao = new VeiculoDAO(conexao);
            dao.atualizar(lerFormulario());
            mensagem.setText("Dados do veículo atualizados.");
            consultar();
        } catch (Exception ex) {
            mensagem.setText("Não foi possível atualizar: " + ex.getMessage());
        }
    }

    private void remover() {
        if (!validarFormulario(false)) return;
        int escolha = JOptionPane.showConfirmDialog(this,
            "Deseja remover o veículo de placa " + campoPlaca.getText().trim() + "?",
            "Confirmar remoção", JOptionPane.YES_NO_OPTION);
        if (escolha != JOptionPane.YES_OPTION) return;

        try (Connection conexao = Conexao.conectar()) {
            VeiculoDAO dao = new VeiculoDAO(conexao);
            dao.remover(campoPlaca.getText().trim().toUpperCase());
            mensagem.setText("Veículo removido.");
            consultar();
            limparCampos();
        } catch (Exception ex) {
            mensagem.setText("Não foi possível remover: " + ex.getMessage());
        }
    }

    private void consultar() {
        tabelaModelo.setRowCount(0);
        try (Connection conexao = Conexao.conectar()) {
            VeiculoDAO dao = new VeiculoDAO(conexao);
            List<VeiculoBean> veiculos = dao.consultarTodos();
            for (VeiculoBean veiculo : veiculos) {
                tabelaModelo.addRow(new Object[]{veiculo.getPlaca(), veiculo.getModelo(),
                    veiculo.getFabricante(), veiculo.getAno()});
            }
            mensagem.setText(veiculos.size() + " veículo(s) cadastrado(s).");
        } catch (Exception ex) {
            mensagem.setText("Erro ao consultar: " + ex.getMessage());
        }
    }

    private void copiarDaTabela() {
        int linha = tabela.getSelectedRow();
        if (linha < 0) return;
        campoPlaca.setText(tabelaModelo.getValueAt(linha, 0).toString());
        campoModelo.setText(tabelaModelo.getValueAt(linha, 1).toString());
        campoFabricante.setText(tabelaModelo.getValueAt(linha, 2).toString());
        campoAno.setText(tabelaModelo.getValueAt(linha, 3).toString());
    }

    private void limparCampos() {
        campoPlaca.setText("");
        campoModelo.setText("");
        campoFabricante.setText("");
        campoAno.setText("");
        tabela.clearSelection();
        campoPlaca.requestFocus();
    }

    private void limpar() {
        limparCampos();
        mensagem.setText("Campos prontos para um novo cadastro.");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FrmVeiculo().setVisible(true));
    }
}

package br.com.ifal.view;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import br.com.ifal.dao.EdificioDAO;
import br.com.ifal.modelo.Edificio;

public class TelaEdificios extends JFrame {
	private static final long serialVersionUID = 1L;
	private static final DateTimeFormatter FORMATO = DateTimeFormatter.ofPattern("dd/MM/yyyy");
	private JTextField txtPesquisa, txtCodigo, txtEndereco, txtConstrucao, txtVistoria;
	private JTable tabela;
	private DefaultTableModel modelo;

	public TelaEdificios() {
		setTitle("Gerenciamento de Edifícios");
		setSize(850, 560);
		setLocationRelativeTo(null);
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		montarTela();
		listar();
	}

	private void montarTela() {
		JPanel principal = new JPanel(new BorderLayout(8, 8));
		JPanel topo = new JPanel();
		txtPesquisa = new JTextField(25);
		JButton buscar = new JButton("Buscar endereço");
		JButton listar = new JButton("Listar todos");
		topo.add(new JLabel("Pesquisar endereço:"));
		topo.add(txtPesquisa);
		topo.add(buscar);
		topo.add(listar);
		principal.add(topo, BorderLayout.NORTH);
		modelo = new DefaultTableModel(new Object[] { "Código", "Endereço", "Construção", "Vistoria" }, 0) {
			private static final long serialVersionUID = 1L;

			@Override
			public boolean isCellEditable(int r, int c) {
				return false;
			}
		};
		tabela = new JTable(modelo);
		principal.add(new JScrollPane(tabela), BorderLayout.CENTER);
		JPanel campos = new JPanel(new GridLayout(0, 4, 8, 6));
		txtCodigo = new JTextField();
		txtCodigo.setEditable(false);
		txtEndereco = new JTextField();
		txtConstrucao = new JTextField();
		txtVistoria = new JTextField();
		campos.add(new JLabel("Código (automático):"));
		campos.add(txtCodigo);
		campos.add(new JLabel("Endereço:"));
		campos.add(txtEndereco);
		campos.add(new JLabel("Construção (dd/MM/yyyy):"));
		campos.add(txtConstrucao);
		campos.add(new JLabel("Vistoria (dd/MM/yyyy):"));
		campos.add(txtVistoria);
		JPanel botoes = new JPanel();
		JButton salvar = new JButton("Salvar"), atualizar = new JButton("Atualizar"), excluir = new JButton("Excluir"),
				limpar = new JButton("Limpar");
		botoes.add(salvar);
		botoes.add(atualizar);
		botoes.add(excluir);
		botoes.add(limpar);
		JPanel sul = new JPanel(new BorderLayout());
		sul.add(campos, BorderLayout.CENTER);
		sul.add(botoes, BorderLayout.SOUTH);
		principal.add(sul, BorderLayout.SOUTH);
		setContentPane(principal);
		buscar.addActionListener(e -> buscar());
		listar.addActionListener(e -> listar());
		salvar.addActionListener(e -> salvar());
		atualizar.addActionListener(e -> atualizar());
		excluir.addActionListener(e -> excluir());
		limpar.addActionListener(e -> limpar());
		tabela.getSelectionModel().addListSelectionListener(e -> {
			if (!e.getValueIsAdjusting() && tabela.getSelectedRow() >= 0)
				preencherCampos();
		});
	}

	private Edificio montarObjeto() {
		if (txtEndereco.getText().trim().isEmpty())
			throw new IllegalArgumentException("Informe o endereço.");
		LocalDate construcao = LocalDate.parse(txtConstrucao.getText().trim(), FORMATO);
		LocalDate vistoria = LocalDate.parse(txtVistoria.getText().trim(), FORMATO);
		if (txtCodigo.getText().trim().isEmpty())
			return new Edificio(txtEndereco.getText().trim(), construcao, vistoria);
		return new Edificio(Integer.parseInt(txtCodigo.getText().trim()), txtEndereco.getText().trim(), construcao,
				vistoria);
	}

	private void salvar() {
		try (EdificioDAO dao = new EdificioDAO()) {
			JOptionPane.showMessageDialog(this, dao.inserir(montarObjeto()));
			limpar();
			listar();
		} catch (Exception ex) {
			erro("salvar", ex);
		}
	}

	private void atualizar() {
		try (EdificioDAO dao = new EdificioDAO()) {
			if (txtCodigo.getText().trim().isEmpty())
				throw new IllegalArgumentException("Selecione um edifício na tabela.");
			JOptionPane.showMessageDialog(this, dao.atualizar(montarObjeto()));
			limpar();
			listar();
		} catch (Exception ex) {
			erro("atualizar", ex);
		}
	}

	private void excluir() {
		try {
			if (txtCodigo.getText().trim().isEmpty())
				throw new IllegalArgumentException("Selecione um edifício na tabela.");
			if (JOptionPane.showConfirmDialog(this, "Deseja excluir este edifício?", "Confirmar exclusão",
					JOptionPane.YES_NO_OPTION) != JOptionPane.YES_OPTION)
				return;
			try (EdificioDAO dao = new EdificioDAO()) {
				JOptionPane.showMessageDialog(this, dao.excluir(Integer.parseInt(txtCodigo.getText().trim())));
			}
			limpar();
			listar();
		} catch (Exception ex) {
			erro("excluir", ex);
		}
	}

	private void buscar() {
		String termo = txtPesquisa.getText().trim();
		if (termo.isEmpty()) {
			JOptionPane.showMessageDialog(this, "Informe um endereço para pesquisar.");
			return;
		}
		try (EdificioDAO dao = new EdificioDAO()) {
			preencherTabela(dao.buscarPorTexto(termo));
		} catch (Exception ex) {
			erro("buscar", ex);
		}
	}

	private void listar() {
		try (EdificioDAO dao = new EdificioDAO()) {
			preencherTabela(dao.listar());
		} catch (Exception ex) {
			erro("listar", ex);
		}
	}

	private void preencherTabela(ArrayList<Edificio> lista) {
		modelo.setRowCount(0);
		for (Edificio e : lista)
			modelo.addRow(new Object[] { e.getCod_edificio(), e.getEndereco(), e.getData_construcao().format(FORMATO),
					e.getData_vistoria().format(FORMATO) });
	}

	private void preencherCampos() {
		int r = tabela.getSelectedRow();
		txtCodigo.setText(modelo.getValueAt(r, 0).toString());
		txtEndereco.setText(modelo.getValueAt(r, 1).toString());
		txtConstrucao.setText(modelo.getValueAt(r, 2).toString());
		txtVistoria.setText(modelo.getValueAt(r, 3).toString());
	}

	private void limpar() {
		txtPesquisa.setText("");
		txtCodigo.setText("");
		txtEndereco.setText("");
		txtConstrucao.setText("");
		txtVistoria.setText("");
		tabela.clearSelection();
	}

	private void erro(String op, Exception ex) {
		JOptionPane.showMessageDialog(this, "Erro ao " + op + ": " + ex.getMessage(), "Erro",
				JOptionPane.ERROR_MESSAGE);
	}
}

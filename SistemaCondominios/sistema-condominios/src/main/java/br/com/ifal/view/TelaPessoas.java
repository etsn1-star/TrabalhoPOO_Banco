package br.com.ifal.view;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

import br.com.ifal.dao.PessoaDAO;
import br.com.ifal.modelo.Pessoa;

public class TelaPessoas extends JFrame {
	private static final long serialVersionUID = 1L;
	private static final DateTimeFormatter FORMATO_DATA = DateTimeFormatter.ofPattern("dd/MM/yyyy");

	private JTextField txtPesquisa, txtCpf, txtNome, txtDataNascimento, txtNumApartamento, txtCodEdificio;
	private JComboBox<String> cbSexo;
	private JTable tabela;
	private DefaultTableModel modeloTabela;

	public TelaPessoas() {
		setTitle("Gerenciamento de Moradores");
		setSize(900, 620);
		setLocationRelativeTo(null);
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		montarTela();
		listarPessoas();
	}

	private void montarTela() {
		JPanel principal = new JPanel(new BorderLayout(10, 10));
		JPanel pesquisa = new JPanel();
		txtPesquisa = new JTextField(25);
		JButton btnBuscar = new JButton("Buscar");
		JButton btnListar = new JButton("Listar todos");
		pesquisa.add(new JLabel("Pesquisar por CPF ou nome:"));
		pesquisa.add(txtPesquisa);
		pesquisa.add(btnBuscar);
		pesquisa.add(btnListar);
		principal.add(pesquisa, BorderLayout.NORTH);

		modeloTabela = new DefaultTableModel(
				new Object[] { "CPF", "Nome", "Sexo", "Nascimento", "Apartamento", "Edifício" }, 0) {
			private static final long serialVersionUID = 1L;

			@Override
			public boolean isCellEditable(int row, int column) {
				return false;
			}
		};
		tabela = new JTable(modeloTabela);
		principal.add(new JScrollPane(tabela), BorderLayout.CENTER);

		JPanel formulario = new JPanel(new GridLayout(0, 4, 8, 6));
		txtCpf = new JTextField();
		txtNome = new JTextField();
		cbSexo = new JComboBox<>(new String[] { "M", "F" });
		txtDataNascimento = new JTextField();
		txtNumApartamento = new JTextField();
		txtCodEdificio = new JTextField();
		formulario.add(new JLabel("CPF:"));
		formulario.add(txtCpf);
		formulario.add(new JLabel("Nome:"));
		formulario.add(txtNome);
		formulario.add(new JLabel("Sexo:"));
		formulario.add(cbSexo);
		formulario.add(new JLabel("Nascimento (dd/MM/yyyy):"));
		formulario.add(txtDataNascimento);
		formulario.add(new JLabel("Nº apartamento (opcional):"));
		formulario.add(txtNumApartamento);
		formulario.add(new JLabel("Código edifício (opcional):"));
		formulario.add(txtCodEdificio);

		JPanel botoes = new JPanel();
		JButton btnSalvar = new JButton("Salvar"), btnAtualizar = new JButton("Atualizar");
		JButton btnExcluir = new JButton("Excluir"), btnLimpar = new JButton("Limpar");
		botoes.add(btnSalvar);
		botoes.add(btnAtualizar);
		botoes.add(btnExcluir);
		botoes.add(btnLimpar);
		JPanel inferior = new JPanel(new BorderLayout());
		inferior.add(formulario, BorderLayout.CENTER);
		inferior.add(botoes, BorderLayout.SOUTH);
		principal.add(inferior, BorderLayout.SOUTH);
		setContentPane(principal);

		btnBuscar.addActionListener(e -> buscar());
		btnListar.addActionListener(e -> listarPessoas());
		btnSalvar.addActionListener(e -> salvar());
		btnAtualizar.addActionListener(e -> atualizar());
		btnExcluir.addActionListener(e -> excluir());
		btnLimpar.addActionListener(e -> limparCampos());
		tabela.getSelectionModel().addListSelectionListener(e -> {
			if (!e.getValueIsAdjusting() && tabela.getSelectedRow() >= 0)
				preencherCampos();
		});
	}

	private Pessoa montarObjetoPessoa() {
		String cpf = txtCpf.getText().trim();
		String nome = txtNome.getText().trim();
		if (cpf.isEmpty() || nome.isEmpty() || txtDataNascimento.getText().trim().isEmpty()) {
			throw new IllegalArgumentException("Preencha CPF, nome e data de nascimento.");
		}
		Integer numApto = txtNumApartamento.getText().trim().isEmpty() ? null
				: Integer.valueOf(txtNumApartamento.getText().trim());
		Integer codEdificio = txtCodEdificio.getText().trim().isEmpty() ? null
				: Integer.valueOf(txtCodEdificio.getText().trim());
		if ((numApto == null) != (codEdificio == null)) {
			throw new IllegalArgumentException("Informe apartamento e edifício juntos, ou deixe os dois vazios.");
		}
		LocalDate data = LocalDate.parse(txtDataNascimento.getText().trim(), FORMATO_DATA);
		return new Pessoa(cpf, numApto, codEdificio, nome, cbSexo.getSelectedItem().toString().charAt(0), data);
	}

	private void salvar() {
		try (PessoaDAO dao = new PessoaDAO()) {
			JOptionPane.showMessageDialog(this, dao.inserir(montarObjetoPessoa()));
			limparCampos();
			listarPessoas();
		} catch (Exception ex) {
			mostrarErro("salvar", ex);
		}
	}

	private void atualizar() {
		try (PessoaDAO dao = new PessoaDAO()) {
			JOptionPane.showMessageDialog(this, dao.atualizar(montarObjetoPessoa()));
			limparCampos();
			listarPessoas();
		} catch (Exception ex) {
			mostrarErro("atualizar", ex);
		}
	}

	private void excluir() {
		String cpf = txtCpf.getText().trim();
		if (cpf.isEmpty()) {
			JOptionPane.showMessageDialog(this, "Selecione ou informe o CPF.");
			return;
		}
		if (JOptionPane.showConfirmDialog(this, "Deseja excluir este morador?", "Confirmar exclusão",
				JOptionPane.YES_NO_OPTION) != JOptionPane.YES_OPTION)
			return;
		try (PessoaDAO dao = new PessoaDAO()) {
			JOptionPane.showMessageDialog(this, dao.excluir(cpf));
			limparCampos();
			listarPessoas();
		} catch (Exception ex) {
			mostrarErro("excluir", ex);
		}
	}

	private void buscar() {
		String termo = txtPesquisa.getText().trim();
		if (termo.isEmpty()) {
			JOptionPane.showMessageDialog(this, "Informe um CPF ou nome para pesquisar.");
			return;
		}
		try (PessoaDAO dao = new PessoaDAO()) {
			ArrayList<Pessoa> encontrados = new ArrayList<>();
			Pessoa porCpf = dao.buscarPorCpf(termo);
			if (porCpf != null)
				encontrados.add(porCpf);
			else
				encontrados.addAll(dao.buscarPorTexto(termo));
			preencherTabela(encontrados);
			if (encontrados.isEmpty())
				JOptionPane.showMessageDialog(this, "Nenhum morador encontrado.");
		} catch (Exception ex) {
			mostrarErro("buscar", ex);
		}
	}

	private void listarPessoas() {
		try (PessoaDAO dao = new PessoaDAO()) {
			preencherTabela(dao.listar());
		} catch (Exception ex) {
			mostrarErro("listar", ex);
		}
	}

	private void preencherTabela(ArrayList<Pessoa> pessoas) {
		modeloTabela.setRowCount(0);
		for (Pessoa p : pessoas) {
			modeloTabela.addRow(
					new Object[] { p.getCpf(), p.getNome(), p.getSexo(), p.getData_nascimento().format(FORMATO_DATA),
							p.getNum_apartamento() == null ? "-" : p.getNum_apartamento(),
							p.getCod_edificio() == null ? "-" : p.getCod_edificio() });
		}
	}

	private void preencherCampos() {
		int linha = tabela.getSelectedRow();
		txtCpf.setText(modeloTabela.getValueAt(linha, 0).toString());
		txtNome.setText(modeloTabela.getValueAt(linha, 1).toString());
		cbSexo.setSelectedItem(modeloTabela.getValueAt(linha, 2).toString());
		txtDataNascimento.setText(modeloTabela.getValueAt(linha, 3).toString());
		txtNumApartamento.setText(
				modeloTabela.getValueAt(linha, 4).equals("-") ? "" : modeloTabela.getValueAt(linha, 4).toString());
		txtCodEdificio.setText(
				modeloTabela.getValueAt(linha, 5).equals("-") ? "" : modeloTabela.getValueAt(linha, 5).toString());
	}

	private void limparCampos() {
		txtPesquisa.setText("");
		txtCpf.setText("");
		txtNome.setText("");
		cbSexo.setSelectedIndex(0);
		txtDataNascimento.setText("");
		txtNumApartamento.setText("");
		txtCodEdificio.setText("");
		tabela.clearSelection();
	}

	private void mostrarErro(String operacao, Exception ex) {
		JOptionPane.showMessageDialog(this, "Erro ao " + operacao + ": " + ex.getMessage(), "Erro",
				JOptionPane.ERROR_MESSAGE);
	}
}

package br.com.ifal.view;

import java.awt.BorderLayout;
import java.awt.GridLayout;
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
import br.com.ifal.dao.ApartamentoDAO;
import br.com.ifal.modelo.Apartamento;

public class TelaApartamentos extends JFrame {
	private static final long serialVersionUID = 1L;
	private JTextField txtNumero, txtEdificio, txtArea, txtPesquisaNumero, txtPesquisaEdificio;
	private JTable tabela;
	private DefaultTableModel modelo;

	public TelaApartamentos() {
		setTitle("Gerenciamento de Apartamentos");
		setSize(850, 560);
		setLocationRelativeTo(null);
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		montarTela();
		listar();
	}

	private void montarTela() {
		JPanel principal = new JPanel(new BorderLayout(8, 8));
		JPanel topo = new JPanel();
		txtPesquisaNumero = new JTextField(6);
		txtPesquisaEdificio = new JTextField(6);
		JButton buscar = new JButton("Buscar chave");
		JButton listar = new JButton("Listar todos");
		topo.add(new JLabel("Nº apartamento:"));
		topo.add(txtPesquisaNumero);
		topo.add(new JLabel("Código edifício:"));
		topo.add(txtPesquisaEdificio);
		topo.add(buscar);
		topo.add(listar);
		principal.add(topo, BorderLayout.NORTH);
		modelo = new DefaultTableModel(new Object[] { "Nº apartamento", "Código edifício", "Área" }, 0) {
			private static final long serialVersionUID = 1L;

			@Override
			public boolean isCellEditable(int r, int c) {
				return false;
			}
		};
		tabela = new JTable(modelo);
		principal.add(new JScrollPane(tabela), BorderLayout.CENTER);
		JPanel campos = new JPanel(new GridLayout(0, 4, 8, 6));
		txtNumero = new JTextField();
		txtEdificio = new JTextField();
		txtArea = new JTextField();
		campos.add(new JLabel("Nº apartamento:"));
		campos.add(txtNumero);
		campos.add(new JLabel("Código edifício:"));
		campos.add(txtEdificio);
		campos.add(new JLabel("Área (m²):"));
		campos.add(txtArea);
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

	private Apartamento montarObjeto() {
		int numero = Integer.parseInt(txtNumero.getText().trim());
		int edificio = Integer.parseInt(txtEdificio.getText().trim());
		double area = Double.parseDouble(txtArea.getText().trim().replace(',', '.'));
		if (area <= 0)
			throw new IllegalArgumentException("A área deve ser maior que zero.");
		return new Apartamento(numero, edificio, area);
	}

	private void salvar() {
		try (ApartamentoDAO dao = new ApartamentoDAO()) {
			JOptionPane.showMessageDialog(this, dao.inserir(montarObjeto()));
			limpar();
			listar();
		} catch (Exception ex) {
			erro("salvar", ex);
		}
	}

	private void atualizar() {
		try (ApartamentoDAO dao = new ApartamentoDAO()) {
			JOptionPane.showMessageDialog(this, dao.atualizar(montarObjeto()));
			limpar();
			listar();
		} catch (Exception ex) {
			erro("atualizar", ex);
		}
	}

	private void excluir() {
		try {
			int numero = Integer.parseInt(txtNumero.getText().trim()),
					edificio = Integer.parseInt(txtEdificio.getText().trim());
			if (JOptionPane.showConfirmDialog(this, "Deseja excluir este apartamento?", "Confirmar exclusão",
					JOptionPane.YES_NO_OPTION) != JOptionPane.YES_OPTION)
				return;
			try (ApartamentoDAO dao = new ApartamentoDAO()) {
				JOptionPane.showMessageDialog(this, dao.excluir(edificio, numero));
			}
			limpar();
			listar();
		} catch (Exception ex) {
			erro("excluir", ex);
		}
	}

	private void buscar() {
		try {
			int numero = Integer.parseInt(txtPesquisaNumero.getText().trim()),
					edificio = Integer.parseInt(txtPesquisaEdificio.getText().trim());
			try (ApartamentoDAO dao = new ApartamentoDAO()) {
				ArrayList<Apartamento> todos = dao.listar(), resultado = new ArrayList<>();
				for (Apartamento a : todos)
					if (a.getNum_apartamento() == numero && a.getCod_edificio() == edificio)
						resultado.add(a);
				preencherTabela(resultado);
				if (resultado.isEmpty())
					JOptionPane.showMessageDialog(this, "Apartamento não encontrado.");
			}
		} catch (Exception ex) {
			erro("buscar", ex);
		}
	}

	private void listar() {
		try (ApartamentoDAO dao = new ApartamentoDAO()) {
			preencherTabela(dao.listar());
		} catch (Exception ex) {
			erro("listar", ex);
		}
	}

	private void preencherTabela(ArrayList<Apartamento> lista) {
		modelo.setRowCount(0);
		for (Apartamento a : lista)
			modelo.addRow(new Object[] { a.getNum_apartamento(), a.getCod_edificio(), a.getArea() });
	}

	private void preencherCampos() {
		int r = tabela.getSelectedRow();
		txtNumero.setText(modelo.getValueAt(r, 0).toString());
		txtEdificio.setText(modelo.getValueAt(r, 1).toString());
		txtArea.setText(modelo.getValueAt(r, 2).toString());
	}

	private void limpar() {
		txtPesquisaNumero.setText("");
		txtPesquisaEdificio.setText("");
		txtNumero.setText("");
		txtEdificio.setText("");
		txtArea.setText("");
		tabela.clearSelection();
	}

	private void erro(String op, Exception ex) {
		JOptionPane.showMessageDialog(this, "Erro ao " + op + ": " + ex.getMessage(), "Erro",
				JOptionPane.ERROR_MESSAGE);
	}
}

package br.com.ifal.view;
import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Font;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

import br.com.ifal.dao.PessoaDAO;
import br.com.ifal.modelo.Pessoa;

public class TelaPessoas extends JFrame {

 private static final long serialVersionUID = 1L;
 private JPanel contentPane;
 private JTextField txtPesquisa;
 private JTextField txtCpf;
 private JTextField txtNome;
 private JComboBox<String> cbSexo;
 private JTextField txtDataNascimento;
 private JTextField txtNumApartamento;
 private JTextField txtCodEdificio;

 public static void main(String[] args) {
  EventQueue.invokeLater(new Runnable() {
   public void run() {
    try {
     TelaPessoas frame = new TelaPessoas();
     frame.setVisible(true);
    } catch (Exception e) {
     e.printStackTrace();
    }
   }
  });
 }

 public TelaPessoas() {
  setTitle("Gerenciamento de Moradores");
  setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
  setBounds(100, 100, 560, 460);
  contentPane = new JPanel();
  contentPane.setBackground(new Color(245, 245, 245));
  contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
  setContentPane(contentPane);
  contentPane.setLayout(null);

  JLabel lblTitulo = new JLabel("CADASTRO DE MORADORES (PESSOAS)");
  lblTitulo.setFont(new Font("Tahoma", Font.BOLD, 16));
  lblTitulo.setBounds(25, 15, 380, 25);
  contentPane.add(lblTitulo);

  JLabel lblPesquisa = new JLabel("Pesquisar (CPF ou Nome):");
  lblPesquisa.setBounds(25, 55, 160, 20);
  contentPane.add(lblPesquisa);

  txtPesquisa = new JTextField();
  txtPesquisa.setBounds(185, 55, 220, 25);
  contentPane.add(txtPesquisa);

  JButton btnBuscar = new JButton("Buscar");
  btnBuscar.setBounds(415, 55, 100, 25);
  contentPane.add(btnBuscar);


  JLabel lblCpf = new JLabel("CPF:");
  lblCpf.setBounds(25, 100, 140, 20);
  contentPane.add(lblCpf);

  txtCpf = new JTextField();
  txtCpf.setBounds(185, 100, 180, 25);
  contentPane.add(txtCpf);

  JLabel lblNome = new JLabel("Nome Completo:");
  lblNome.setBounds(25, 140, 140, 20);
  contentPane.add(lblNome);

  txtNome = new JTextField();
  txtNome.setBounds(185, 140, 330, 25);
  contentPane.add(txtNome);

  JLabel lblSexo = new JLabel("Sexo:");
  lblSexo.setBounds(25, 180, 140, 20);
  contentPane.add(lblSexo);

  cbSexo = new JComboBox<>(new String[] { "M", "F" });
  cbSexo.setBounds(185, 180, 80, 25);
  contentPane.add(cbSexo);

  JLabel lblDataNasc = new JLabel("Data Nasc. (dd/MM/yyyy):");
  lblDataNasc.setBounds(25, 220, 155, 20);
  contentPane.add(lblDataNasc);

  txtDataNascimento = new JTextField();
  txtDataNascimento.setBounds(185, 220, 150, 25);
  contentPane.add(txtDataNascimento);

  JLabel lblApto = new JLabel("Nº Apartamento:");
  lblApto.setBounds(25, 260, 140, 20);
  contentPane.add(lblApto);

  txtNumApartamento = new JTextField();
  txtNumApartamento.setBounds(185, 260, 100, 25);
  contentPane.add(txtNumApartamento);

  JLabel lblEdificio = new JLabel("Código do Edifício:");
  lblEdificio.setBounds(25, 300, 140, 20);
  contentPane.add(lblEdificio);

  txtCodEdificio = new JTextField();
  txtCodEdificio.setBounds(185, 300, 100, 25);
  contentPane.add(txtCodEdificio);

  
  JButton btnSalvar = new JButton("Salvar");
  btnSalvar.setBounds(25, 355, 110, 32);
  contentPane.add(btnSalvar);

  JButton btnAtualizar = new JButton("Atualizar");
  btnAtualizar.setBounds(145, 355, 110, 32);
  contentPane.add(btnAtualizar);

  JButton btnExcluir = new JButton("Excluir");
  btnExcluir.setBounds(265, 355, 110, 32);
  contentPane.add(btnExcluir);

  JButton btnLimpar = new JButton("Limpar");
  btnLimpar.setBounds(385, 355, 110, 32);
  contentPane.add(btnLimpar);

 
  btnLimpar.addActionListener(e -> limparCampos());

  
  btnSalvar.addActionListener(e -> {
   try {
    Pessoa p = montarObjetoPessoa();
    PessoaDAO dao = new PessoaDAO();
    String msg = dao.inserir(p);
    JOptionPane.showMessageDialog(this, msg);
    limparCampos();
   } catch (Exception ex) {
    JOptionPane.showMessageDialog(this, "Erro ao salvar: " + ex.getMessage());
   }
  });

 
  btnAtualizar.addActionListener(e -> {
   try {
    Pessoa p = montarObjetoPessoa();
    PessoaDAO dao = new PessoaDAO();
    String msg = dao.atualizar(p);
    JOptionPane.showMessageDialog(this, msg);
    limparCampos();
   } catch (Exception ex) {
    JOptionPane.showMessageDialog(this, "Erro ao atualizar: " + ex.getMessage());
   }
  });

 
  btnExcluir.addActionListener(e -> {
   try {
    String cpf = txtCpf.getText().trim();
    if (cpf.isEmpty()) {
     JOptionPane.showMessageDialog(this, "Informe o CPF para excluir.");
     return;
    }
    PessoaDAO dao = new PessoaDAO();
    String msg = dao.excluir(cpf);
    JOptionPane.showMessageDialog(this, msg);
    limparCampos();
   } catch (Exception ex) {
    JOptionPane.showMessageDialog(this, "Erro ao excluir: " + ex.getMessage());
   }
  });


  btnBuscar.addActionListener(e -> {
   try {
    String termo = txtPesquisa.getText().trim().toLowerCase();
    PessoaDAO dao = new PessoaDAO();
    ArrayList<Pessoa> lista = dao.listar();
    Pessoa encontrada = null;

    for (Pessoa p : lista) {
     if (p.getCpf().equalsIgnoreCase(termo) || p.getNome().toLowerCase().contains(termo)) {
      encontrada = p;
      break;
     }
    }

    if (encontrada != null) {
     DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");
     txtCpf.setText(encontrada.getCpf());
     txtNome.setText(encontrada.getNome());
     cbSexo.setSelectedItem(String.valueOf(encontrada.getSexo()));
     txtDataNascimento.setText(encontrada.getData_nascimento().format(fmt));
     txtNumApartamento.setText(String.valueOf(encontrada.getNum_apartamento()));
     txtCodEdificio.setText(String.valueOf(encontrada.getCod_edificio()));
    } else {
     JOptionPane.showMessageDialog(this, "Morador não encontrado.");
    }
   } catch (Exception ex) {
    JOptionPane.showMessageDialog(this, "Erro na busca: " + ex.getMessage());
   }
  });
 }

 private Pessoa montarObjetoPessoa() {
  String cpf = txtCpf.getText().trim();
  String nome = txtNome.getText().trim();
  char sexo = cbSexo.getSelectedItem().toString().charAt(0);
  int numApto = Integer.parseInt(txtNumApartamento.getText().trim());
  int codEdificio = Integer.parseInt(txtCodEdificio.getText().trim());

  DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");
  LocalDate dataNasc = LocalDate.parse(txtDataNascimento.getText().trim(), fmt);

  return new Pessoa(cpf, numApto, codEdificio, nome, sexo, dataNasc);
 }

 private void limparCampos() {
  txtPesquisa.setText("");
  txtCpf.setText("");
  txtNome.setText("");
  cbSexo.setSelectedIndex(0);
  txtDataNascimento.setText("");
  txtNumApartamento.setText("");
  txtCodEdificio.setText("");
 }
}

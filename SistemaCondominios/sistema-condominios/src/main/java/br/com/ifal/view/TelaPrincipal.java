package br.com.ifal.view;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

public class TelaPrincipal extends JFrame {
	private static final long serialVersionUID = 1L;

	public TelaPrincipal() {
		setTitle("Sistema de Gerenciamento de Condomínios");
		setSize(520, 360);
		setLocationRelativeTo(null);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		JPanel principal = new JPanel(new BorderLayout(12, 12));
		JLabel titulo = new JLabel("SISTEMA DE CONDOMÍNIOS", SwingConstants.CENTER);
		titulo.setFont(new Font("Tahoma", Font.BOLD, 20));
		principal.add(titulo, BorderLayout.NORTH);
		JPanel botoes = new JPanel(new GridLayout(3, 1, 10, 10));
		JButton edificios = new JButton("Gerenciar edifícios"), apartamentos = new JButton("Gerenciar apartamentos"),
				pessoas = new JButton("Gerenciar moradores");
		pessoas.setFont(new Font("Dialog", Font.BOLD, 25));
		apartamentos.setFont(new Font("Dialog", Font.BOLD, 25));
		edificios.setFont(new Font("Dialog", Font.BOLD, 25));
		botoes.add(edificios);
		botoes.add(apartamentos);
		botoes.add(pessoas);
		principal.add(botoes, BorderLayout.CENTER);
		JLabel rodape = new JLabel("Selecione uma opção para continuar", SwingConstants.CENTER);
		principal.add(rodape, BorderLayout.SOUTH);
		setContentPane(principal);
		edificios.addActionListener(e -> new TelaEdificios().setVisible(true));
		apartamentos.addActionListener(e -> new TelaApartamentos().setVisible(true));
		pessoas.addActionListener(e -> new TelaPessoas().setVisible(true));
	}

	public static void main(String[] args) {
		SwingUtilities.invokeLater(() -> new TelaPrincipal().setVisible(true));
	}
}

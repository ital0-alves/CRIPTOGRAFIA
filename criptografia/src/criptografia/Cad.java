package criptografia;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

import org.mindrot.jbcrypt.BCrypt;

import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Font;
import java.awt.Color;

public class Cad {

	private JFrame frame;
	private JTextField textusuario;
	private JTextField textsenha;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Cad window = new Cad();
					window.frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public Cad() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.setBounds(100, 100, 582, 300);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		JLabel lblNewLabel = new JLabel("CADASTRO");
		lblNewLabel.setForeground(new Color(0, 0, 0));
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 14));
		lblNewLabel.setBounds(280, 65, 85, 29);
		frame.getContentPane().add(lblNewLabel);
		
		textusuario = new JTextField();
		textusuario.setBounds(221, 107, 185, 29);
		frame.getContentPane().add(textusuario);
		textusuario.setColumns(10);
		
		textsenha = new JTextField();
		textsenha.setColumns(10);
		textsenha.setBounds(221, 165, 185, 29);
		frame.getContentPane().add(textsenha);
		
		JLabel lblNewLabel_1 = new JLabel("USUARIO");
		lblNewLabel_1.setFont(new Font("Tahoma", Font.BOLD, 11));
		lblNewLabel_1.setBounds(112, 107, 67, 29);
		frame.getContentPane().add(lblNewLabel_1);
		
		JLabel lblNewLabel_2 = new JLabel("SENHA");
		lblNewLabel_2.setFont(new Font("Tahoma", Font.BOLD, 11));
		lblNewLabel_2.setBounds(112, 165, 67, 29);
		frame.getContentPane().add(lblNewLabel_2);
		
		JButton btnNewButton = new JButton("CADASTRAR");
		btnNewButton.setFont(new Font("Tahoma", Font.BOLD, 11));
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			String usuario = textusuario.getText();
			String senha = textsenha.getText();
			String hashgerado = BCrypt.hashpw(senha, BCrypt.gensalt());
			BancoDeDados banc = new BancoDeDados();
			banc.conectar();
			if(banc.estaConectado()) {
				banc.inserirdados(usuario, hashgerado);
				JOptionPane.showMessageDialog(null, "Cadastro feito","Aviso",1);
			}else {
				JOptionPane.showConfirmDialog(null, "Erro", "Aviso", 0);
				
			}
			}
		});
		btnNewButton.setBounds(262, 219, 103, 23);
		frame.getContentPane().add(btnNewButton);
	}
}

package criptografia;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

import org.mindrot.jbcrypt.BCrypt;

import javax.swing.JButton;
import java.awt.Font;
import javax.swing.JPasswordField;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class tela {

	private JFrame frame;
	private JTextField textusuario;
	private JPasswordField textsenha;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					tela window = new tela();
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
	public tela() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.setBounds(100, 100, 380, 252);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		JLabel lblNewLabel = new JLabel("LOGIN");
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 14));
		lblNewLabel.setBounds(198, 44, 83, 24);
		frame.getContentPane().add(lblNewLabel);
		
		textusuario = new JTextField();
		textusuario.setBounds(143, 79, 160, 27);
		frame.getContentPane().add(textusuario);
		textusuario.setColumns(10);
		
		JLabel lblUsuario = new JLabel("USUARIO");
		lblUsuario.setFont(new Font("Tahoma", Font.BOLD, 11));
		lblUsuario.setBounds(58, 80, 83, 24);
		frame.getContentPane().add(lblUsuario);
		
		JLabel lblSenha = new JLabel("SENHA");
		lblSenha.setFont(new Font("Tahoma", Font.BOLD, 11));
		lblSenha.setBounds(58, 111, 83, 24);
		frame.getContentPane().add(lblSenha);
		
		JButton btnNewButton = new JButton("Login");
		ActionListener l = new ActionListener() {
			 public void actionPerformed(ActionEvent e) {
				 String usuario = textusuario.getText();
					String senha = textsenha.getText();
		
					BancoDeDados banc = new BancoDeDados();
					banc.conectar();
					if(banc.estaConectado()) {
						if(banc.verificarusuario(usuario) && banc.verificarsenha(usuario ,senha)) {
							JOptionPane.showMessageDialog(null, "Acesso liberado", "Aviso",1);
						}else {
							JOptionPane.showMessageDialog(null, "Acesso negado","Aviso",0);
						}
							
					}else {
						JOptionPane.showMessageDialog(null, "Acesso negado","Aviso",0);
			
					}
			}
		};
		btnNewButton.addActionListener(l);
		btnNewButton.setFont(new Font("Tahoma", Font.BOLD, 11));
		btnNewButton.setBounds(181, 148, 89, 23);
		frame.getContentPane().add(btnNewButton);
		
		textsenha = new JPasswordField();
		textsenha.setBounds(143, 117, 160, 20);
		frame.getContentPane().add(textsenha);
	}
}

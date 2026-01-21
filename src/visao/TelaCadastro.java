package projeto_cadastro.src.visao;

import projeto_cadastro.src.controller.UsuarioController;

import javax.swing.*;
import java.awt.*;

public class TelaCadastro extends JFrame {
    UsuarioController control;

    private CardLayout cl = new CardLayout();
    private JPanel c = new JPanel(cl);

    private JTextField textEmailCad = new JTextField(20);
    private JTextField textNomeCad = new JTextField(20);
    private JPasswordField textSenhaCad = new JPasswordField(20);

    private JTextField textEmailLog = new JTextField(20);
    private JPasswordField textSenhaLog = new JPasswordField(20);

    public TelaCadastro(UsuarioController control){
        this.control = control;

        configuraJanela();

        //cria os paineis que vao ser gerenciados pelo cardLayout
        JPanel painelLogin = criaTelaLogin();
        JPanel painelCadastro = criaTelaCadastro();
        JPanel painelMenu = criaTelaMenu();

        //adiciona os paineis em um painel, para depois o carLayout poder decidir qual utilizar
        c.add(painelMenu, "TELA_MENU");
        c.add(painelLogin, "TELA_LOGIN");
        c.add(painelCadastro, "TELA_CADASTRO");

        //adiciona o painel já com as telas dentro na janela
        add(c);

        setVisible(true);
    }

    private void configuraJanela(){
        setTitle("Cadastro");
        setSize(400,300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
    }

    private JPanel criaTelaLogin(){
        JPanel painel = new JPanel(new GridLayout(4, 2));

        JLabel labelEmail = new JLabel("Email: ");
        JLabel labelSenha = new JLabel("Senha: ");

        JButton btnVoltar = new JButton("Voltar");
        JButton btnEnviar = new JButton("Login");

        painel.add(labelEmail);
        painel.add(textEmailLog);

        painel.add(labelSenha);
        painel.add(textSenhaLog);

        painel.add(btnEnviar);
        painel.add(btnVoltar);

        btnVoltar.addActionListener(e -> { cl.show(c, "TELA_MENU"); });

        btnEnviar.addActionListener(e -> {
            JOptionPane.showMessageDialog(null,control.login(textEmailCad.getText(), new String(textSenhaCad.getPassword())));
        });

        return painel;
    }

    private JPanel criaTelaCadastro(){
        JPanel painel = new JPanel(new GridLayout(4, 2));

        JLabel labelNome = new JLabel("Nome: ");
        JLabel labelEmail = new JLabel("Email: ");
        JLabel labelSenha = new JLabel("Senha: ");

        JButton btnVoltar = new JButton("Voltar");
        JButton btnEnviar = new JButton("Cadastrar");

        painel.add(labelEmail);
        painel.add(textEmailCad);

        painel.add(labelNome);
        painel.add(textNomeCad);

        painel.add(labelSenha);
        painel.add(textSenhaCad);

        painel.add(btnEnviar);
        painel.add(btnVoltar);

        btnVoltar.addActionListener(e -> { cl.show(c, "TELA_MENU"); });

        btnEnviar.addActionListener(e -> {
            JOptionPane.showMessageDialog(null,control.cadastrar(textNomeCad.getText(), textEmailCad.getText(), new String(textSenhaCad.getPassword())));
        });

        return painel;
    }

    private JPanel criaTelaMenu(){
        JPanel painel = new JPanel();

        JButton botaoCadastro = new JButton("Cadastrar");
        JButton botaoLogin = new JButton("Login");
        JButton botaoListar = new JButton("Listar Todos");

        painel.add(botaoListar);
        painel.add(botaoCadastro);
        painel.add(botaoLogin);

        botaoCadastro.addActionListener(e -> { cl.show(c, "TELA_CADASTRO"); });
        botaoLogin.addActionListener(e -> { cl.show(c, "TELA_LOGIN"); });
        botaoListar.addActionListener(e -> { JOptionPane.showMessageDialog(null,control.listar()); });

        return painel;
    }
}

package projeto_cadastro.src.visao;

import projeto_cadastro.src.domain.Email;
import projeto_cadastro.src.domain.Senha;
import projeto_cadastro.src.domain.Usuario;
import projeto_cadastro.src.repository.UsuarioRepository;
import projeto_cadastro.src.service.CadastroUsuarioService;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class TelaCadastro extends JFrame {
    CadastroUsuarioService service;
    UsuarioRepository repository;
    public TelaCadastro(CadastroUsuarioService service, UsuarioRepository repository){
        this.service = service;
        this.repository = repository;

        configuraJanela();

        JButton botaoCadastro = new JButton("Cadastrar");
        JButton botaoLogin = new JButton("Login");
        JButton botaoListar = new JButton("Listar Todos");

        add(botaoListar);
        add(botaoCadastro);
        add(botaoLogin);

        setVisible(true);

        botaoCadastro.addActionListener(e -> { cadastrar(); });
        botaoLogin.addActionListener(e -> { login(); });
        botaoListar.addActionListener(e -> { listar(); });
    }

    private void configuraJanela(){
        setTitle("Cadastro");
        setSize(400,300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new FlowLayout());
    }

    private void cadastrar(){
        try{
            String name = JOptionPane.showInputDialog("Digite seu nome: ");
            String emailUser = JOptionPane.showInputDialog("Digite seu email: ");
            String senhaUser = JOptionPane.showInputDialog("Digite sua senha: ");

            Senha senha = new Senha(senhaUser);
            Email email = new Email(emailUser);

            if(service.cadastro(name, email, senha)) {
                JOptionPane.showMessageDialog(this, "Usuário cadastrado com sucesso");
            }
        } catch (IllegalArgumentException erro) {
            JOptionPane.showMessageDialog(this,"Erro: " + erro.getMessage());
        }
    }

    private void listar(){
        List<Usuario> ArrayLista = repository.listarTodos();
        JOptionPane.showMessageDialog(this, ArrayLista.toString());
    }

    private void login(){
        try{
            String email = JOptionPane.showInputDialog("Digite seu email: ");
            String senha = JOptionPane.showInputDialog("Digite sua senha: ");

            if(service.login(email, senha)) {
                JOptionPane.showMessageDialog(this, "Login realizado");
            }
        }catch (IllegalArgumentException erro){
            JOptionPane.showMessageDialog(this, "Erro: " + erro.getMessage());
        }
    }
}

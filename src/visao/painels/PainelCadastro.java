package projeto_cadastro.src.visao.painels;

import projeto_cadastro.src.controller.UsuarioController;
import projeto_cadastro.src.visao.TelaPrincipal;

import javax.swing.*;
import java.awt.*;

import static projeto_cadastro.src.util.Constantes.CADASTRO_BACK;

public class PainelCadastro extends JPanel implements PainelInterface {

    private JTextField textEmailCad = new JTextField(20);
    private JTextField textNomeCad = new JTextField(20);
    private JPasswordField textSenhaCad = new JPasswordField(20);

    private UsuarioController control;
    private TelaPrincipal view;

    public PainelCadastro(UsuarioController control, TelaPrincipal view){
        this.control = control;
        this.view = view;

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

        btnVoltar.addActionListener(e -> { control.voltar(CADASTRO_BACK, this, view); });

        btnEnviar.addActionListener(e -> {
            control.cadastrar(textNomeCad.getText() ,textEmailCad.getText(), new String(textSenhaCad.getPassword()), this, view);
        });

        this.add(painel);
    }

    @Override
    public void limpar() {
        textNomeCad.setText("");
        textEmailCad.setText("");
        textSenhaCad.setText("");
    }
}

package projeto_cadastro.src.visao.painels;

import projeto_cadastro.src.controller.UsuarioController;
import projeto_cadastro.src.visao.TelaPrincipal;

import javax.swing.*;
import java.awt.*;

import static projeto_cadastro.src.util.Constantes.LOGIN_BACK;

public class PainelLogin extends JPanel implements PainelInterface {

    private JTextField textEmailLog = new JTextField(20);

    //temporariamente public (depois vejo como arruma)
    public JPasswordField textSenhaLog = new JPasswordField(20);

    private UsuarioController control;
    private TelaPrincipal view;

    public PainelLogin(UsuarioController control, TelaPrincipal view){
        this.control = control;
        this.view = view;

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

        btnVoltar.addActionListener(e -> { control.voltar(LOGIN_BACK, this, view); });

        btnEnviar.addActionListener(e -> {
            control.login(textEmailLog.getText(), new String(textSenhaLog.getPassword()), this, view);
        });

        this.add(painel);
    }

    @Override
    public void limpar() {
        textEmailLog.setText("");
        textSenhaLog.setText("");
    }
}

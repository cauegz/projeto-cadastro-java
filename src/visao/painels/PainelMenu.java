package projeto_cadastro.src.visao.painels;

import projeto_cadastro.src.controller.UsuarioController;
import projeto_cadastro.src.visao.TelaPrincipal;

import javax.swing.*;

import static projeto_cadastro.src.util.Constantes.CADASTRO_KEY;
import static projeto_cadastro.src.util.Constantes.LOGIN_KEY;

public class PainelMenu extends JPanel implements PainelInterface {
    private UsuarioController control;
    private TelaPrincipal view;

    public PainelMenu(UsuarioController control, TelaPrincipal view){
        this.control = control;
        this.view = view;

        JPanel painel = new JPanel();

        JButton botaoCadastro = new JButton("Cadastrar");
        JButton botaoLogin = new JButton("Login");
        JButton botaoListar = new JButton("Listar Todos");

        painel.add(botaoListar);
        painel.add(botaoCadastro);
        painel.add(botaoLogin);

        botaoCadastro.addActionListener(e -> { view.goTo(CADASTRO_KEY); });
        botaoLogin.addActionListener(e -> { view.goTo(LOGIN_KEY); });
        botaoListar.addActionListener(e -> { control.listar(); });

        this.add(painel);
    }

    @Override
    public void limpar() {
    }
}

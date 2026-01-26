package projeto_cadastro.src.visao.painels;

import projeto_cadastro.src.controller.UsuarioController;
import projeto_cadastro.src.util.Sessao;
import projeto_cadastro.src.visao.TelaPrincipal;

import javax.swing.*;

public class PainelHome extends JPanel implements PainelInterface {

    private UsuarioController control;
    private TelaPrincipal view;

    private JLabel welcome;

    public PainelHome(UsuarioController control, TelaPrincipal view) {
        this.control = control;
        this.view = view;

        this.welcome = new JLabel("Bem vindo ao meu sistema: ");

        JButton btnlogout = new JButton("Logout");

        JPanel painel = new JPanel();

        painel.add(welcome);
        painel.add(btnlogout);

        btnlogout.addActionListener( e -> {
            control.logout(view);
        });

        this.add(painel);
    }

    @Override
    public void limpar() {
    }

    public void atualizaDados(){
        if(Sessao.estaLogado()) {
            this.welcome.setText("Bem-vindo ao meu sistema: " + Sessao.getUser().getName());
        } else {
            this.welcome = new JLabel("Erro: usuário nulo");
        }
    }

    private void logout(){
        Sessao.limparSessao();
    }
}

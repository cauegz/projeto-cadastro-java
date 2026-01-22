package projeto_cadastro.src.visao.painels;

import projeto_cadastro.src.controller.UsuarioController;
import projeto_cadastro.src.visao.TelaPrincipal;

import javax.swing.*;

public class PainelHome extends JPanel implements PainelInterface {

    private UsuarioController control;
    private TelaPrincipal view;

    public PainelHome(UsuarioController control, TelaPrincipal view) {
        this.control = control;
        this.view = view;

        JPanel painel = new JPanel();

        this.add(painel);
    }

    @Override
    public void limpar() {
    }
}

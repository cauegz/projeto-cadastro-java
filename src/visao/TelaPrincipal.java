package projeto_cadastro.src.visao;

import projeto_cadastro.src.controller.UsuarioController;
import projeto_cadastro.src.visao.painels.*;

import javax.swing.*;
import java.awt.*;

import static projeto_cadastro.src.util.Constantes.*;

public class TelaPrincipal extends JFrame {
    UsuarioController control;

    private CardLayout cl = new CardLayout();
    private JPanel c = new JPanel(cl);

    private PainelLogin pLogin;
    private PainelCadastro pCadastro;
    private PainelHome pHome;
    private PainelMenu pMenu;

    public TelaPrincipal(UsuarioController control){
        this.control = control;

        configuraJanela();

        //cria os paineis que vao ser gerenciados pelo cardLayout
        this.pCadastro = new PainelCadastro(control, this);
        this.pLogin = new PainelLogin(control, this);
        this.pMenu = new PainelMenu(control, this);
        this.pHome = new PainelHome(control, this);

        //adiciona os paineis em um painel, para depois o carLayout poder decidir qual utilizar
        c.add(pMenu, MENU_KEY);
        c.add(pLogin, LOGIN_KEY);
        c.add(pCadastro, CADASTRO_KEY);
        c.add(pHome, HOME_KEY);

        //adiciona o painel já com as telas dentro na janela
        add(c, BorderLayout.CENTER);

        setVisible(true);
    }

    private void configuraJanela(){
        setTitle("Projeto Login");
        setSize(LARGURA_JANELA, ALTURA_JANELA);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
    }

    public void goTo(String key){
        if(key.equals(HOME_KEY)){
            pHome.atualizaDados();
        }
        cl.show(c, key);
    }

    public void limparSenhaLogin(){
        pLogin.textSenhaLog.setText("");
    }
}

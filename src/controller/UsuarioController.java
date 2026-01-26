package projeto_cadastro.src.controller;

import projeto_cadastro.src.service.CadastroUsuarioService;
import projeto_cadastro.src.util.Sessao;
import projeto_cadastro.src.visao.TelaPrincipal;
import projeto_cadastro.src.visao.painels.PainelCadastro;
import projeto_cadastro.src.visao.painels.PainelInterface;

import javax.swing.*;

import static projeto_cadastro.src.util.Constantes.*;

public class UsuarioController {
    CadastroUsuarioService service;

    public UsuarioController(CadastroUsuarioService service){
        this.service = service;
    }
    public void cadastrar(String name, String emailUser, String senhaUser, PainelInterface painelAtual, TelaPrincipal view){
        try{
            service.cadastro(name, emailUser, senhaUser);
            JOptionPane.showMessageDialog(null, "Usuário cadastrado com sucesso");

            painelAtual.limpar();
            view.goTo(LOGIN_KEY);
        } catch (IllegalArgumentException erro) {
            JOptionPane.showMessageDialog(null, "Erro: " + erro.getMessage());
        }
    }

    public void listar(){
        String listaFormatada = service.obterlistaUsuarios();

        JOptionPane.showMessageDialog(null, listaFormatada);
    }

    public void login(String email, String senha, PainelInterface painelAtual, TelaPrincipal view){
        try{
            service.login(email, senha);
            JOptionPane.showMessageDialog(null, "Login realizado com sucesso");
            painelAtual.limpar();
            view.goTo(HOME_KEY);

        }catch (IllegalArgumentException erro){
             JOptionPane.showMessageDialog(null, "Erro: " + erro.getMessage());
             view.limparSenhaLogin();
        }
    }

    public void voltar(int id, PainelInterface painelAtual, TelaPrincipal view){
        view.goTo(MENU_KEY);
        switch (id){
            case LOGIN_BACK:
                painelAtual.limpar();
                break;
            case CADASTRO_BACK:
                painelAtual.limpar();
                break;
        }
    }

    public void logout(TelaPrincipal view){
        Sessao.limparSessao();
        view.goTo(MENU_KEY);
    }
}

package projeto_cadastro.src.controller;

import projeto_cadastro.src.domain.Email;
import projeto_cadastro.src.domain.Senha;
import projeto_cadastro.src.domain.Usuario;
import projeto_cadastro.src.repository.UsuarioRepository;
import projeto_cadastro.src.service.CadastroUsuarioService;

import javax.swing.*;
import java.util.List;

public class UsuarioController {
    CadastroUsuarioService service;
    UsuarioRepository repository;
    public UsuarioController(CadastroUsuarioService service, UsuarioRepository repository){
        this.service = service;
        this.repository = repository;
    }
    public String cadastrar(String name, String emailUser, String senhaUser){
        try{
            Senha senha = new Senha(senhaUser);
            Email email = new Email(emailUser);

            if(service.cadastro(name, email, senha)) {
                return "Usuário cadastrado com sucesso";
            }
        } catch (IllegalArgumentException erro) {
            return "Erro: " + erro.getMessage();
        }
        return "";
    }

    public String listar(){
        List<Usuario> ArrayLista = repository.listarTodos();
        return ArrayLista.toString();
    }

    public String login(String email, String senha){
        try{
            if(service.login(email, senha)) {
                return "Login realizado";
            }
        }catch (IllegalArgumentException erro){
             return "Erro: " + erro.getMessage();
        }
        return "";
    }
}

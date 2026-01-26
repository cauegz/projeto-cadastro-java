package projeto_cadastro.src.service;

import projeto_cadastro.src.domain.Email;
import projeto_cadastro.src.domain.Senha;
import projeto_cadastro.src.domain.Usuario;
import projeto_cadastro.src.repository.UsuarioRepository;
import projeto_cadastro.src.util.Sessao;

import java.util.List;

public class CadastroUsuarioService {

    private UsuarioRepository UserRepository;

    public CadastroUsuarioService(UsuarioRepository UserRepository){
        this.UserRepository = UserRepository;
    }

    public void cadastro(String name, String emailUser, String senhaUser){
        Email email = new Email(emailUser);
        if(this.UserRepository.emailExiste(email)){
            throw new IllegalArgumentException("Email já cadastrado");
        }
        Senha senha = new Senha(senhaUser);
        Usuario user = new Usuario(name, email, senha);
        this.UserRepository.salvar(user);
    }

    public void login(String emailUser, String senhaUser){
        Usuario user = this.UserRepository.usuarioPorEmail(emailUser);

        if(user == null){
            throw new IllegalArgumentException("Email não cadastrado");
        }

        if (user.getSenha().verificaSenha(senhaUser)) {
            Sessao.setUser(user);
            return;
        } else {
            throw new IllegalArgumentException("Senha incorreta");
        }
    }

    public String obterlistaUsuarios(){
        List<Usuario> ArrayLista = UserRepository.listarTodos();
        StringBuilder sb = new StringBuilder();
        if(ArrayLista.isEmpty()){
            return "Sem usuários cadastrados";
        }
        sb.append("-----LISTA DE USUÁSIOS-----\n\n");
        for(Usuario u : ArrayLista){
            sb.append("Nome: " + u.getName())
                    .append(" | Email: " + u.getEmail().getEmail());
        }
        return sb.toString();
    }
}

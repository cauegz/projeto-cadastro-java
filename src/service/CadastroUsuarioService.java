package projeto_cadastro.src.service;

import projeto_cadastro.src.domain.Email;
import projeto_cadastro.src.domain.Senha;
import projeto_cadastro.src.domain.Usuario;
import projeto_cadastro.src.repository.UsuarioRepository;

public class CadastroUsuarioService {

    private UsuarioRepository UserRepository;

    public CadastroUsuarioService(UsuarioRepository UserRepository){
        this.UserRepository = UserRepository;
    }

    public boolean cadastro(String name, Email email, Senha senha){
        Usuario user = new Usuario(name, email, senha);
        return this.UserRepository.salvar(user);
    }

    public boolean login(String emailUser, String senhaUser){
        Usuario user = this.UserRepository.usuarioPorEmail(emailUser);
        if(user == null){
            throw new IllegalArgumentException("Email não cadastrado");
        }
        if(this.UserRepository.emailExiste(emailUser)) {
            if (user.getSenha().verificaSenha(senhaUser)) {
                return true;
            } else {
                throw new IllegalArgumentException("Senha incorreta");
            }
        } else {
            throw new IllegalArgumentException("Email não existe");
        }
    }
}

package projeto_cadastro.src.service;

import projeto_cadastro.src.domain.Email;
import projeto_cadastro.src.domain.Usuario;
import projeto_cadastro.src.repository.UsuarioRepository;

public class CadastroUsuarioService {

    private UsuarioRepository UserRepository;

    public CadastroUsuarioService(UsuarioRepository UserRepository){
        this.UserRepository = UserRepository;
    }
    public String cadastro(String name, Email email){
        Usuario user = new Usuario(name, email);
        boolean result = this.UserRepository.salvar(user);
        if(result){
            return "Usuario cadastrado com sucesso";
        } else {
            return "Usuário não cadastrado";
        }
    }

}

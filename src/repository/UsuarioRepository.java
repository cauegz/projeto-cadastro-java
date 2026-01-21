package projeto_cadastro.src.repository;

import projeto_cadastro.src.domain.Email;
import projeto_cadastro.src.domain.Usuario;

import java.util.ArrayList;
import java.util.List;

public class UsuarioRepository {
    private List<Usuario> usuarios = new ArrayList<>();

    public boolean salvar(Usuario usuario){
        return this.usuarios.add(usuario);
    }

    public List<Usuario> listarTodos(){
        return new ArrayList<>(usuarios);
    }

    public boolean emailExiste(String email){
        for(int i = 0; i<usuarios.size(); i++){
            Usuario u = usuarios.get(i);
            //se der dois getEmail ele retorna a string email e nao o objeto email
            if(u.getEmail().getEmail().equals(email)){
                return true;
            }
        }
        return false;
    }

    public Usuario usuarioPorEmail(String emailUser){
        for(int i = 0; i < usuarios.size(); i++){
            Usuario u = usuarios.get(i);
            if(u.getEmail().getEmail().equals(emailUser)){
                return usuarios.get(i);
            }
        }
        return null;
    }

    public boolean emailExiste(Email email){
        return usuarios.stream().anyMatch(u -> u.getEmail().equals(email));
    }
}

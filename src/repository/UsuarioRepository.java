package projeto_cadastro.src.repository;

import projeto_cadastro.src.domain.Usuario;

import java.util.ArrayList;
import java.util.List;

public class UsuarioRepository {
    private List<Usuario> usuarios = new ArrayList<>();

    public boolean salvar(Usuario usuario){
        boolean result = this.usuarios.add(usuario);
        if(result){
            return true;
        } else {
            return false;
        }
    }

    public List<Usuario> listarTodos(){
        return new ArrayList<>(usuarios);
    }
}

package projeto_cadastro.src;

import projeto_cadastro.src.controller.UsuarioController;
import projeto_cadastro.src.domain.Email;
import projeto_cadastro.src.domain.Usuario;
import projeto_cadastro.src.repository.UsuarioRepository;
import projeto_cadastro.src.service.CadastroUsuarioService;
import projeto_cadastro.src.visao.TelaCadastro;

import java.util.List;

public class Main {
    public static void main(String[] args){

        UsuarioRepository repository = new UsuarioRepository();
        CadastroUsuarioService service = new CadastroUsuarioService(repository);

        UsuarioController controller = new UsuarioController(service, repository);

        TelaCadastro tela = new TelaCadastro(controller);
    }
}

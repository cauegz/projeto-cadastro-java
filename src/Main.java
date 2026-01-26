package projeto_cadastro.src;

import projeto_cadastro.src.controller.UsuarioController;
import projeto_cadastro.src.repository.UsuarioRepository;
import projeto_cadastro.src.service.CadastroUsuarioService;
import projeto_cadastro.src.visao.TelaPrincipal;

public class Main {
    public static void main(String[] args){

        UsuarioRepository repository = new UsuarioRepository();
        CadastroUsuarioService service = new CadastroUsuarioService(repository);

        UsuarioController controller = new UsuarioController(service);

        TelaPrincipal tela = new TelaPrincipal(controller);
    }
}

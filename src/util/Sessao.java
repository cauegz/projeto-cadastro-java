package projeto_cadastro.src.util;

import projeto_cadastro.src.domain.Usuario;

public class Sessao {
    private static Usuario user;

    public static Usuario getUser() {
        return user;
    }

    public static void setUser(final Usuario user) {
        Sessao.user = user;
    }

    public static void limparSessao(){
        Sessao.user = null;
    }

    public static boolean estaLogado() {
        return user != null;
    }
}

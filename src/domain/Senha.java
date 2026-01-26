package projeto_cadastro.src.domain;

import org.mindrot.jbcrypt.BCrypt;

public class Senha {
    private String senhaHash;
    public Senha(String senha){
        validarSenha(senha);
        this.senhaHash = BCrypt.hashpw(senha, BCrypt.gensalt());
    }

    private Senha(String hashBanco, boolean isHash){
        this.senhaHash = hashBanco;
    }

    public static Senha criaSenhaBanco(String hashBanco){
        return new Senha(hashBanco, true);
    }

    public boolean verificaSenha(String senhaUsuario){
        return BCrypt.checkpw(senhaUsuario, this.senhaHash);
    }

    @Override
    public String toString() {
        return "Senha{" +
                "senhaHash='" + "********" + '\'' +
                '}';
    }

    public String getSenhaHash() {
        return this.senhaHash;
    }

    public void validarSenha(String senha){
        if(senha == null || senha.isBlank()){
            throw new IllegalArgumentException("Senha não pode ser vazia");
        }
        if(senha.length() < 8){
            throw new IllegalArgumentException("Sua senha deve conter no mínimo 8 caracteres");
        }
        if(!senha.matches(".*[0-9].*")){
            throw new IllegalArgumentException("Sua senha deve conter ao menos 1 número");
        }
        if(!senha.matches(".*[@#$%¨¨&*()!_-].*")){
            throw new IllegalArgumentException("Sua senha deve conter ao menos 1 símbolo");
        }
        if(!senha.matches(".*[a-zA-Z].*")){
            throw new IllegalArgumentException("Sua senha deve conter ao menos 1 letra");
        }
        if(senha.toLowerCase().equals(senha) || senha.toUpperCase().equals(senha)){
            throw new IllegalArgumentException("Sua senha deve conter ao menos 1 letra maiúscula e 1 minúscula");
        }
    }
}

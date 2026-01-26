package projeto_cadastro.src.domain;

public class Usuario {

    private String name;
    private Email email;
    private Senha senha;

    public Usuario(String name, Email email, Senha senha){
        if(name.isBlank() || name == null){
            throw new IllegalArgumentException("Nome não deve ser nulo");
        }
        this.name = name;
        this.email = email;
        this.senha = senha;
    }

    public Senha getSenha() {
        return this.senha;
    }

    public Email getEmail() {
        return this.email;
    }

    @Override
    public String toString() {
        return "Usuario{" +
                "name='" + name + '\'' +
                ", email=" + email.getEmail() +
                '}';
    }

    public String getName() {
        return this.name;
    }
}

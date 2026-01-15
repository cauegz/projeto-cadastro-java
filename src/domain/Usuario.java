package projeto_cadastro.src.domain;

public class Usuario {

    private String name;
    private Email email;

    public Usuario(String name, Email email){
        if(name.isBlank() || name == null){
            throw new IllegalArgumentException("Nome não deve ser nulo");
        }
        this.name = name;
        this.email = email;
    }

    @Override
    public String toString() {
        return "Usuario{" +
                "name='" + name + '\'' +
                ", email=" + email.getEmail() +
                '}';
    }
}

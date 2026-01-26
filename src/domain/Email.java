package projeto_cadastro.src.domain;

import java.util.Objects;

public class Email {
    private String email;
    public Email(String email){
        if(email == null){
            throw new IllegalArgumentException("Valor é nulo");
        }
        email = email.trim();
        if(email.isEmpty()){
            throw new IllegalArgumentException("Email vazio");
        }
        //garante a sintaxe basica do email
        if(!email.matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$")){
            throw new IllegalArgumentException("Email inválido");
        }
        this.email = email;
    }
    public String getEmail(){
        return this.email;
    }

    @Override
    public boolean equals(final Object o) {
        if ((null == o) || (this.getClass() != o.getClass())) {
            return false;
        }
        final Email email1 = (Email) o;
        return Objects.equals(this.email, email1.email);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(this.email);
    }
}

package projeto_cadastro.src.domain;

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
}

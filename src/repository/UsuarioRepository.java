package projeto_cadastro.src.repository;

import projeto_cadastro.src.domain.Email;
import projeto_cadastro.src.domain.Senha;
import projeto_cadastro.src.domain.Usuario;
import projeto_cadastro.src.util.Conexao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UsuarioRepository {
    private List<Usuario> usuarios = new ArrayList<>();

    public void salvar(Usuario usuario){
        String sql = "INSERT INTO USUARIO (nome,email,senha) VALUES (?, ?, ?)";

        try(Connection conn = Conexao.getConexao();
            PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, usuario.getName());
            stmt.setString(2, usuario.getEmail().getEmail());
            stmt.setString(3, usuario.getSenha().getSenhaHash());

            stmt.executeUpdate();
        } catch (SQLException e){
            throw new RuntimeException("Erro ao inserir dados no banco: " + e);
        }
    }

    public List<Usuario> listarTodos(){
        List<Usuario> listaUsuarios = new ArrayList<>();
        String sql = "SELECT * FROM USUARIO";
        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()){

            while(rs.next()){
                String nome = rs.getString("nome");
                String email = rs.getString("email");
                String hash = rs.getString("senha");

                Senha senhaVO = Senha.criaSenhaBanco(hash);
                Email emailVO = new Email(email);

                Usuario usuario = new Usuario(nome, emailVO, senhaVO);

                listaUsuarios.add(usuario);
            }

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar usuários: " + e);
        }
        return listaUsuarios;
    }

    public Usuario usuarioPorEmail(String emailUser){
        Usuario usuario = null;
        String sql = "SELECT nome, email, senha FROM USUARIO WHERE email = ?";
        try(Connection conn = Conexao.getConexao();
            PreparedStatement stmt = conn.prepareStatement(sql);) {

            stmt.setString(1, emailUser);

            try(ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    String nome = rs.getString("nome");
                    String email = rs.getString("email");
                    String hash = rs.getString("senha");

                    Senha senhaVO = Senha.criaSenhaBanco(hash);
                    Email emailVO = new Email(email);

                    usuario = new Usuario(nome, emailVO, senhaVO);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return usuario;
    }

    public boolean emailExiste(Email email){
        String emailString = email.getEmail();
        String sql = "SELECT 1 FROM USUARIO WHERE email = ?";
        try(Connection conn = Conexao.getConexao();
            PreparedStatement stmt = conn.prepareStatement(sql);) {

            stmt.setString(1, emailString);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()){
                    return true;
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao verificar se o email existe: " + e);
        }
        return false;
    }
}

package exercicio4;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Usuario {

    private String nome;
    private String email;
    private List<Endereco> enderecos;

    public Usuario(String nome, String email) {
        this.nome = nome;
        this.email = email;
        this.enderecos = new ArrayList<>();
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Retorna uma lista imutável para evitar modificações externas diretas.
     */
    public List<Endereco> getEnderecos() {
        return Collections.unmodifiableList(enderecos);
    }

    /**
     * Método seguro para adicionar um endereço ao usuário,
     * ocultando o acesso à lista interna.
     */
    public void adicionarEndereco(Endereco endereco) {
        this.enderecos.add(endereco);
    }
}


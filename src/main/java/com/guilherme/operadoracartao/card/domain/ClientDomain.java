package com.guilherme.operadoracartao.card.domain;


public class ClientDomain {

    private Long id;

    private String nome;
    private String email;
    private Integer idade;
    private String cpf;
    private double rendaMensal;

    private AddressDomain endereco;

    private CardDomain cartao;

    public ClientDomain(Long id, String nome, String email, Integer idade, String cpf, double rendaMensal, AddressDomain endereco, CardDomain cartao) {
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.idade = idade;
        this.cpf = cpf;
        this.rendaMensal = rendaMensal;
        this.endereco = endereco;
        this.cartao = cartao;
    }

    public ClientDomain() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public Integer getIdade() {
        return idade;
    }

    public void setIdade(Integer idade) {
        this.idade = idade;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public double getRendaMensal() {
        return rendaMensal;
    }

    public void setRendaMensal(double rendaMensal) {
        this.rendaMensal = rendaMensal;
    }

    public AddressDomain getEndereco() {
        return endereco;
    }

    public void setEndereco(AddressDomain endereco) {
        this.endereco = endereco;
    }

    public CardDomain getCartao() {
        return cartao;
    }

    public void setCartao(CardDomain cartao) {
        this.cartao = cartao;
    }
}

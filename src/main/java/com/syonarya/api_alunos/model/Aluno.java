package com.syonarya.api_alunos.model;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity   //representa a tabela no banco de dados
public class Aluno {

    @Id  //Essa anotação indica que o campo anotado (no caso, id) é a chave primária da tabela no banco de dados.
    @GeneratedValue(strategy = GenerationType.IDENTITY)  //Essa anotação define a estratégia de geração automática do valor da chave primária.
    private Long id;

    private String nome;
    private int idade;

    public Aluno(){
        //O JPA (Java Persistence API) usa reflexão para criar objetos. Isso significa que ele precisa instanciar sua classe
        // Aluno automaticamente, sem saber quais valores ela deve ter ainda.
    }

    public Aluno(String nome, int idade){
        this.nome = nome;
        this.idade = idade;
    }

    //getters e setters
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

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }
}

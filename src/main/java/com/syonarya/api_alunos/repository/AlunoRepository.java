package com.syonarya.api_alunos.repository;

import com.syonarya.api_alunos.model.Aluno;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AlunoRepository extends JpaRepository<Aluno, Long> {

//Você está criando uma interface Java pública chamada AlunoRepository, que é o
// componente responsável por fazer operações com a tabela aluno no banco de dados.

    //extends JpaRepository<Aluno, Long>
    //Você está dizendo que essa interface herda (extends) da interface JpaRepository e define:
    //
    //Aluno: a entidade (ou seja, a classe que será usada para mapear a tabela).
    //
    //Long: o tipo da chave primária (ID) da entidade Aluno.

    //O que o JpaRepository oferece automaticamente?
    //Ao herdar de JpaRepository, você não precisa escrever métodos para as operações básicas. Já vem tudo pronto! 😍
    //
    //Você pode, por exemplo, usar diretamente:
    //
    //🔄 Métodos já prontos:
    //Método	O que faz
    //save(Aluno aluno)=	Salva ou atualiza um aluno
    //findById(Long id)=	Busca um aluno pelo ID
    //findAll()=	Lista todos os alunos
    //deleteById(Long id)=	Remove um aluno pelo ID
    //count()=	Conta o total de alunos
}

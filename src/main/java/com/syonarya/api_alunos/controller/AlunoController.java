package com.syonarya.api_alunos.controller;

import com.syonarya.api_alunos.model.Aluno;
import com.syonarya.api_alunos.repository.AlunoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController  //Essa anotação transforma a classe em um controlador REST, ou seja, ela será responsável por responder requisições HTTP como GET, POST, PUT e DELETE.
@RequestMapping("/alunos")  //Essa anotação define o caminho base da URL que esse controlador vai atender
public class AlunoController {

/*@Autowired: Essa anotação é usada pelo Spring para fazer a injeção de dependência automática.
Ou seja: o Spring cria e fornece um objeto do tipo AlunoRepository para você, sem que você precise instanciar com new.
O Spring cuida da criação e gerenciamento do objeto por você. Isso é parte do que chamamos de Inversão de Controle (IoC).*/
    @Autowired
    private AlunoRepository alunoRepository;  //você está criando um campo do tipo AlunoRepository, que é a sua interface de acesso ao banco de dados.
/*Quando o Spring inicializa a aplicação, ele:
Procura uma implementação de AlunoRepository (que o Spring Data JPA gera automaticamente);
Cria uma instância dessa implementação;
Injeta essa instância no campo alunoRepository da sua classe (por exemplo, no AlunoController ou no AlunoService).
Você pode então usar alunoRepository para acessar o banco de dados sem se preocupar em instanciá-lo manualmente.*/

    @GetMapping  //Essa anotação diz que o método abaixo vai responder a requisições HTTP do tipo GET.
    public List<Aluno> listarAluno(){
        return alunoRepository.findAll();

/*public List<Aluno> listarAluno()
Esse é um método público que:
Retorna uma lista de alunos (List<Aluno>);
O nome do método pode ser qualquer um (listarAluno é só um nome descritivo);
Ele será chamado quando alguém fizer uma requisição GET no endpoint /alunos
(considerando que você colocou @RequestMapping("/alunos") na classe).*/

    }

    @PostMapping //Essa anotação indica que esse método será executado quando a API receber uma requisição HTTP do tipo POST
    //No contexto de uma API REST, usamos POST para criar um novo recurso — neste caso, um novo aluno.
    public Aluno adicionarAluno(@RequestBody Aluno aluno){
        return alunoRepository.save(aluno);

/*public Aluno adicionarAluno(@RequestBody Aluno aluno)
Esse método:
É público, ou seja, acessível pela requisição HTTP;
Se chama adicionarAluno, mas o nome é livre — o que importa é a anotação @PostMapping;
Recebe como parâmetro um objeto JSON que representa um aluno, que será convertido automaticamente
em um objeto Java da classe Aluno graças à anotação @RequestBody.
@RequestBody Aluno aluno
Essa anotação diz ao Spring:
“Espere um JSON no corpo da requisição e transforme esse JSON em um objeto Aluno.”*/
    }

}

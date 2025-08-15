package com.syonarya.api_alunos.controller;


import com.syonarya.api_alunos.model.Aluno;
import com.syonarya.api_alunos.repository.AlunoRepository;
import net.minidev.json.writer.BeansMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;


import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;

@WebMvcTest(AlunoController.class)
public class AlunoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private AlunoRepository alunoRepository;

    @Test
    public void testListarAlunos()throws Exception{
        when(alunoRepository.findAll()).thenReturn(List.of(new Aluno( "Teste", 10)));

        mockMvc.perform(get("/alunos"))
                .andExpect(status().isOk());

    }
}

package com.victor.HelpDesk.services;

import com.victor.HelpDesk.dto.chamados.ChamadoAtualizarDto;
import com.victor.HelpDesk.dto.chamados.ChamadoCriarDto;
import com.victor.HelpDesk.entity.Chamado;
import com.victor.HelpDesk.entity.Cliente;
import com.victor.HelpDesk.entity.Tecnico;
import com.victor.HelpDesk.enums.Prioridade;
import com.victor.HelpDesk.enums.Status;
import com.victor.HelpDesk.exceptions.ObjectNotFoundException;
import com.victor.HelpDesk.repository.ChamadoRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ChamadoServiceTest {

    @Mock
    private ChamadoRepository chamadoRepository;
    @Mock
    private TecnicoService tecnicoService;
    @Mock
    private ClienteService clienteService;

    @InjectMocks
    private ChamadoService chamadoService;

    private Tecnico tecnico;
    private Cliente cliente;
    private Chamado chamado;

    @BeforeEach
    void setUp() {
        tecnico = new Tecnico();
        tecnico.setId(1);
        cliente = new Cliente();
        cliente.setId(2);

        chamado = new Chamado();
        chamado.setId(10);
        chamado.setTitulo("Erro no sistema");
        chamado.setObservacoes("Sistema trava ao fazer login");
        chamado.setPrioridade(Prioridade.Alta);
        chamado.setStatus(Status.Aberto);
        chamado.setTecnico(tecnico);
        chamado.setCliente(cliente);
    }

    @Test
    @DisplayName("findById retorna o chamado quando ele existe")
    void findById_quandoExiste_retornaChamado() {
        when(chamadoRepository.findById(10)).thenReturn(Optional.of(chamado));

        Chamado resultado = chamadoService.findById(10);

        assertEquals(10, resultado.getId());
        assertEquals("Erro no sistema", resultado.getTitulo());
    }

    @Test
    @DisplayName("findById lança exceção quando o chamado não existe")
    void findById_quandoNaoExiste_lancaExcecao() {
        when(chamadoRepository.findById(99)).thenReturn(Optional.empty());

        ObjectNotFoundException ex = assertThrows(
                ObjectNotFoundException.class,
                () -> chamadoService.findById(99));
        assertTrue(ex.getMessage().contains("99"));
    }

    @Test
    @DisplayName("create monta o chamado com técnico, cliente, prioridade e status do DTO")
    void create_montaChamadoESalva() {
        ChamadoCriarDto dto = new ChamadoCriarDto();
        dto.setTitulo("Impressora não funciona");
        dto.setObservacoes("Impressora do setor financeiro parada");
        dto.setPrioridade(Prioridade.Media);
        dto.setStatus(Status.Aberto);
        dto.setTecnico(1);
        dto.setCliente(2);

        when(tecnicoService.findById(1)).thenReturn(tecnico);
        when(clienteService.findById(2)).thenReturn(cliente);
        when(chamadoRepository.save(any(Chamado.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Chamado resultado = chamadoService.create(dto);

        assertEquals("Impressora não funciona", resultado.getTitulo());
        assertEquals(Prioridade.Media, resultado.getPrioridade());
        assertEquals(Status.Aberto, resultado.getStatus());
        assertEquals(tecnico, resultado.getTecnico());
        assertEquals(cliente, resultado.getCliente());
        verify(chamadoRepository).save(any(Chamado.class));
    }

    @Test
    @DisplayName("update para Encerrado preenche a data de fechamento")
    void update_paraEncerrado_preencheDataFechamento() {
        ChamadoAtualizarDto dto = new ChamadoAtualizarDto();
        dto.setTitulo("Erro no sistema");
        dto.setObservacoes("Resolvido");
        dto.setPrioridade(Prioridade.Alta);
        dto.setStatus(Status.Encerrado);
        dto.setTecnico(1);
        dto.setCliente(2);

        when(chamadoRepository.findById(10)).thenReturn(Optional.of(chamado));
        when(tecnicoService.findById(1)).thenReturn(tecnico);
        when(clienteService.findById(2)).thenReturn(cliente);
        when(chamadoRepository.save(any(Chamado.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Chamado resultado = chamadoService.update(10, dto);

        assertEquals(Status.Encerrado, resultado.getStatus());
        assertEquals(LocalDate.now(), resultado.getDataFechamento());
    }

    @Test
    @DisplayName("update para Andamento não preenche a data de fechamento")
    void update_paraAndamento_naoPreencheDataFechamento() {
        ChamadoAtualizarDto dto = new ChamadoAtualizarDto();
        dto.setTitulo("Erro no sistema");
        dto.setObservacoes("Em análise");
        dto.setPrioridade(Prioridade.Alta);
        dto.setStatus(Status.Andamento);
        dto.setTecnico(1);
        dto.setCliente(2);

        when(chamadoRepository.findById(10)).thenReturn(Optional.of(chamado));
        when(tecnicoService.findById(1)).thenReturn(tecnico);
        when(clienteService.findById(2)).thenReturn(cliente);
        when(chamadoRepository.save(any(Chamado.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Chamado resultado = chamadoService.update(10, dto);

        assertEquals(Status.Andamento, resultado.getStatus());
        assertNull(resultado.getDataFechamento());
    }
}

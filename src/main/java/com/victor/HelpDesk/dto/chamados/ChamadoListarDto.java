package com.victor.HelpDesk.dto.chamados;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.victor.HelpDesk.entity.Chamado;
import com.victor.HelpDesk.enums.Prioridade;
import com.victor.HelpDesk.enums.Status;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;

import java.io.Serializable;
import java.time.LocalDate;

@Getter
@Schema(description = "DTO de retorno de chamado")
public class ChamadoListarDto implements Serializable {
    private static final long serialVersionUID = 1L;

    @Schema(description = "ID do chamado", example = "1")
    private Integer id;

    @JsonFormat(pattern = "dd/MM/yyyy")
    @Schema(description = "Data de abertura", example = "18/03/2026")
    private LocalDate dataAbertura = LocalDate.now();

    @JsonFormat(pattern = "dd/MM/yyyy")
    @Schema(description = "Data de fechamento", example = "20/03/2026")
    private LocalDate dataFechamento;

    @Schema(description = "Prioridade do chamado", example = "ALTA")
    private Prioridade prioridade;

    @Schema(description = "Status do chamado", example = "FINALIZADO")
    private Status status;

    @Schema(description = "Título do chamado", example = "Erro no sistema")
    private String titulo;

    @Schema(description = "Descrição do problema", example = "Sistema travando ao fazer login")
    private String observacoes;

    @Schema(description = "ID do técnico responsável", example = "2")
    private Integer tecnico;

    @Schema(description = "ID do cliente", example = "5")
    private Integer cliente;

    @Schema(description = "Nome do técnico", example = "Carlos Silva")
    private String nomeTecnico;

    @Schema(description = "Nome do cliente", example = "Victor Carvalho")
    private String nomeCliente;

        public ChamadoListarDto(Chamado chamado){
            this.id = chamado.getId();
            this.dataAbertura = chamado.getDataAbertura();
            this.dataFechamento = chamado.getDataFechamento();
            this.prioridade = chamado.getPrioridade();
            this.status = chamado.getStatus();
            this.titulo = chamado.getTitulo();
            this.observacoes = chamado.getObservacoes();
            this.tecnico = chamado.getTecnico().getId();
            this.cliente = chamado.getCliente().getId();
            this.nomeTecnico = chamado.getTecnico().getNome();
            this.nomeCliente = chamado.getCliente().getNome();
        }

    }

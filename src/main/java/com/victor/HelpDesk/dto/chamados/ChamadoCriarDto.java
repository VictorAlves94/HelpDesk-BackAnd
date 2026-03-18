package com.victor.HelpDesk.dto.chamados;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.victor.HelpDesk.entity.Chamado;
import com.victor.HelpDesk.enums.Prioridade;
import com.victor.HelpDesk.enums.Status;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.validation.constraints.NotNull;
import java.io.Serializable;
import java.time.LocalDate;

@NoArgsConstructor
@Getter
@Setter
@Schema(description = "DTO para criação de chamado")
public class ChamadoCriarDto implements Serializable {
        private static final long serialVersionUID = 1L;

    @JsonFormat(pattern = "dd/MM/yyyy")
    @Schema(description = "Data de abertura do chamado", example = "18/03/2026")
    private LocalDate dataAbertura = LocalDate.now();

    @Schema(description = "Data de fechamento (preenchido automaticamente ao finalizar)", example = "20/03/2026")
    private LocalDate dataFechamento;

    @NotNull(message = "O campo PRIORIDADE é requerido")
    @Schema(description = "Prioridade do chamado", example = "ALTA")
    private Prioridade prioridade;

    @NotNull(message = "O campo STATUS é requerido")
    @Schema(description = "Status do chamado", example = "ABERTO")
    private Status status;

    @NotNull(message = "O campo TITULO é requerido")
    @Schema(description = "Título do chamado", example = "Erro no sistema")
    private String titulo;

    @NotNull(message = "O campo OBSERVAÇÕES é requerido")
    @Schema(description = "Descrição detalhada do problema", example = "Sistema trava ao fazer login")
    private String observacoes;

    @NotNull(message = "O campo TECNICO é requerido")
    @Schema(description = "ID do técnico responsável", example = "2")
    private Integer tecnico;

    @NotNull(message = "O campo CLIENTE é requerido")
    @Schema(description = "ID do cliente solicitante", example = "5")
    private Integer cliente;


        public ChamadoCriarDto(Chamado chamado) {
            this.dataAbertura = chamado.getDataAbertura();
            this.dataFechamento = chamado.getDataFechamento();
            this.prioridade = chamado.getPrioridade();
            this.status = chamado.getStatus();
            this.titulo = chamado.getTitulo();
            this.observacoes = chamado.getObservacoes();
            this.tecnico = chamado.getTecnico().getId();
            this.cliente = chamado.getCliente().getId();
        }

    }
    

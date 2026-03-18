package com.victor.HelpDesk.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

import javax.validation.constraints.NotBlank;

@Getter
@Setter
@Schema(description = "DTO para autenticação (login)")
public class CredenciaisDto {

    @NotBlank(message = "O email é obrigatório")
    @Schema(description = "Email do usuário", example = "admin@email.com")
    private String email;

    @NotBlank(message = "A senha é obrigatória")
    @Schema(description = "Senha do usuário", example = "123")
    private String senha;
}

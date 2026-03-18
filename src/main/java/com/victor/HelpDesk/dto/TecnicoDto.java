package com.victor.HelpDesk.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.victor.HelpDesk.entity.Tecnico;
import com.victor.HelpDesk.enums.Perfil;
import io.swagger.v3.oas.annotations.media.Schema;

import javax.validation.constraints.NotNull;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

@Schema(description = "DTO de Técnico")

public class TecnicoDto implements Serializable {
    private static final long serialVersionUID = 1L;

    @Schema(description = "ID do técnico", example = "1")
    protected Integer id;


    @NotNull(message = "O campo NOME é obrigatorio!")
    @Schema(description = "Nome do técnico", example = "Carlos Silva")
    protected String nome;


    @NotNull(message = "O campo CPF é obrigatorio!")
    @Schema(description = "CPF", example = "123.456.789-00")
    protected String cpf;


    @NotNull(message = "O campo E-MAIL é obrigatorio!")
    @Schema(description = "Email", example = "tecnico@email.com")
    protected String email;


    @NotNull(message = "O campo SENHA é obrigatorio!")
    @Schema(description = "Senha", example = "123456")
    protected String senha;

    @Schema(
            description = "Perfis do usuário (códigos)",
            example = "[0, 1]"
    )
    protected Set<Integer> perfis = new HashSet<>();

    @JsonFormat(pattern = "dd/MM/yyyy")
    @Schema(description = "Data de criação", example = "18/03/2026")
    protected LocalDate dataCriacao = LocalDate.now();

    public TecnicoDto(){
        super();
        addPerfil(Perfil.Cliente);
    }

    public TecnicoDto(Tecnico obj) {
       super();
        this.id = obj.getId();
        this.nome = obj.getNome();
        this.cpf = obj.getCpf();
        this.email = obj.getEmail();
        this.senha = obj.getSenha();
        this.perfis = obj.getPerfils().stream().map(x -> x.getCodigo()).collect(Collectors.toSet());
        this.dataCriacao = obj.getDataCriacao();
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public Set<Perfil> getPerfils() {
        return perfis.stream().map(x -> Perfil.toEnum(x)).collect(Collectors.toSet());
    }

    public void addPerfil(Perfil perfil) {
        this.perfis.add(perfil.getCodigo());
    }

    public LocalDate getDataCriacao() {
        return dataCriacao;
    }

    public void setDataCriacao(LocalDate dataCriacao) {
        this.dataCriacao = dataCriacao;
    }
}

package com.victor.HelpDesk.controller;

import com.victor.HelpDesk.dto.chamados.ChamadoCreateDto;
import com.victor.HelpDesk.entity.Chamado;
import com.victor.HelpDesk.dto.chamados.ChamadoAtualizarDto;
import com.victor.HelpDesk.dto.chamados.ChamadoListarDto;
import com.victor.HelpDesk.services.ChamadoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import javax.validation.Valid;
import java.net.URI;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping(value ="/chamados")

@Tag(name = "Chamados", description = "Gerenciamento de chamados do sistema HelpDesk")


public class ChamadoController {
    @Autowired
    private ChamadoService service;


    @Operation(summary = "Buscar chamado por ID",
            description = "Retorna um chamado específico baseado no ID informado")

    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Chamado encontrado"),
            @ApiResponse(responseCode = "404", description = "Chamado não encontrado")
    })

    @GetMapping("/{id}")
    public ResponseEntity<ChamadoListarDto> findById(@PathVariable Integer id){
        Chamado obj = service
                .findById(id);
        return ResponseEntity.ok()
                .body(new ChamadoListarDto(obj));
    }


    @Operation(summary = "Buscar chamado por ID",
            description = "Retorna um chamado específico baseado no ID informado")

    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Chamado encontrado"),
            @ApiResponse(responseCode = "404", description = "Chamado não encontrado")
    })
    @GetMapping
    public ResponseEntity<List<ChamadoListarDto>> findAll(){
        List<Chamado> list = service.findAll();
        List<ChamadoListarDto> listDTO = list
                .stream()
                .map(obj -> new ChamadoListarDto(obj))
                .collect(Collectors.toList());
        return ResponseEntity.ok().body(listDTO);
    }

    @Operation(summary = "Listar todos os chamados",
            description = "Retorna todos os chamados cadastrados no sistema")

    @ApiResponse(responseCode = "200", description = "Lista de chamados retornada com sucesso")

    @PostMapping
    public ResponseEntity<ChamadoCreateDto> create(@Valid @RequestBody ChamadoCreateDto objDto){
        Chamado obj = service
                .create(objDto);

        URI uri = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(obj.getId()).toUri();
        return ResponseEntity.created(uri)
                .body(new ChamadoCreateDto(obj));

    }

    @Operation(summary = "Criar novo chamado",
            description = "Abre um novo chamado no sistema")

    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Chamado criado com sucesso"),
            @ApiResponse(responseCode = "400", description = "Erro de validação nos dados enviados")
    })
    @PutMapping("/{id}")
    public  ResponseEntity<ChamadoAtualizarDto> update(@PathVariable Integer id, @Valid @RequestBody ChamadoAtualizarDto objDto){
        Chamado newObj = service
                .update(id,objDto);
        return ResponseEntity.ok()
                .body(new ChamadoAtualizarDto(newObj));
    }


}

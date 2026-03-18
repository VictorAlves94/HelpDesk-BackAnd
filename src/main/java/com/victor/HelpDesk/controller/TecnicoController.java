package com.victor.HelpDesk.controller;

import com.victor.HelpDesk.entity.Tecnico;
import com.victor.HelpDesk.dto.TecnicoDto;
import com.victor.HelpDesk.services.TecnicoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import javax.validation.Valid;
import java.net.URI;
import java.util.List;
import java.util.stream.Collectors;

@Tag(name = "Tecnico", description = "Gerenciamento de tecnicos do sistema")

@RestController
@RequestMapping(value ="/tecnicos")
public class TecnicoController {

    private final TecnicoService tecnicoService;

    public TecnicoController(TecnicoService service) {
        this.tecnicoService = service;
    }

    @Operation(summary = "Buscar tecnico por ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Tecnico encontrado"),
            @ApiResponse(responseCode = "404", description = "Tecnico não encontrado")
    })

    @GetMapping(value ="/{id}")
    public ResponseEntity<TecnicoDto> findById(@PathVariable Integer id) {
        Tecnico obj = tecnicoService.findById(id);
        return ResponseEntity.ok().body(new TecnicoDto(obj));
    }

    @Operation(summary = "Listar todos os tecnicos")
    @ApiResponse(responseCode = "200", description = "Lista de tecnicos")

    @GetMapping
    public ResponseEntity<List<TecnicoDto>> findAll(){
        List<Tecnico> list = tecnicoService.findAll();
        List<TecnicoDto> listDTO = list.stream().map(TecnicoDto::new).collect(Collectors.toList());
        return ResponseEntity.ok().body(listDTO);

        }

    @Operation(summary = "Buscar tecnico por ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Tecnico encontrado"),
            @ApiResponse(responseCode = "404", description = "Tecnico não encontrado")
    })

    @PreAuthorize("hasAnyRole('ADMIN')")
    @PostMapping
    public ResponseEntity<TecnicoDto> create(@Valid @RequestBody TecnicoDto objDto){
    Tecnico newObj =tecnicoService.create(objDto);
        URI uri = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(newObj.getId()).toUri();
    return ResponseEntity.created(uri).body(new TecnicoDto(newObj));
    }

    @Operation(summary = "Atualizar tecnico")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Tecnico atualizado"),
            @ApiResponse(responseCode = "404", description = "Tecnico não encontrado"),
            @ApiResponse(responseCode = "400", description = "Erro de validação")
    })

    @PreAuthorize("hasAnyRole('ADMIN')")
    @PutMapping(value = "/{id}")
    public ResponseEntity<TecnicoDto> update(@PathVariable Integer id,@Valid @RequestBody TecnicoDto objDto){
        Tecnico obj = tecnicoService.update(id,objDto);
        return ResponseEntity.ok().body(new TecnicoDto(obj));

    }

    @Operation(summary = "Deletar tecnico")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Tecnico deletado"),
            @ApiResponse(responseCode = "404", description = "Tecnico não encontrado")
    })

    @PreAuthorize("hasAnyRole('ADMIN')")
    @DeleteMapping(value ="/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id){
        tecnicoService.delete(id);
        return ResponseEntity.noContent().build();

    }


}

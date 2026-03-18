package com.victor.HelpDesk.controller;

import com.victor.HelpDesk.entity.Cliente;
import com.victor.HelpDesk.dto.ClienteDto;
import com.victor.HelpDesk.services.ClienteService;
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
@RequestMapping(value ="/clientes")

@Tag(name = "Clientes", description = "Gerenciamento de clientes do sistema")

public class ClienteController {
    private final ClienteService clienteService;

    public ClienteController(ClienteService clienteService) {
        this.clienteService = clienteService;
    }

    @Operation(summary = "Buscar cliente por ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Cliente encontrado"),
            @ApiResponse(responseCode = "404", description = "Cliente não encontrado")
    })

    @GetMapping(value ="/{id}")
    public ResponseEntity<ClienteDto> findById(@PathVariable Integer id) {
        Cliente obj = clienteService
                .findById(id);
        return ResponseEntity.ok().body(new ClienteDto(obj));
    }

    @Operation(summary = "Listar todos os clientes")
    @ApiResponse(responseCode = "200", description = "Lista de clientes")

    @GetMapping
    public ResponseEntity<List<ClienteDto>> findAll(){
        List<Cliente> list = clienteService.findAll();
        List<ClienteDto> listDTO = list.stream()
                .map(ClienteDto::new)
                .collect(Collectors.toList());
        return ResponseEntity.ok().body(listDTO);

        }

    @Operation(summary = "Buscar cliente por ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Cliente encontrado"),
            @ApiResponse(responseCode = "404", description = "Cliente não encontrado")
    })

    @PostMapping
    public ResponseEntity<ClienteDto> create(@Valid @RequestBody ClienteDto objDto){
        Cliente newObj = clienteService.create(objDto);
        URI uri = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(newObj
                        .getId()).toUri();
    return ResponseEntity.created(uri).body(new ClienteDto(newObj));
    }

    @Operation(summary = "Atualizar cliente")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Cliente atualizado"),
            @ApiResponse(responseCode = "404", description = "Cliente não encontrado"),
            @ApiResponse(responseCode = "400", description = "Erro de validação")
    })

    @PutMapping(value = "/{id}")
    public ResponseEntity<ClienteDto> update(@PathVariable Integer id,@Valid @RequestBody ClienteDto objDto) {
        Cliente obj = clienteService
                .update(id, objDto);
        return ResponseEntity.ok().body(new ClienteDto(obj));

    }

    @Operation(summary = "Deletar cliente")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Cliente deletado"),
            @ApiResponse(responseCode = "404", description = "Cliente não encontrado")
    })

    @DeleteMapping(value ="/{id}")
    public ResponseEntity<ClienteDto> delete(@PathVariable Integer id){
        clienteService
                .delete(id);
        return ResponseEntity.noContent().build();

    }


}

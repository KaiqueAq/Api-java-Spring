package senai.api.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import senai.api.dto.FuncionarioResponseDto;
import senai.api.dto.FuncionaroRequestDto;
import senai.api.service.FuncionarioService;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/funcionarios")
public class FuncionarioController {

    @Autowired
    private FuncionarioService service;

    // GET - Listar todos
    @GetMapping
    public ResponseEntity<List<FuncionarioResponseDto>> listar() {
        return ResponseEntity
                .ok()
                .body(service.listTodosFuncionarios());
    }

    // POST - Criar novo funcionário
    @PostMapping
    public ResponseEntity<Map<String, Object>> salvar(@Valid @RequestBody FuncionaroRequestDto dto) {
        service.salvaFuncionario(dto);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(Map.of("mensagem", "Funcionario criado com sucesso!"));
    }

    // PUT - Atualizar funcionário por ID
    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> atualizar(@PathVariable Long id, @Valid @RequestBody FuncionaroRequestDto dto) {
        service.atualizarFuncionario(id, dto); 
        return ResponseEntity
                .ok()
                .body(Map.of("mensagem", "Funcionario atualizado com sucesso!"));
    }

    // DELETE - Deletar funcionário por ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> deletar(@PathVariable Long id) {
        service.deleteFuncionario(id);
        return ResponseEntity
                .ok()
                .body(Map.of("mensagem", "Funcionario deletado com sucesso!"));
    }
}

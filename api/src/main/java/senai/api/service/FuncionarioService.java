package senai.api.service;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import senai.api.dto.FuncionarioResponseDto;
import senai.api.dto.FuncionaroRequestDto;
import senai.api.entity.FuncionarioEntity;
import senai.api.repository.FuncionarioRepository;

import java.util.List;

@Service
public class FuncionarioService {
    @Autowired
    private FuncionarioRepository repository;

//    get
    public List<FuncionarioResponseDto> listTodosFuncionarios() {
        return repository.findAll()
                .stream()
                .map(f -> new FuncionarioResponseDto(f.getNome(), f.getEmail(), f.getCpf(), f.getSetor(), f.getCargo(), f.getEndereco()))
                .toList();
    }

    //    post
    public FuncionarioEntity salvaFuncionario(FuncionaroRequestDto dto) {
        if (repository.findByEmail(dto.getEmail()).isPresent())
            throw new IllegalArgumentException("Fucionario já existe!");

        FuncionarioEntity novoFuncionario = new FuncionarioEntity();
        novoFuncionario.setNome(dto.getNome());
        novoFuncionario.setEmail(dto.getEmail());
        novoFuncionario.setCpf(dto.getCpf());
        novoFuncionario.setSetor(dto.getSetor());
        novoFuncionario.setCargo(dto.getCargo());
        novoFuncionario.setEndereco(dto.getEndereco());
        return repository.save(novoFuncionario);
    }

    //    put
    // put
    public FuncionarioEntity atualizarFuncionario(Long id, @Valid FuncionaroRequestDto dto) {
        FuncionarioEntity funcionarioExistente = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Funcionário não encontrado!"));

        funcionarioExistente.setNome(dto.getNome());
        funcionarioExistente.setEmail(dto.getEmail());
        funcionarioExistente.setCpf(dto.getCpf());
        funcionarioExistente.setSetor(dto.getSetor());
        funcionarioExistente.setCargo(dto.getCargo());
        funcionarioExistente.setEndereco(dto.getEndereco());

        return repository.save(funcionarioExistente);
    }


    //    delete
    public void deleteFuncionario(Long id) {
        if (!repository.existsById(id))
            throw new IllegalArgumentException("Fucionario não encontrado!");
        repository.deleteById(id);
    }
}

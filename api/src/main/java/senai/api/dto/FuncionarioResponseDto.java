package senai.api.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FuncionarioResponseDto {
    public String nome;
    public String email;
    public String cpf;
    public String setor;
    public String cargo;
    public String endereco;
}

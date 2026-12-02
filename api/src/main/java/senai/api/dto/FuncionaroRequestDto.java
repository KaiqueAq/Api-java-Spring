package senai.api.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.validator.constraints.br.CPF;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FuncionaroRequestDto {
    @NotBlank(message = "O nome é obrigatório")
    @Size(min = 3, message = "O nome deve ter no mínimo 3 caracteres.")
    private String nome;

    @NotBlank(message = "O email é obrigatório")
    @Email(message = "Deve ser um e-mail válido.")
    @Size(max = 200, message = "O e-mail deve ter no máximo 200 caracteres.")
    private String email;

    @NotBlank(message = "O cpf é obrigatório.")
    @CPF(message = "CPF inválido")
    private String cpf;
    @NotBlank(message = "O Setor é obrigatório")
    @Size(min = 2, message = "O nome deve ter no mínimo 2 caracteres.")
    private String setor;
    @NotBlank(message = "O cargo é obrigatório")
    @Size(min = 3, message = "O nome deve ter no mínimo 3 caracteres.")
    private String cargo;
    @NotBlank(message = "O endereco é obrigatório")
    @Size(min = 3, message = "O nome deve ter no mínimo 3 caracteres.")
    private String endereco;
}

package senai.api.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "tab_funcionario")
public class FuncionarioEntity {
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    public Long id;
    @Column(nullable = false )
    public String nome;
    @Column(nullable = false )
    public String email;
    @Column(nullable = false )
    public String cpf;
    @Column(nullable = false )
    public String setor;
    @Column(nullable = false )
    public String cargo;
    @Column(nullable = false )
    public String endereco;
}

package br.com.fiap.cd.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Table(name="USUARIO")
@Entity
@Getter @Setter
public class Usuario {

    @id
    @Column(name ="ID_USUARIO")
    private String id;

    @NotBlank(message = "O campo nome não pode ser vazio")
    @Size(max = 50 , message = "O campo name tem o tamanho máximo de 50 caractere")
    @Column(name="NAME")
    private String name;

    @NotBlank(message = "O campo login não pode ser vazio")
    @Size(max = 20 , message = "O campo login tem o tamanho máximo de 20 caractere")
    @Column(name="LOGIN")
    private String login;

    @NotBlank(message = "A senha não pode estar vazia")
    @Size(max = 50 , message = "O campo Senha tem o tamanho máximo de 20 caractere")
    @Column(name="PASSWORD")
    private String password;

    @NotBlank(message = "O campo role não pode ser vazio")
    @Size(max = 20 , message = "O campo role tem o tamanho máximo de 20 caractere")
    @Column(name="ROLE")
    private String role;



}

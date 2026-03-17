package com.projetocontroleclientes.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "cliente")
public class Cliente {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@NotNull
	@NotBlank
	@Size(min = 5, max = 100)
	private String nome;
	
	@NotNull
	@NotBlank
	@Email(message = "Insira o e-mail corretamente")
	private String email;
	
	@NotNull
	@NotBlank
	@Size(min = 5, max = 50)
	private String telefone;
	
	@NotNull
	@NotBlank
	@Size(min = 5, max = 100)
	private String cidade;
	
}

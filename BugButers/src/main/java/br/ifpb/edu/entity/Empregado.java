package br.ifpb.edu.entity;

import java.util.Date;

import org.springframework.format.annotation.DateTimeFormat;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "TB_EMPREGADO")
public class Empregado {

	//atributos da classe
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "O Nome tem que ser colocado!")
    private String nome;

    @NotBlank(message = "O Email tem que ser colocado!")
    private String email;

    @NotBlank(message = "O Cargo tem que ser colocado!")
    private String cargo;

    @NotNull(message = "O Salário tem que ser colocado!")
    private double salario;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @NotNull(message = "Data de admissão tem que ser colocada!")
    private Date dataAdmissao;

    //getters e setters
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getCargo() {
		return cargo;
	}

	public void setCargo(String cargo) {
		this.cargo = cargo;
	}

	public Double getSalario() {
		return salario;
	}

	public void setSalario(Double salario) {
		this.salario = salario;
	}

	public Date getDataAdmissao() {
		return dataAdmissao;
	}

	public void setDataAdmissao(Date dataAdmissao) {
		this.dataAdmissao = dataAdmissao;
	}

    
}

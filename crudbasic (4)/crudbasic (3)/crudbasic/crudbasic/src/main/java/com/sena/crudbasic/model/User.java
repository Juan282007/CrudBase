package com.sena.crudbasic.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;


@Entity(name="users")

public class User {
	//anotación bean para id de la entidad
	@Id
	//anotación para autoincremental
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	//indicar que el campo es una columna
	@Column(name="id_user")
	private int id;
	
	@Column(name="name", length = 50)
	private String name;
	
	@ManyToOne
	@JoinColumn(name="id_profile")//name="nombre llave primaria"
	private Profile profile;
}

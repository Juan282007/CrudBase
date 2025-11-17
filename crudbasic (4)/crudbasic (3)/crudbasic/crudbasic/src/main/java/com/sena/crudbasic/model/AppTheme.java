package com.sena.crudbasic.model;

import jakarta.persistence.*;

@Entity(name="app_themes")
public class AppTheme {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id_theme")
    private int id;

    @Column(name="theme_name", length = 50)
    private String themeName;
}


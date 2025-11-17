package com.sena.crudbasic.model;

import jakarta.persistence.*;

@Entity(name="user_themes")
public class userTheme {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id_user_theme")
    private int id;

    @ManyToOne
    @JoinColumn(name="id_user")
    private User user;

    @ManyToOne
    @JoinColumn(name="id_theme")
    private AppTheme theme;
}


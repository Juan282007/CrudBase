package com.sena.crudbasic.model;

import jakarta.persistence.*;

@Entity(name="translations")
public class Translation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id_translation")
    private int id;

    @Column(name="created_at", length = 20)
    private String createdAt;

    @ManyToOne
    @JoinColumn(name="id_user")
    private User user;
}

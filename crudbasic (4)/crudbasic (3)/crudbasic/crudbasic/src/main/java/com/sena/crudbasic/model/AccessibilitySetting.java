package com.sena.crudbasic.model;

import jakarta.persistence.*;

@Entity(name="accessibility_settings")
public class AccessibilitySetting {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id_setting")
    private int id;

    @Column(name="font_size")
    private int fontSize;

    @ManyToOne
    @JoinColumn(name="id_user")
    private User user;
}


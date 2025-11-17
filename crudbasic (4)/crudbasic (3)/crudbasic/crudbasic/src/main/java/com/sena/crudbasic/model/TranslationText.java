package com.sena.crudbasic.model;

import jakarta.persistence.*;

@Entity(name="translation_texts")
public class TranslationText {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id_text")
    private int id;

    @Column(name="content", length = 500)
    private String content;

    @ManyToOne
    @JoinColumn(name="id_translation")
    private Translation translation;
}


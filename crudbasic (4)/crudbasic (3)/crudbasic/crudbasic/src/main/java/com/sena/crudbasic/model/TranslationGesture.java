package com.sena.crudbasic.model;

import jakarta.persistence.*;

@Entity(name="translation_gestures")
public class TranslationGesture {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id_relation")
    private int id;

    @ManyToOne
    @JoinColumn(name="id_translation")
    private Translation translation;

    @ManyToOne
    @JoinColumn(name="id_gesture")
    private SignGesture gesture;
}

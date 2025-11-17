package com.sena.crudbasic.model;

import jakarta.persistence.*;

@Entity(name="audio_outputs")
public class AudioOutput {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id_audio")
    private int id;

    @Column(name="audio_url", length = 150)
    private String audioUrl;

    @ManyToOne
    @JoinColumn(name="id_translation")
    private Translation translation;
}

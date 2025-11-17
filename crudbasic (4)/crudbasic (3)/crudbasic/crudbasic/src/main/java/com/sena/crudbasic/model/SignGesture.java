package com.sena.crudbasic.model;

import jakarta.persistence.*;

@Entity(name="sign_gestures")
public class SignGesture {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id_gesture")
    private int id;

    @Column(name="gesture_name", length = 50)
    private String gestureName;
}


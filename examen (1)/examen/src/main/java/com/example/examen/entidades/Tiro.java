package com.example.examen.entidades;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "Tiro")
public class Tiro {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id_tiro;

    @ManyToOne
    private Partida partida;
    private int valorDado1;
    private int valorDado2;
    private int suma;
    private boolean esGanador;

}

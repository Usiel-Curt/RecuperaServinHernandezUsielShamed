package com.example.examen.entidades;

import com.example.examen.enums.EstadoPatida;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@Table(name = "Partida")
public class Partida {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id_partida;

    private LocalDateTime fecha;
    private EstadoPatida estado;

    @ManyToOne
    private Jugador jugador;
    private double apuesta;
}

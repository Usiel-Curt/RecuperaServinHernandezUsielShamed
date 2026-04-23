package com.example.examen.servicios;

import com.example.examen.entidades.Jugador;
import com.example.examen.entidades.Partida;
import com.example.examen.entidades.Tiro;
import com.example.examen.enums.EstadoPatida;
import com.example.examen.repositorio.JugadorRepository;
import com.example.examen.repositorio.PartidaRepository;
import com.example.examen.repositorio.TiroRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Random;

@Service
public class JuegoService {
    @Autowired
    private JugadorRepository jugadorRepository;
    @Autowired
    private TiroRepository tiroRepository;
    @Autowired
    private PartidaRepository partidaRepository;


    @Transactional
    public Partida iniciarPartida(Long idJugador, Double Apuesta) {
        Jugador jugador = jugadorRepository.findById(idJugador).orElseThrow(() -> new RuntimeException("Jugador no encontrado"));

        if (jugador.isActivo() == false) {
            throw new RuntimeException("Jugador no esta activo");
        }

        if (jugador.getSaldo() < Apuesta) {
            throw new RuntimeException("Saldo insuficiente");
        }

        jugador.setSaldo(jugador.getSaldo() - Apuesta);
        jugadorRepository.save(jugador);

        Partida partida = new Partida();
        partida.setJugador(jugador);
        partida.setApuesta(Apuesta);
        partida.setFecha(LocalDateTime.now());
        partida.setEstado(EstadoPatida.EN_JUEGO);

        jugadorRepository.save(jugador);
        return partidaRepository.save(partida);
    }

    @Transactional
    public Tiro realizarTiro(Long idPartida) {
        Random random = new Random();
        Partida partida = partidaRepository.findById(idPartida).orElseThrow(() -> new RuntimeException("Partida no encontrada"));
        Jugador jugador = partida.getJugador();
        Tiro tiro = new Tiro();

        int num1 = random.nextInt(6) + 1;
        int num2 = random.nextInt(6) + 1;

        int sum =  num1 + num2;

        tiro.setValorDado1(num1);
        tiro.setValorDado2(num2);
        tiro.setSuma(sum);
        tiro.setPartida(partida);

        if (sum == 7 || sum == 11){
            partida.setEstado(EstadoPatida.FINALIZADA);
            jugador.setSaldo(jugador.getSaldo() + (partida.getApuesta() * 2));
            tiro.setEsGanador(true);
        }
        else if (sum == 2 || sum == 3 || sum  == 12) {
            partida.setEstado(EstadoPatida.FINALIZADA);
            tiro.setEsGanador(false);

        }else {
            System.out.println("Sigue Jugando");
        }
        partidaRepository.save(partida);

        return  tiroRepository.save(tiro);
    }

}

package com.example.demoExamen.Service;


import com.example.demoExamen.Model.Jugador.BeanJugador;
import com.example.demoExamen.Model.Partida.BeanPartida;
import com.example.demoExamen.Model.Partida.ENUM_PARTIDA;
import com.example.demoExamen.Model.Tiro.BeanTiro;
import com.example.demoExamen.Repository.JugadorRepository;
import com.example.demoExamen.Repository.PartidaRepository;
import com.example.demoExamen.Repository.TiroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDate;
import java.util.Random;

@Service
public class JuegoService {

    @Autowired private JugadorRepository jugadorRepo;
    @Autowired private PartidaRepository partidaRepo;
    @Autowired private TiroRepository tiroRepo;

    @Transactional
    public BeanPartida iniciarPartida(Long jugadorId, double apuesta) {
        BeanJugador jugador = jugadorRepo.findById(jugadorId)
                .orElseThrow(() -> new RuntimeException("Jugador no encontrado"));

        if (!jugador.isActivo()) throw new RuntimeException("Jugador no activo xd");
        if (jugador.getSaldo() < apuesta) throw new RuntimeException("Saldo insuficiente :(");

        jugador.setSaldo(jugador.getSaldo() - apuesta);
        jugadorRepo.save(jugador);

        BeanPartida partida = new BeanPartida();
        partida.setJugador(jugador);
        partida.setFecha(LocalDate.now());
        partida.setEstado(ENUM_PARTIDA.EN_JUEGO);
        partida.setApuesta(apuesta);

        return partidaRepo.save(partida);
    }

    @Transactional
    public BeanTiro realizarTiro(  Long partidaId) {
        BeanPartida partida = partidaRepo.findById(partidaId).orElseThrow(() -> new RuntimeException("Partida no encontrada"));

        if (partida.getEstado() != ENUM_PARTIDA.EN_JUEGO) {
            throw new RuntimeException("La partida finalizado ");
        }

        Random random = new Random();
        int dado1 = random.nextInt(6) + 1;
        int dado2 = random.nextInt(6) + 1;
        int suma = dado1 + dado2;

        BeanTiro tiro = new BeanTiro();
        tiro.setPartida(partida);
        tiro.setValorDado1(dado1);
        tiro.setValorDado2(dado2);
        tiro.setSuma(suma);

        if (suma == 7 || suma == 11) {
            tiro.setEsGanador(true);
            partida.setEstado(ENUM_PARTIDA.FINALIZADA);
            BeanJugador j = partida.getJugador();
            j.setSaldo(j.getSaldo() + (partida.getApuesta() * 2));
            jugadorRepo.save(j);
        } else if (suma == 2 || suma == 3 || suma == 12) {
            tiro.setEsGanador(false);
            partida.setEstado(ENUM_PARTIDA.FINALIZADA);
        } else {
            tiro.setEsGanador(false);
        }

        partidaRepo.save(partida);
        return tiroRepo.save(tiro);
    }

    public BeanPartida finalizarManual(Long partidaId) {
        BeanPartida p = partidaRepo.findById(partidaId).orElseThrow();
        p.setEstado(ENUM_PARTIDA.FINALIZADA);
        return partidaRepo.save(p);
    }
    public BeanJugador recargar(Long jugadorId, double monto) {
        BeanJugador j = jugadorRepo.findById(jugadorId).orElseThrow();
        j.setSaldo(j.getSaldo() + monto);
        return jugadorRepo.save(j);
    }
}
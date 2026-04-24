package com.example.demoExamen.Controller;

import com.example.demoExamen.Dato.PartidaDTO;
import com.example.demoExamen.Repository.PartidaRepository;
import com.example.demoExamen.Service.JuegoService;
import com.example.demoExamen.Model.Partida.BeanPartida;
import com.example.demoExamen.Model.Tiro.BeanTiro;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/juego")
public class controller {

    @Autowired private JuegoService juegoService;
    @Autowired private PartidaRepository partidaRepo;

    @PostMapping("/iniciar")
    public BeanPartida iniciar(@RequestBody PartidaDTO dto) {
        return juegoService.iniciarPartida(dto.getJugadorId(), dto.getApuesta());
    }

    @PostMapping("/tirar/{partidaId}")
    public BeanTiro tirar(@PathVariable Long partidaId) {
        return juegoService.realizarTiro(partidaId);
    }

    @PutMapping("/finalizar/{id}")
    public BeanPartida finalizar(@PathVariable Long id) {
        return juegoService.finalizarManual(id);
    }

}
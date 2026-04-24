package com.example.demoExamen.Repository;

import com.example.demoExamen.Model.Jugador.BeanJugador;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JugadorRepository extends JpaRepository<BeanJugador, Long> {
}
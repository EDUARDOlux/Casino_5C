package com.example.demoExamen.Repository;

import com.example.demoExamen.Model.Partida.BeanPartida;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface PartidaRepository extends JpaRepository<BeanPartida, Long> {
    List<BeanPartida> findByJugadorId(Long jugadorId);
}
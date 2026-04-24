package com.example.demoExamen.Model.Partida;

import com.example.demoExamen.Model.Jugador.BeanJugador;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name="partida")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BeanPartida {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate fecha;
    private double apuesta;

    @Enumerated(EnumType.STRING)
    private ENUM_PARTIDA estado;

    @ManyToOne
    @JoinColumn(name = "jugador")
    private BeanJugador Jugador;
}

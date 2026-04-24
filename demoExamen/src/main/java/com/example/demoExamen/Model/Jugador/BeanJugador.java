package com.example.demoExamen.Model.Jugador;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name="jugador")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BeanJugador {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nombre;
    private double saldo;
    private boolean activo;
}

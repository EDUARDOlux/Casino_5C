package com.example.demoExamen.Repository;

import com.example.demoExamen.Model.Tiro.BeanTiro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TiroRepository extends JpaRepository<BeanTiro, Long> {
}
package com.example.tareasPersonales.database;

import com.example.tareasPersonales.entity.TareaPersonal;
import org.springframework.data.jpa.repository.JpaRepository;

public interface Database extends JpaRepository<TareaPersonal, Integer> {

}

package com.alejandro.cine.repositories

import com.alejandro.cine.entities.Pelicula
import org.springframework.data.jpa.repository.JpaRepository

interface PeliculaRepository : JpaRepository<Pelicula, Long> {

}
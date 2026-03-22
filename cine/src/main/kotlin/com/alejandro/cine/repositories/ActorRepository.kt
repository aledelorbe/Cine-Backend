package com.alejandro.cine.repositories

import com.alejandro.cine.entities.Actor
import org.springframework.data.jpa.repository.JpaRepository

interface ActorRepository : JpaRepository<Actor, Long> {

}

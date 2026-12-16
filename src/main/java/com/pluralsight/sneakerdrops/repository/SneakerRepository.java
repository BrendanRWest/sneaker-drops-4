package com.pluralsight.sneakerdrops.repository;

import com.pluralsight.sneakerdrops.models.Sneaker;
import org.springframework.data.jpa.repository.JpaRepository;

// The repository talks to the games table. We write only the interface:
// Spring writes the class at startup, with findAll, findById, save, deleteById,
// existsById and count already inside.
// <Game, Integer>: the entity, and the type of its id. Between the angle brackets
// Java accepts only object types, so the int id is written Integer here.
public interface SneakerRepository extends JpaRepository<Sneaker, Integer> {
}
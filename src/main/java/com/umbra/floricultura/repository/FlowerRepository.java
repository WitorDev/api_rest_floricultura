package com.umbra.floricultura.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.umbra.floricultura.entity.Flower;

@Repository
public interface FlowerRepository extends JpaRepository<Flower, Long> {

}

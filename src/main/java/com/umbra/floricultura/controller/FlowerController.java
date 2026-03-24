package com.umbra.floricultura.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.umbra.floricultura.dto.FlowerRequest;
import com.umbra.floricultura.entity.Flower;
import com.umbra.floricultura.service.FlowerService;

@RestController
@RequestMapping("/flowers")
public class FlowerController {

  private final FlowerService service;

  public FlowerController(FlowerService service) {
    this.service = service;
  }

  @GetMapping
  public String helloWorld() {
    return "hello world";
  }

  @PostMapping
  public ResponseEntity<Flower> createFlower(@RequestBody FlowerRequest flower) {
    Flower newFlower = service.create(flower);
    return ResponseEntity.status(201).body(newFlower);
  }

  // criar flores
  // vender flores
  // editar flores
}
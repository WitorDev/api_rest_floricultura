package com.umbra.floricultura.factory;

import org.springframework.stereotype.Component;

import com.umbra.floricultura.dto.FlowerRequest;
import com.umbra.floricultura.entity.Flower;

@Component
public class FlowerFactory {

  public Flower create(FlowerRequest req) {

    // normalization
    String name = req.name().trim().toLowerCase();
    String color = req.color().trim().toLowerCase();
    String region = req.region().trim().toLowerCase();
    String blossomingSeason = req.bloomingSeason().trim().toLowerCase();

    return new Flower(
        null,
        name,
        color,
        req.petalQuantity(),
        region,
        blossomingSeason,
        req.hasThorns(),
        req.price());
  }
}

package com.umbra.floricultura.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.umbra.floricultura.dto.FlowerRequest;
import com.umbra.floricultura.entity.Flower;
import com.umbra.floricultura.repository.FlowerRepository;
import com.umbra.floricultura.factory.FlowerFactory;

@Service
public class FlowerService {
  private final FlowerRepository repository;
  private final FlowerFactory factory;

  public FlowerService(FlowerRepository repository, FlowerFactory factory) {
    this.repository = repository;
    this.factory = factory;
  }

  public List<Flower> getAll() {
    return repository.findAll();
  }

  public Flower getById(Long id) {
    return repository.findById(id)
        .orElseThrow(() -> new RuntimeException("Flower not found"));
  }

  public Flower create(FlowerRequest flowerReq) {
    Flower flor = factory.create(flowerReq);

    return repository.save(flor);
  }

  public void delete(Long id) {
    repository.deleteById(id);
  }

}

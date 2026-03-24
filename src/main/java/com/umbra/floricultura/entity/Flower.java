package com.umbra.floricultura.entity;

import jakarta.persistence.*;

@Entity
public class Flower {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private String name;
  private String color;
  private Integer petalQuantity;
  private String region;
  private String bloomingSeason;
  private Boolean hasThorns;
  private Double price;

  public Flower(Long id, String name, String color, Integer petalQuantity, String region, String bloomingSeason,
      Boolean hasThorns, Double price) {
    this.id = id;
    this.name = name;
    this.color = color;
    this.petalQuantity = petalQuantity;
    this.region = region;
    this.bloomingSeason = bloomingSeason;
    this.hasThorns = hasThorns;
    this.price = price;
  }

  public Long getId() {
    return id;
  }

  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public String getColor() {
    return color;
  }

  public void setColor(String color) {
    this.color = color;
  }

  public Integer getPetalQuantity() {
    return petalQuantity;
  }

  public void setPetalQuantity(Integer petalQuantity) {
    this.petalQuantity = petalQuantity;
  }

  public String getRegion() {
    return region;
  }

  public void setRegion(String region) {
    this.region = region;
  }

  public String getBloomingSeason() {
    return bloomingSeason;
  }

  public void setBloomingSeason(String bloomingSeason) {
    this.bloomingSeason = bloomingSeason;
  }

  public Boolean getHasThorns() {
    return hasThorns;
  }

  public void setHasThorns(Boolean hasThorns) {
    this.hasThorns = hasThorns;
  }

  public Double getPrice() {
    return price;
  }

  public void setPrice(Double price) {
    this.price = price;
  }
}

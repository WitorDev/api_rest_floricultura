package com.umbra.floricultura.dto;

public record FlowerRequest(
    String name,
    String color,
    Integer petalQuantity,
    String region,
    String bloomingSeason,
    Boolean hasThorns,
    Double price) {
}

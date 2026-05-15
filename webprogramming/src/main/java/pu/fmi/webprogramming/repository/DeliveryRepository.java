package pu.fmi.webprogramming.repository;

import org.springframework.stereotype.Repository;
import pu.fmi.webprogramming.model.Delivery;
import java.util.ArrayList;
import java.util.List;

@Repository
public class DeliveryRepository {

  private List<Delivery> deliveries = new ArrayList<>();

  public void save(Delivery delivery) {
    deliveries.add(delivery);
  }

  public Delivery findById(Long id) {
    return deliveries.stream()
        .filter(d -> d.getId() != null && d.getId().equals(id))
        .findFirst()
        .orElse(null);
  }
}
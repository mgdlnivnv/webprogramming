package pu.fmi.webprogramming.service;

import org.springframework.stereotype.Component;
import pu.fmi.webprogramming.model.Delivery;
import java.time.LocalDateTime;

@Component
public class DeliveryEstimator {

  public LocalDateTime estimateArrivalTime(Delivery delivery) {
    LocalDateTime createdAt = delivery.getCreatedAt();

    String warehouseCity = delivery.getWarehouse().getCity();
    String customerCity = delivery.getCustomer().getCity();

    LocalDateTime estimatedArrival;

    if (warehouseCity.equals(customerCity)) {
      estimatedArrival = createdAt.plusDays(1);
    } else {
      estimatedArrival = createdAt.plusDays(3);
    }

    if (delivery.getCourier() == null) {
      estimatedArrival = estimatedArrival.plusDays(2);
    }

    return estimatedArrival;
  }
}
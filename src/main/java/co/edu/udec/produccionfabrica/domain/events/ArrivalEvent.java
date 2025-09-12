package co.edu.udec.produccionfabrica.domain.events;

import java.time.LocalDateTime;

public record ArrivalEvent(String material, LocalDateTime arrivalTime) {
}

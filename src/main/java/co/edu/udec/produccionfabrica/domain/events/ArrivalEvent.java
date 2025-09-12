package co.edu.udec.produccionfabrica.domain.events;

public record ArrivalEvent(String material, double cost, String supplier) {
}

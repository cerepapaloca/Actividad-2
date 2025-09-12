package co.edu.udec.produccionfabrica.domain;

import co.edu.udec.produccionfabrica.domain.events.ArrivalEvent;
import co.edu.udec.produccionfabrica.domain.exceptions.InvalidNameException;
import co.edu.udec.produccionfabrica.domain.model.RawMaterial;
import co.edu.udec.produccionfabrica.domain.services.Service;

import java.time.LocalDateTime;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

public class Test {

    @org.junit.jupiter.api.Test
    public void shouldCreateSpecification() {
        RawMaterial raw = new RawMaterial(RawMaterial.Unit.KILOGRAMS, "Hierro");
        Service service = new Service();
        assertThat(service.isArrived(raw)).isEqualTo(false);
    }

    @org.junit.jupiter.api.Test
    public void shouldCreateExceptionWithMessage() {
        InvalidNameException ex = new InvalidNameException("Nombre inválido");

        assertThat(ex)
                .isInstanceOf(InvalidNameException.class)
                .hasMessage("Nombre inválido");
    }

    @org.junit.jupiter.api.Test
    public void shouldCreateArrivalEvent() {
        LocalDateTime now = LocalDateTime.now();
        ArrivalEvent event = new ArrivalEvent("Material A", now);

        assertThat(event).isNotNull();
        assertThat(event.material()).isEqualTo("Material A");
        assertThat(event.arrivalTime()).isEqualTo(now);
    }
}

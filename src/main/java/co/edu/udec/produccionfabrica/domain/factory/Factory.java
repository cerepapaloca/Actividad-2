package co.edu.udec.produccionfabrica.domain.factory;

import co.edu.udec.produccionfabrica.domain.events.ArrivalEvent;
import co.edu.udec.produccionfabrica.domain.model.RawMaterial;
import lombok.experimental.UtilityClass;
import org.jetbrains.annotations.NotNull;

import java.time.LocalDateTime;
import java.time.LocalTime;

@UtilityClass
public class Factory {
    public RawMaterial create(@NotNull RawMaterial.Unit unit, @NotNull String material) {
        return new RawMaterial(unit, material);
    }

    public ArrivalEvent create(String material, LocalDateTime time) {
        return new ArrivalEvent(material, time);
    }
}
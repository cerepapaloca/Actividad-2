package co.edu.udec.produccionfabrica.domain.model;

import co.edu.udec.produccionfabrica.domain.enums.StatusProduct;
import co.edu.udec.produccionfabrica.domain.exceptions.InvalidNameException;
import co.edu.udec.produccionfabrica.domain.valueobjects.IdMaterial;
import lombok.Getter;
import lombok.Setter;
import org.jetbrains.annotations.NotNull;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@Getter
@Setter
public class RawMaterial {

    public RawMaterial(@NotNull Unit unit, @NotNull String material) {
        this.unit = unit;
        if (material.isBlank()) throw new InvalidNameException("Material cannot be blank");
        this.material = material;
        rawMaterials.add(this);
    }

    public RawMaterial(@NotNull Unit unit, @NotNull String material, double cost, String supplier) {
        this.unit = unit;
        if (material.isBlank()) throw new InvalidNameException("Material cannot be blank");
        this.material = material;
        this.cost = cost;
        this.supplier = supplier;
        rawMaterials.add(this);
    }

    // El Set es muy rápido iterando
    private static final Set<RawMaterial> rawMaterials = new HashSet<>();

    private final IdMaterial idMaterial = new IdMaterial(UUID.randomUUID());
    @NotNull
    private final Unit unit;
    @NotNull
    private final String material;

    private double cost;
    private StatusProduct status = StatusProduct.UNKNOWN;
    private String supplier;

    public static int getAmountExistence(@NotNull String material) {
        int count = 0;
        for (RawMaterial rawMaterial : rawMaterials) {
            if (rawMaterial.getMaterial().equals(material)) {
                count++;
            }
        }
        return count;
    }


    public enum Unit{
        KILOGRAMS,
        LITERS
    }
}

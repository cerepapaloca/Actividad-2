package co.edu.udec.produccionfabrica.domain.services;

import co.edu.udec.produccionfabrica.domain.enums.StatusProduct;
import co.edu.udec.produccionfabrica.domain.model.RawMaterial;
import org.jetbrains.annotations.NotNull;


public class Service implements conditionArrival<RawMaterial> {
    @Override
    public boolean isArrived(@NotNull RawMaterial rawMaterial) {
        return rawMaterial.getStatus() == StatusProduct.IN_STOCK;
    }

    public boolean isValid(@NotNull RawMaterial rawMaterial) {
        return !rawMaterial.getMaterial().isBlank() && rawMaterial.getSupplier() != null && !rawMaterial.getSupplier().isBlank();
    }
}

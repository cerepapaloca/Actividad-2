package co.edu.udec.produccionfabrica.domain.services;

import co.edu.udec.produccionfabrica.domain.model.RawMaterial;

public class Service {
    public boolean isValid(RawMaterial rawMaterial) {
        return !rawMaterial.getMaterial().isBlank() && rawMaterial.getSupplier() != null && !rawMaterial.getSupplier().isBlank();
    }
}

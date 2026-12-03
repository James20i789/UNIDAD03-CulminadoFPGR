package util;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

/** Producto registrado en el arreglo del reto mayor. */
public final class Product {

    private final String name;
    private final int quantity;
    private final BigDecimal cost;

    public Product(String name, int quantity, double cost) {
        this(name, quantity, BigDecimal.valueOf(cost));
    }

    public Product(String name, int quantity, BigDecimal cost) {
        this.name = Objects.requireNonNull(name).strip();
        if (this.name.isEmpty() || quantity < 0 || Objects.requireNonNull(cost).signum() < 0) {
            throw new IllegalArgumentException("El producto requiere un nombre, una cantidad y un costo válidos.");
        }
        this.quantity = quantity;
        this.cost = cost.setScale(2, RoundingMode.UNNECESSARY);
    }

    @Override
    public String toString() {
        return name + " | Cantidad: " + quantity + " | Costo unitario: S/ " + cost.toPlainString();
    }
}

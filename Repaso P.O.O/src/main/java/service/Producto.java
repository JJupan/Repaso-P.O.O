package service;

import lombok.Getter;
import lombok.ToString;

@Getter
@ToString
public class Producto {
    private String sku;

    public Producto(String sku) {
        this.sku = sku;
    }

    public Producto() {
        this("SKU-DEFAULT");
    }
}

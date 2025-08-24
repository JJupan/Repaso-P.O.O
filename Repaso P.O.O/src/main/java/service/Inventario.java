package service;

import lombok.ToString;

@ToString
public class Inventario {
    private Producto[] productos;
    private int contador;

    public Inventario(int capacidad) {
        this.productos = new Producto[capacidad];
        this.contador = 0;
    }

    public void addProducto(Producto producto) {
        if (producto != null && contador < productos.length) {
            productos[contador] = producto;
            contador++;
        }
    }

    public Producto[] getProductos() {
        return productos;
    }

    public int getContador() {
        return contador;
    }
}

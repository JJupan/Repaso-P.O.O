package service;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class InventarioTest {
    private Inventario inventario;

    @Before
    public void setUp() {
        inventario = new Inventario(2);
    }

    @Test
    public void testAddProducto() {
        Producto p1 = new Producto("P001");
        inventario.addProducto(p1);

        assertEquals(1, inventario.getContador());
        assertEquals("P001", inventario.getProductos()[0].getSku());
    }

    @Test
    public void testAddProductoNull() {
        inventario.addProducto(null);
        assertEquals(0, inventario.getContador());
    }

    @Test
    public void testNoExcedeCapacidad() {
        inventario.addProducto(new Producto("P001"));
        inventario.addProducto(new Producto("P002"));
        inventario.addProducto(new Producto("P003"));

        assertEquals(2, inventario.getContador());
    }
}

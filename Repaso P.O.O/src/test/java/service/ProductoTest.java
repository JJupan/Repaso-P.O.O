package service;

import org.junit.Test;
import static org.junit.Assert.*;

public class ProductoTest {

    @Test
    public void testConstructorConSku() {
        Producto producto = new Producto("ABC123");
        assertEquals("ABC123", producto.getSku());
    }

    @Test
    public void testConstructorDefault() {
        Producto producto = new Producto();
        assertEquals("SKU-DEFAULT", producto.getSku());
    }

    @Test
    public void testToString() {
        Producto producto = new Producto("XYZ789");
        assertEquals("Producto(sku=XYZ789)", producto.toString());
    }
}

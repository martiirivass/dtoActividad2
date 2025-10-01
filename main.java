package DTOS.TP2;

import java.util.ArrayList;
import java.util.List;

public class main {
    public static void main(String[] args) {

        // 1. Crear objetos Producto
        Producto p1 = new Producto("A1", "Libro Java", "Proveedor1", 2500.50);
        Producto p2 = new Producto("B2", "Guía Spring", "Proveedor2", 3700.00);

        // 2. Crear objetos ProductoRecord a partir de Producto
        ProductoRecord pr1 = new ProductoRecord(p1.getCodigo(), p1.getNombre(), p1.getPrecio());
        ProductoRecord pr2 = new ProductoRecord(p2.getCodigo(), p2.getNombre(), p2.getPrecio());

        // 3. Guardarlos en una lista
        List<ProductoRecord> listaRecords = new ArrayList<>();
        listaRecords.add(pr1);
        listaRecords.add(pr2);

        // 4. Mostrar productos en consola
        for (ProductoRecord record : listaRecords) {
            System.out.println(record);
        }
    }
}


package Actividad_4;

import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        List<ProductoRecord> productosRecord = new ArrayList<>();

        Producto p1 = new Producto("A1","Compu Gamer","Asus",250000.00);
        Producto p2 = new Producto("A2","Mouse","Logitech",7500.00);
        Producto p3 = new Producto("B1","SSD","Kingston",5999.00);
        Producto p4 = new Producto("B2","Memori RAM","Corsair",15000.00);

        ProductoRecord pr1 = new ProductoRecord(p1.getCodigo(), p1.getNombre(), p1.getPrecio());
        ProductoRecord pr2 = new ProductoRecord(p2.getCodigo(), p2.getNombre(), p2.getPrecio());
        ProductoRecord pr3 = new ProductoRecord(p3.getCodigo(), p3.getNombre(), p3.getPrecio());
        ProductoRecord pr4 = new ProductoRecord(p4.getCodigo(), p4.getNombre(), p4.getPrecio());

        productosRecord.add(pr1);
        productosRecord.add(pr2);
        productosRecord.add(pr3);
        productosRecord.add(pr4);

        System.out.println("Lista de Products Record: \n");
        for ( ProductoRecord pr : productosRecord ) {
            System.out.println(pr);
        }

    }

}

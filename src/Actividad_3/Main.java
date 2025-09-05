package Actividad_3;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        List<ProductoDto> productosDto = new ArrayList<>();

        Producto p1 = new Producto("A1", "Televisor SMART", 150000.00, "Samsung");
        Producto p2 = new Producto("A2", "Lavaropas", 100000.00, "Philco");

        ProductoDto dto1 = new ProductoDto();
        dto1.setCodigo("B1");
        dto1.setNombre("Monitor");
        dto1.setPrecio(80000.00);
        productosDto.add(dto1);

        ProductoDto dto2 = new ProductoDto();
        dto2.setCodigo("B2");
        dto2.setNombre("Teclado");
        dto2.setPrecio(35000.00);
        productosDto.add(dto2);

        System.out.println("Lista productos Dto:\n");
        for (ProductoDto pDto : productosDto) {
            System.out.println(pDto);
        }

    }
}

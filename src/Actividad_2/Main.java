package Actividad_2;

public class Main {
    public static void main(String[] args) {
        Usuario u1 = Usuario.builder()
                .id(1)
                .nombre("alberto")
                .email("example@gmail.com")
                .build();
        Usuario u2 = Usuario.builder()
                .id(2)
                .nombre("Sergio")
                .email("sergio@gmail.com")
                .build();
        System.out.println(u1);
        System.out.println(u2);
    }
}

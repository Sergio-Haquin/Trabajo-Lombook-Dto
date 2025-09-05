package Actividad_4;

public class Producto {

    private String codigo;
    private String nombre;
    private String provedor;
    private double precio;

    public Producto() {}

    public Producto(String codigo, String nombre, String provedor, double precio) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.provedor = provedor;
        this.precio = precio;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getProvedor() {
        return provedor;
    }

    public void setProvedor(String provedor) {
        this.provedor = provedor;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

}
